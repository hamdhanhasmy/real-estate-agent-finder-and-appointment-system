package org.example.agent_management.model;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class AgentManagement {
    // Directory paths
    private static final String DATA_DIRECTORY = "G:\\Sem 2\\OOP\\OOP Project\\OOP_test\\agent_data";
    private static final String REVIEW_DIRECTORY = "G:\\Sem 2\\OOP\\OOP Project\\OOP_test\\review_data";

    // Binary Search Tree to store agent IDs
    private static final BinarySearchTree agentTree = new BinarySearchTree();

    // Initialize: Load all agents from files
    static {
        File[] files = new File(DATA_DIRECTORY).listFiles((dir, name) ->
                name.startsWith("agent_") && name.endsWith(".txt"));

        if (files != null) {
            for (File file : files) {
                try {
                    Agent agent = loadFromFile(file);
                    if (agent != null) {
                        agentTree.insert(agent.getAgentId(), 0.0);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // Save agent to file
    private static void saveToFile(Agent agent) {
        if (agent == null) return;

        Path filePath = Paths.get(DATA_DIRECTORY, "agent_" + agent.getAgentId() + ".txt");
        try {
            Files.createDirectories(filePath.getParent());

            try (BufferedWriter writer = Files.newBufferedWriter(filePath,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING)) {
                writer.write("AgentID: " + agent.getAgentId() + "\n");
                writer.write("FullName: " + agent.getFullName() + "\n");
                writer.write("Location: " + agent.getLocation() + "\n");
                writer.write("ContactNumber: " + agent.getContactNumber() + "\n");
                writer.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to save agent data: " + e.getMessage());
        }
    }

    // Load agent from file
    private static Agent loadFromFile(File file) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            int agentId = 0;
            String fullName = null;
            String location = null;
            String contactNumber = null;

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(": ", 2);
                if (parts.length == 2) {
                    switch (parts[0]) {
                        case "AgentID": agentId = Integer.parseInt(parts[1]); break;
                        case "FullName": fullName = parts[1]; break;
                        case "Location": location = parts[1]; break;
                        case "ContactNumber": contactNumber = parts[1]; break;
                    }
                }
            }

            if (agentId != 0 && fullName != null && location != null && contactNumber != null) {
                return new Agent(agentId, fullName, location, contactNumber);
            }
        }
        return null;
    }

    // Save new agent
    public static void saveAgent(Agent agent) {
        if (agent == null) {
            throw new IllegalArgumentException("Agent cannot be null");
        }
        if (agent.getAgentId() <= 0) {
            throw new IllegalArgumentException("Agent ID must be a positive number");
        }

        saveToFile(agent);
        agentTree.insert(agent.getAgentId(), 0.0);
    }

    // Check if agent exists
    public static boolean agentExists(int agentId) {
        return agentTree.find(agentId) != null;
    }

    // Load agent by ID
    public static Agent loadAgent(int agentId) {
        if (agentTree.find(agentId) != null) {
            Path filePath = Paths.get(DATA_DIRECTORY, "agent_" + agentId + ".txt");
            if (Files.exists(filePath)) {
                try {
                    return loadFromFile(filePath.toFile());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }

    // Update agent details
    public static void updateAgent(int agentId, String fullName, String location, String contactNumber) {
        if (agentTree.find(agentId) == null) {
            throw new IllegalArgumentException("Agent with ID " + agentId + " does not exist");
        }

        Agent existingAgent = loadAgent(agentId);
        if (existingAgent == null) {
            throw new IllegalArgumentException("Agent data file not found");
        }

        if (fullName != null && !fullName.trim().isEmpty()) {
            existingAgent.setFullName(fullName.trim());
        }
        if (location != null && !location.trim().isEmpty()) {
            existingAgent.setLocation(location.trim());
        }
        if (contactNumber != null && !contactNumber.trim().isEmpty()) {
            existingAgent.setContactNumber(contactNumber.trim());
        }

        saveToFile(existingAgent);
    }

    // Get all agents
    public static List<Agent> getAllAgents() {
        List<Agent> agents = new ArrayList<>();
        List<Node> nodes = agentTree.getAll();

        for (Node node : nodes) {
            Path filePath = Paths.get(DATA_DIRECTORY, "agent_" + node.agentId + ".txt");
            if (Files.exists(filePath)) {
                try {
                    Agent agent = loadFromFile(filePath.toFile());
                    if (agent != null) {
                        agents.add(agent);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return agents;
    }

    // Delete agent
    public static void deleteAgent(int agentId) {
        agentTree.delete(agentId);
        try {
            Files.deleteIfExists(Paths.get(DATA_DIRECTORY, "agent_" + agentId + ".txt"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Get all agents sorted by rating
    public static List<Agent> getAllAgentsSortedByRating() {
        List<Agent> agents = getAllAgents();
        List<AgentWithRating> agentsWithRatings = new ArrayList<>();

        for (Agent agent : agents) {
            double rating = ReviewManagement.calculateAgentRating(agent.getAgentId());
            agentsWithRatings.add(new AgentWithRating(agent, rating));
        }

        // Sort agents by rating
        for (int i = 0; i < agentsWithRatings.size() - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < agentsWithRatings.size(); j++) {
                if (agentsWithRatings.get(j).rating > agentsWithRatings.get(maxIndex).rating) {
                    maxIndex = j;
                }
            }
            if (maxIndex != i) {
                AgentWithRating temp = agentsWithRatings.get(i);
                agentsWithRatings.set(i, agentsWithRatings.get(maxIndex));
                agentsWithRatings.set(maxIndex, temp);
            }
        }

        List<Agent> sortedAgents = new ArrayList<>();
        for (AgentWithRating awr : agentsWithRatings) {
            sortedAgents.add(awr.agent);
        }
        return sortedAgents;
    }

    // Get rating for specific agent
    public static double getAgentRating(int agentId) {
        return ReviewManagement.calculateAgentRating(agentId);
    }

    // Helper class for sorting agents by rating
    private static class AgentWithRating {
        Agent agent;
        double rating;

        AgentWithRating(Agent agent, double rating) {
            this.agent = agent;
            this.rating = rating;
        }
    }
}
