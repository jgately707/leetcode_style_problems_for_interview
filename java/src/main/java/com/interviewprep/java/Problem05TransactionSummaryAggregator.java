package com.interviewprep.java;

import java.util.List;
import java.util.Map;

public class Problem05TransactionSummaryAggregator {

    public static final class Transaction {
        private final String category;
        private final int amount;

        public Transaction(String category, int amount) {
            this.category = category;
            this.amount = amount;
        }

        public String getCategory() {
            return category;
        }

        public int getAmount() {
            return amount;
        }
    }

    public Map<String, Integer> summarizeTransactions(List<Transaction> transactions) {
        // TODO: Write your solution here.
        // Normalize categories by trimming whitespace and converting to lowercase.
        throw new UnsupportedOperationException("TODO: implement summarizeTransactions");
    }
}

