package com.example.review.model;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class ReviewManagementnew {
    private static final String REVIEW_DIRECTORY = "G:\\Sem 2\\OOP\\OOP Project\\OOP_test\\review_data";

    // Initialize review directory
    static {
        try {
            Files.createDirectories(Paths.get(REVIEW_DIRECTORY));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Save a new review
    public static void saveReview(String reviewId, int agentId, int rating, String headline, String comment) {
        // Validate inputs
        if (agentId <= 0) {
            throw new IllegalArgumentException("Agent ID must be positive");
        }
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }

        // Save review to file
        Path reviewFilePath = Paths.get(REVIEW_DIRECTORY, "review_" + agentId + ".txt");
        try {
            Files.createDirectories(reviewFilePath.getParent());

            try (BufferedWriter writer = Files.newBufferedWriter(reviewFilePath,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND)) {
                // Write review details
                writer.write("ReviewID: " + reviewId + "\n");
                writer.write("AgentID: " + agentId + "\n");
                writer.write("Rating: " + rating + "\n");

                if (headline != null && !headline.trim().isEmpty()) {
                    writer.write("Headline: " + headline.trim() + "\n");
                }
                if (comment != null && !comment.trim().isEmpty()) {
                    writer.write("Comment: " + comment.trim() + "\n");
                }

                writer.write("---\n"); // Review separator
                writer.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to save review: " + e.getMessage());
        }
    }

    // Calculate average rating for an agent
    public static double calculateAgentRating(int agentId) {
        try {
            File reviewFile = new File(REVIEW_DIRECTORY, "review_" + agentId + ".txt");
            if (!reviewFile.exists()) {
                return 0.0;
            }

            // Collect all ratings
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

            // Calculate average
            if (ratings.isEmpty()) {
                return 0.0;
            }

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

    // Delete all reviews for an agent
    public static boolean deleteReview(int agentId) {
        if (agentId <= 0) {
            throw new IllegalArgumentException("Agent ID must be positive");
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