package org.example.agent_management.util;

import org.example.agent_management.model.Agent;
import org.example.oop_test.model.ReviewManagement;

import java.util.Comparator;
import java.util.List;

public class SelectionSort {

    public static void sortAgentsByRating(List<Agent> agents) {
        int n = agents.size();

        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;

            // Find the agent with highest rating
            for (int j = i + 1; j < n; j++) {
                double ratingJ = ReviewManagement.calculateAgentRating(agents.get(j).getAgentId());
                double ratingMax = ReviewManagement.calculateAgentRating(agents.get(maxIndex).getAgentId());

                if (ratingJ > ratingMax) {
                    maxIndex = j;
                }
            }

            // Swap if needed
            if (maxIndex != i) {
                Agent temp = agents.get(i);
                agents.set(i, agents.get(maxIndex));
                agents.set(maxIndex, temp);
            }
        }
    }

    // Helper method to get agent rating with caching
    public static class AgentRating implements Comparable<AgentRating> {
        private final Agent agent;
        private final double rating;

        public AgentRating(Agent agent) {
            this.agent = agent;
            this.rating = ReviewManagement.calculateAgentRating(agent.getAgentId());
        }

        public Agent getAgent() {
            return agent;
        }

        public double getRating() {
            return rating;
        }

        @Override
        public int compareTo(AgentRating other) {
            return Double.compare(other.rating, this.rating); // Descending order
        }
    }

    // Optimized version using cached ratings
    public static void sortAgentsByRatingOptimized(List<Agent> agents) {
        int n = agents.size();
        AgentRating[] ratingsArray = new AgentRating[n];

        // Create array with cached ratings
        for (int i = 0; i < n; i++) {
            ratingsArray[i] = new AgentRating(agents.get(i));
        }

        // Selection sort using cached ratings
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (ratingsArray[j].compareTo(ratingsArray[maxIndex]) > 0) {
                    maxIndex = j;
                }
            }

            if (maxIndex != i) {
                // Swap ratings array
                AgentRating tempRating = ratingsArray[i];
                ratingsArray[i] = ratingsArray[maxIndex];
                ratingsArray[maxIndex] = tempRating;

                // Swap agents list
                agents.set(i, ratingsArray[i].getAgent());
                agents.set(maxIndex, ratingsArray[maxIndex].getAgent());
            }
        }
    }

    public static <T> void sort(T[] array, Comparator<T> comparator) {
        if (array == null || array.length <= 1) {
            return;
        }

        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(array[j], array[minIdx]) < 0) {
                    minIdx = j;
                }
            }

            if (minIdx != i) {
                T temp = array[i];
                array[i] = array[minIdx];
                array[minIdx] = temp;
            }
        }
    }
}
