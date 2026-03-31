package com.interviewprep.java.solutions;

import com.interviewprep.java.Problem05TransactionSummaryAggregator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Problem05TransactionSummaryAggregatorSolution extends Problem05TransactionSummaryAggregator {

    @Override
    public Map<String, Integer> summarizeTransactions(List<Transaction> transactions) {
        Map<String, Integer> totalsByCategory = new LinkedHashMap<>();

        if (transactions == null || transactions.isEmpty()) {
            return totalsByCategory;
        }

        for (Transaction transaction : transactions) {
            if (transaction == null || transaction.getCategory() == null) {
                continue;
            }

            String normalizedCategory = transaction.getCategory().trim().toLowerCase();

            if (normalizedCategory.isEmpty()) {
                continue;
            }

            totalsByCategory.put(
                normalizedCategory,
                totalsByCategory.getOrDefault(normalizedCategory, 0) + transaction.getAmount()
            );
        }

        return totalsByCategory;
    }
}

