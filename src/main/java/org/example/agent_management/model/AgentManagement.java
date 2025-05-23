package org.example.agent_management.model;

import org.example.agent_management.model.Agent;
import org.example.agent_management.util.SelectionSort;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
//import org.example.oop_test.util.SelectionSort;


public class AgentManagement {
    // Store files in a 'agent_data' directory within the web application
    private static final String DATA_DIRECTORY = "G:\\Sem 2\\OOP\\OOP Project\\OOP_test\\agent_data";
    private static final String REVIEW_DIRECTORY = "G:\\Sem 2\\OOP\\OOP Project\\OOP_test\\review_data";

    private static final BinarySearchTree<Agent> agentTree = new BinarySearchTree<>();

    // Save agent data to a file
    private static void saveToFile(Agent agent) {
        if (agent == null || agent.getAgentId() == null) return;

        Path filePath = Paths.get(DATA_DIRECTORY, "agent_" + agent.getAgentId() + ".txt");
        try {
            // Ensure parent directory exists
            Files.createDirectories(filePath.getParent());

            // Write the file with CREATE and TRUNCATE_EXISTING options
            try (BufferedWriter writer = Files.newBufferedWriter(filePath,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING)) {
                writer.write("AgentID: " + agent.getAgentId() + "\n");
                writer.write("FullName: " + agent.getFullName() + "\n");
                writer.write("Location: " + agent.getLocation() + "\n");
                writer.write("ContactNumber: " + agent.getContactNumber() + "\n");
                writer.flush(); // Ensure data is written to disk
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to save agent data: " + e.getMessage());
        }
    }

    // Load agent data from a file
    private static Agent loadFromFile(File file) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String agentId = null;
            String fullName = null;
            String location = null;
            String contactNumber = null;

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(": ", 2);
                if (parts.length == 2) {
                    switch (parts[0]) {
                        case "AgentID":
                            agentId = parts[1];
                            break;
                        case "FullName":
                            fullName = parts[1];
                            break;
                        case "Location":
                            location = parts[1];
                            break;
                        case "ContactNumber":
                            contactNumber = parts[1];
                            break;
                    }
                }
            }

            if (agentId != null && fullName != null && location != null && contactNumber != null) {
                return new Agent(agentId, fullName, location, contactNumber);
            }
        }
        return null;
    }

    static {
        // Create the data directories if they don't exist
        // Files.createDirectories(Paths.get(DATA_DIRECTORY));
        //  Files.createDirectories(Paths.get(REVIEW_DIRECTORY));

        // Load all agents from files during startup
        File[] files = new File(DATA_DIRECTORY).listFiles((dir, name) -> name.startsWith("agent_") && name.endsWith(".txt"));
        if (files != null) {
            for (File file : files) {
                try {
                    Agent agent = loadFromFile(file);
                    if (agent != null) {
                        agentTree.insert(agent);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }


    public static void saveAgent(Agent agent) {
        if (agent == null || agent.getAgentId() == null) {
            throw new IllegalArgumentException("Agent or Agent ID cannot be null");
        }
        agentTree.insert(agent);
        saveToFile(agent);
    }

    public static boolean agentExists(String agentId) {
        if (agentId == null) return false;
        Agent searchKey = new Agent(agentId, "", "", "");
        return agentTree.exists(searchKey);
    }

    public static Agent loadAgent(String agentId) {
        if (agentId == null) return null;
        Agent searchKey = new Agent(agentId, "", "", "");
        return agentTree.find(searchKey);
    }



    public static void updateAgent(String agentId, String fullName, String location, String contactNumber) {
        if (agentId == null || agentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Agent ID cannot be null or empty");
        }

        // Find the existing agent
        Agent existingAgent = loadAgent(agentId);
        if (existingAgent == null) {
            throw new IllegalArgumentException("Agent with ID " + agentId + " does not exist");
        }

        // Update fields only if new values are provided (else keep old)
        if (fullName != null && !fullName.trim().isEmpty()) {
            existingAgent.setFullName(fullName.trim());
        }
        if (location != null && !location.trim().isEmpty()) {
            existingAgent.setLocation(location.trim());
        }
        if (contactNumber != null && !contactNumber.trim().isEmpty()) {
            existingAgent.setContactNumber(contactNumber.trim());
        }

        // Update in BST: remove old, insert updated
        Agent searchKey = new Agent(agentId, "", "", "");
        agentTree.delete(searchKey);
        agentTree.insert(existingAgent);

        // Save to file
        saveToFile(existingAgent);
    }

    public static List<Agent> getAllAgents() {
        return agentTree.getAll();
    }



    public static void deleteAgent(String agentId) {
        if (agentId == null) return;

        Agent searchKey = new Agent(agentId, "", "", "");
        agentTree.delete(searchKey);

        // Delete the file
        try {
            Files.deleteIfExists(Paths.get(DATA_DIRECTORY, "agent_" + agentId + ".txt"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Inner class to hold agent and rating together
    private static class AgentWithRating {
        Agent agent;
        double rating;

        AgentWithRating(Agent agent, double rating) {
            this.agent = agent;
            this.rating = rating;
        }
    }

    // New methods for rating and sorting functionality
    public static double calculateAgentRating(String agentId) {
        try {
            File reviewFile = new File(REVIEW_DIRECTORY, "review_" + agentId + ".txt");
            if (!reviewFile.exists()) {
                return 0.0;
            }

            List<Integer> ratings = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new FileReader(reviewFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(": ", 2);
                    if (parts.length == 2 && parts[0].equals("Rating")) {
                        ratings.add(Integer.parseInt(parts[1]));
                    }
                }
            }

            if (ratings.isEmpty()) {
                return 0.0;
            }

            // Calculate average rating
            double sum = 0;
            for (int rating : ratings) {
                sum += rating;
            }
            return sum / ratings.size();
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
            return 0.0;
        }
    }

    public static List<Agent> getAllAgentsSortedByRating() {
        List<Agent> agents = getAllAgents();
        List<AgentWithRating> agentsWithRatings = new ArrayList<>();

        // Create list of agents with their ratings
        for (Agent agent : agents) {
            double rating = calculateAgentRating(agent.getAgentId());
            agentsWithRatings.add(new AgentWithRating(agent, rating));
        }

        // Convert to array for sorting
        AgentWithRating[] agentsArray = agentsWithRatings.toArray(new AgentWithRating[0]);

        // Sort using SelectionSort from util package
        SelectionSort.sort(agentsArray, Comparator.comparingDouble(a -> a.rating));

        // Convert back to list of agents
        List<Agent> sortedAgents = new ArrayList<>();
        for (AgentWithRating awr : agentsArray) {
            sortedAgents.add(awr.agent);
        }
        return sortedAgents;
    }

    // Method to get rating for a specific agent
    public static double getAgentRating(String agentId) {
        return calculateAgentRating(agentId);
    }

}
