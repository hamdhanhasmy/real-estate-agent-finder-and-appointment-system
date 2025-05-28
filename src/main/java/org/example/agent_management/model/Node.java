package org.example.agent_management.model;

public class Node {
    // Data fields
    public int agentId;        // Agent ID
    public double rating;      // Agent rating
    public Node left;          // Left child
    public Node right;         // Right child

    // Constructor
    public Node(int agentId, double rating) {
        this.agentId = agentId;
        this.rating = rating;
        this.left = null;
        this.right = null;
    }

    // Display node information
    public void display() {
        System.out.println("Agent ID: " + agentId + ", Rating: " + rating);
    }
}
