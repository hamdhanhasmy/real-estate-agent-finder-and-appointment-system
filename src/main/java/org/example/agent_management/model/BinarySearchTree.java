package org.example.agent_management.model;

import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree<T extends Comparable<T>> {
    private Node root;

    private class Node {
        T data;
        Node left, right;

        Node(T data) {
            this.data = data;
            left = right = null;
        }
    }

    public void insert(T data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node root, T data) {
        if (root == null) {
            return new Node(data);
        }

        int comparison = data.compareTo(root.data);
        if (comparison < 0) {
            root.left = insertRec(root.left, data);
        } else if (comparison > 0) {
            root.right = insertRec(root.right, data);
        }

        return root;
    }

    public T find(T data) {
        return findRec(root, data);
    }

    private T findRec(Node root, T data) {
        if (root == null || data == null) {
            return null;
        }

        int comparison = data.compareTo(root.data);
        if (comparison == 0) {
            return root.data;
        }

        return comparison < 0 ? findRec(root.left, data) : findRec(root.right, data);
    }

    public boolean exists(T data) {
        return findRec(root, data) != null;
    }

    public void delete(T data) {
        root = deleteRec(root, data);
    }

    private Node deleteRec(Node root, T data) {
        if (root == null) {
            return null;
        }

        int comparison = data.compareTo(root.data);
        if (comparison < 0) {
            root.left = deleteRec(root.left, data);
        } else if (comparison > 0) {
            root.right = deleteRec(root.right, data);
        } else {
            // Node with only one child or no child
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // Node with two children: Get the inorder successor
            root.data = minValue(root.right);
            root.right = deleteRec(root.right, root.data);
        }

        return root;
    }

    private T minValue(Node root) {
        T minv = root.data;
        while (root.left != null) {
            minv = root.left.data;
            root = root.left;
        }
        return minv;
    }

    public List<T> getAll() {
        List<T> items = new ArrayList<>();
        inorderTraversal(root, items);
        return items;
    }

    private void inorderTraversal(Node root, List<T> items) {
        if (root != null) {
            inorderTraversal(root.left, items);
            items.add(root.data);
            inorderTraversal(root.right, items);
        }
    }
}