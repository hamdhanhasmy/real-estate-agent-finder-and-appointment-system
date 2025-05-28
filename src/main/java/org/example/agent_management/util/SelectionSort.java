package org.example.agent_management.util;

import org.example.agent_management.model.Agent;
import org.example.agent_management.model.ReviewManagement;

import java.util.List;

public class SelectionSort {

    // Sort agents by their ratings (basic version)
    public static void sortAgentsByRating(List<Agent> agents) {
        int n = agents.size();
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;

            // Find agent with the highest rating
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
}
