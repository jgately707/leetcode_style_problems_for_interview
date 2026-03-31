package com.interviewprep.java;

import com.interviewprep.java.solutions.Problem04MergeOverlappingIntervalsSolution;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class Problem04MergeOverlappingIntervalsTest {

    private Problem04MergeOverlappingIntervals solver() {
        return Boolean.getBoolean("solutionMode")
            ? new Problem04MergeOverlappingIntervalsSolution()
            : new Problem04MergeOverlappingIntervals();
    }

    @Test
    void mergesStandardOverlappingIntervals() {
        int[][] input = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        int[][] expected = {{1, 6}, {8, 10}, {15, 18}};
        assertArrayEquals(expected, solver().mergeIntervals(input));
    }

    @Test
    void mergesTouchingIntervals() {
        int[][] input = {{1, 4}, {4, 5}};
        int[][] expected = {{1, 5}};
        assertArrayEquals(expected, solver().mergeIntervals(input));
    }

    @Test
    void handlesUnsortedInput() {
        int[][] input = {{8, 10}, {1, 3}, {2, 6}, {15, 18}};
        int[][] expected = {{1, 6}, {8, 10}, {15, 18}};
        assertArrayEquals(expected, solver().mergeIntervals(input));
    }

    @Test
    void handlesNestedIntervals() {
        int[][] input = {{1, 10}, {2, 3}, {4, 8}};
        int[][] expected = {{1, 10}};
        assertArrayEquals(expected, solver().mergeIntervals(input));
    }

    @Test
    void normalizesIntervalsWithReversedBounds() {
        int[][] input = {{5, 3}, {1, 2}, {2, 4}};
        int[][] expected = {{1, 5}};
        assertArrayEquals(expected, solver().mergeIntervals(input));
    }

    @Test
    void handlesNegativeRanges() {
        int[][] input = {{-5, -3}, {-4, 1}, {3, 6}};
        int[][] expected = {{-5, 1}, {3, 6}};
        assertArrayEquals(expected, solver().mergeIntervals(input));
    }

    @Test
    void handlesSingleIntervalInput() {
        int[][] input = {{7, 9}};
        int[][] expected = {{7, 9}};
        assertArrayEquals(expected, solver().mergeIntervals(input));
    }

    @Test
    void returnsEmptyArrayForEmptyInput() {
        assertArrayEquals(new int[0][0], solver().mergeIntervals(new int[0][0]));
    }

    @Test
    void returnsEmptyArrayForNullInput() {
        assertArrayEquals(new int[0][0], solver().mergeIntervals(null));
    }
}

