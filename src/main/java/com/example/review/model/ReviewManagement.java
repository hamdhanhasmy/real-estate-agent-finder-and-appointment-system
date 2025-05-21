package com.example.review.model;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ReviewManagement {
    private static final String REVIEW_DIRECTORY = "G:\\Sem 2\\OOP\\OOP Project\\OOP_test\\review_data";

    //private static final BinarySearchTree<AgentReview> reviewTree = new BinarySearchTree<>();
    //private static final Map<String, List<AgentReview>> agentReviewsMap = new ConcurrentHashMap<>();

    static {
        try {
            Files.createDirectories(Paths.get(REVIEW_DIRECTORY));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Method to save a review for an agent
    public static void saveReview(String reviewId, String agentId, int rating, String headline, String comment) {
        if (agentId == null || agentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Agent ID cannot be null or empty");
        }
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        // Save the review to the review file
        Path reviewFilePath = Paths.get(REVIEW_DIRECTORY, "review_" + agentId + ".txt");
        try {
            Files.createDirectories(reviewFilePath.getParent());
            try (BufferedWriter writer = Files.newBufferedWriter(reviewFilePath, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
                writer.write("ReviewID: " + reviewId + "\n");
                writer.write("AgentID: " + agentId + "\n");
                writer.write("Rating: " + rating + "\n");
                if (headline != null && !headline.trim().isEmpty()) {
                    writer.write("Headline: " + headline.trim() + "\n");
                }
                if (comment != null && !comment.trim().isEmpty()) {
                    writer.write("Comment: " + comment.trim() + "\n");
                }
                writer.write("---\n"); // Separator between reviews
                writer.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to save review: " + e.getMessage());
        }
    }

    // Method to calculate the average rating for an agent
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

    // Method to delete a review
    public static boolean deleteReview(String agentId) {
        if (agentId == null || agentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Agent ID cannot be null or empty");
        }

        Path reviewFilePath = Paths.get(REVIEW_DIRECTORY, "review_" + agentId + ".txt");
        if (!Files.exists(reviewFilePath)) {
            return false;
        }

        try {
            Files.delete(reviewFilePath);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to delete review: " + e.getMessage());
        }
    }
}

