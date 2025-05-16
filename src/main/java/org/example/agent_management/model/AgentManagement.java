package org.example.agent_management.model;

import org.example.agent_management.model.Agent;
import java.io.*;
import java.nio.file.*;


public class AgentManagement {
    // Store files in a 'users' directory within the project
    private static final String DATA_DIRECTORY = "G:\\Sem 2\\OOP\\OOP Project\\OOP_test\\agent_data";

    static {
        try {
            // Create the users directory if it doesn't exist
            Files.createDirectories(Paths.get(DATA_DIRECTORY));
        } catch (IOException e) {
            e.printStackTrace();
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

    public static Agent loadAgent(String agentId) throws IOException {
        String fileName = DATA_DIRECTORY + File.separator + agentId + ".txt";
        Agent agent = new Agent();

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
        if (agentId == null || agentId.trim().isEmpty()) {
            return false;
        }
        String fileName = DATA_DIRECTORY + File.separator + agentId + ".txt";
        return Files.exists(Paths.get(fileName));
    }

    public static void deleteAgent(String agentId) throws IOException {
        if (agentId == null || agentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Agent ID cannot be null or empty");
        }
        String fileName = DATA_DIRECTORY + File.separator + agentId + ".txt";
        Files.deleteIfExists(Paths.get(fileName));
    }
}
