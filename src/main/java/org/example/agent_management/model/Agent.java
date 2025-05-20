package org.example.agent_management.model;

public class Agent implements Comparable<Agent> {
    private String agentId;
    private String fullName;
    private String location;
    private String contactNumber;

    // Default constructor
    public Agent() {}

    // Parameterized constructor
    public Agent(String agentId, String fullName, String location, String contactNumber) {
        this.agentId = agentId;
        this.fullName = fullName;
        this.location = location;
        this.contactNumber = contactNumber;
    }

    // Getters and Setters
    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return "AgentID: " + agentId + "\n" +
                "Full Name: " + fullName + "\n" +
                "Location: " + location + "\n" +
                "Contact Number: " + contactNumber;
    }
}
