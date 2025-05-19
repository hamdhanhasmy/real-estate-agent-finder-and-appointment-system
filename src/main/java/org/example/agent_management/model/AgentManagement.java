package org.example.agent_management.model;

import org.example.agent_management.model.Agent;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
//import org.example.oop_test.util.SelectionSort;


public class AgentManagement {
    // Store files in a 'users' directory within the project
    private static final String DATA_DIRECTORY = "G:\\Sem 2\\OOP\\OOP Project\\OOP_test\\agent_data";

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

    public static void saveAgent(Agent agent) throws IOException {
        if (agent == null || agent.getAgentId() == null) {
            throw new IllegalArgumentException("Agent or Agent ID cannot be null");
        }

        // Create a text file named [userId].txt
        String fileName = DATA_DIRECTORY + File.separator + agent.getAgentId() + ".txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            // Write agent details to the file
            writer.write("AgentID: " + agent.getAgentId() + "\n");
            writer.write("Full Name: " + agent.getFullName() + "\n");
            writer.write("Location: " + agent.getLocation() + "\n");
            writer.write("Contact Number: " + agent.getContactNumber() + "\n");
        }
    }

    public static Agent loadAgent(String agentId) {
        if (agentId == null) return null;
        Agent searchKey = new Agent(agentId, "", "", "");
        return agentTree.find(searchKey);


        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(": ", 2);
                if (parts.length == 2) {
                    String value = parts[1].trim();
                    switch (parts[0]) {
                        case "AgentID":
                            agent.setAgentId(value);
                            break;
                        case "Full Name":
                            agent.setFullName(value);
                            break;
                        case "Location":
                            agent.setLocation(value);
                            break;
                        case "Contact Number":
                            agent.setContactNumber(value);
                            break;
                    }
                }
            }
        }
        return agent;
    }

    public static boolean agentExists(String agentId) {
        if (agentId == null) return false;
        Agent searchKey = new Agent(agentId, "", "", "");
        return agentTree.exists(searchKey);
    }

    public static void deleteAgent(String agentId) throws IOException {
        if (agentId == null || agentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Agent ID cannot be null or empty");
        }
        String fileName = DATA_DIRECTORY + File.separator + agentId + ".txt";
        Files.deleteIfExists(Paths.get(fileName));
    }

    public static List<Agent> getAllAgents() {
        return agentTree.getAll();
    }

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
}
