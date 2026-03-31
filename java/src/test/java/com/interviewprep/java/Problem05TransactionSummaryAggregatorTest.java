package com.interviewprep.java;

import com.interviewprep.java.Problem05TransactionSummaryAggregator.Transaction;
import com.interviewprep.java.solutions.Problem05TransactionSummaryAggregatorSolution;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Problem05TransactionSummaryAggregatorTest {

    private Problem05TransactionSummaryAggregator solver() {
        return Boolean.getBoolean("solutionMode")
            ? new Problem05TransactionSummaryAggregatorSolution()
            : new Problem05TransactionSummaryAggregator();
    }

    private Transaction transaction(String category, int amount) {
        return new Transaction(category, amount);
    }

    @Test
    void summarizesBasicCategoryTotals() {
        List<Transaction> transactions = List.of(
            transaction("office", 100),
            transaction("travel", 250),
            transaction("office", 50)
        );

        Map<String, Integer> expected = new LinkedHashMap<>();
        expected.put("office", 150);
        expected.put("travel", 250);

        assertEquals(expected, solver().summarizeTransactions(transactions));
    }

    @Test
    void normalizesWhitespaceAndLetterCasing() {
        List<Transaction> transactions = List.of(
            transaction(" Travel ", 20),
            transaction("travel", 30),
            transaction("TRAVEL", 10)
        );

        Map<String, Integer> expected = new LinkedHashMap<>();
        expected.put("travel", 60);

        assertEquals(expected, solver().summarizeTransactions(transactions));
    }

    @Test
    void handlesNegativeAndZeroAmounts() {
        List<Transaction> transactions = List.of(
            transaction("sales", 100),
            transaction("sales", -25),
            transaction("sales", 0)
        );

        Map<String, Integer> expected = new LinkedHashMap<>();
        expected.put("sales", 75);

        assertEquals(expected, solver().summarizeTransactions(transactions));
    }

    @Test
    void ignoresNullAndBlankCategories() {
        List<Transaction> transactions = List.of(
            transaction(null, 50),
            transaction("   ", 20),
            transaction("support", 15)
        );

        Map<String, Integer> expected = new LinkedHashMap<>();
        expected.put("support", 15);

        assertEquals(expected, solver().summarizeTransactions(transactions));
    }

    @Test
    void aggregatesRepeatedCategoriesAcrossManyEntries() {
        List<Transaction> transactions = List.of(
            transaction("hardware", 40),
            transaction("software", 70),
            transaction("hardware", 10),
            transaction("software", 5),
            transaction("hardware", 50)
        );

        Map<String, Integer> expected = new LinkedHashMap<>();
        expected.put("hardware", 100);
        expected.put("software", 75);

        assertEquals(expected, solver().summarizeTransactions(transactions));
    }

    @Test
    void returnsEmptyMapForEmptyList() {
        assertEquals(new LinkedHashMap<>(), solver().summarizeTransactions(List.of()));
    }

    @Test
    void returnsEmptyMapForNullInput() {
        assertEquals(new LinkedHashMap<>(), solver().summarizeTransactions(null));
    }
}

