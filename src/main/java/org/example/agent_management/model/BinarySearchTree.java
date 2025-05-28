package org.example.agent_management.model;

import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree {
    private Node root;

    public BinarySearchTree() {
        this.root = null;
    }

    // Insert a new agent into the tree
    public void insert(int agentId, double rating) {
        Node newNode = new Node(agentId, rating);

        if (root == null) {
            root = newNode;
            return;
        }

        Node current = root;
        Node parent;

        while (true) {
            parent = current;

            // Go left if agent ID is smaller
            if (agentId < current.agentId) {
                current = current.left;
                if (current == null) {
                    parent.left = newNode;
                    return;
                }
            }
            // Go right if agent ID is larger
            else {
                current = current.right;
                if (current == null) {
                    parent.right = newNode;
                    return;
                }
            }
        }
    }

    // Find an agent by ID
    public Node find(int agentId) {
        Node current = root;

        while (current != null) {
            if (current.agentId == agentId) {
                return current;
            }

            if (agentId < current.agentId) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    // Delete an agent by ID
    public boolean delete(int agentId) {
        Node current = root;
        Node parent = root;
        boolean isLeftChild = true;

        // Find the node to delete
        while (current != null && current.agentId != agentId) {
            parent = current;
            if (agentId < current.agentId) {
                isLeftChild = true;
                current = current.left;
            } else {
                isLeftChild = false;
                current = current.right;
            }
        }

        if (current == null) {
            return false; // Node not found
        }

        // Case 1: Leaf node (no children)
        if (current.left == null && current.right == null) {
            if (current == root) {
                root = null;
            } else if (isLeftChild) {
                parent.left = null;
            } else {
                parent.right = null;
            }
        }
        // Case 2: Node with one child
        else if (current.right == null) { // Only left child
            if (current == root) {
                root = current.left;
            } else if (isLeftChild) {
                parent.left = current.left;
            } else {
                parent.right = current.left;
            }
        }
        else if (current.left == null) { // Only right child
            if (current == root) {
                root = current.right;
            } else if (isLeftChild) {
                parent.left = current.right;
            } else {
                parent.right = current.right;
            }
        }
        // Case 3: Node with two children
        else {
            Node successor = getSuccessor(current);

            if (current == root) {
                root = successor;
            } else if (isLeftChild) {
                parent.left = successor;
            } else {
                parent.right = successor;
            }

            successor.left = current.left;
        }

        return true;
    }

    // Get the successor (smallest node in right subtree)
    private Node getSuccessor(Node node) {
        Node successorParent = node;
        Node successor = node;
        Node current = node.right;

        while (current != null) {
            successorParent = successor;
            successor = current;
            current = current.left;
        }

        if (successor != node.right) {
            successorParent.left = successor.right;
            successor.right = node.right;
        }

        return successor;
    }

    // Get all agents in order
    public List<Node> getAll() {
        List<Node> nodes = new ArrayList<>();
        inOrderTraversal(root, nodes);
        return nodes;
    }

    // In-order traversal to get all nodes
    private void inOrderTraversal(Node node, List<Node> nodes) {
        if (node != null) {
            inOrderTraversal(node.left, nodes);
            nodes.add(node);
            inOrderTraversal(node.right, nodes);
        }
    }
}