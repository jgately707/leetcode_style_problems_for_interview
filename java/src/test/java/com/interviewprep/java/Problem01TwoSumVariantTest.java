package com.interviewprep.java;

import com.interviewprep.java.solutions.Problem01TwoSumVariantSolution;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class Problem01TwoSumVariantTest {

    private Problem01TwoSumVariant solver() {
        return Boolean.getBoolean("solutionMode")
            ? new Problem01TwoSumVariantSolution()
            : new Problem01TwoSumVariant();
    }

    @Test
    void findsPairInBasicCase() {
        assertArrayEquals(new int[]{0, 1}, solver().findPairIndices(new int[]{2, 7, 11, 15}, 9));
    }

    @Test
    void returnsEarliestMatchingPairWhenMultipleAnswersExist() {
        assertArrayEquals(new int[]{1, 2}, solver().findPairIndices(new int[]{1, 4, 2, 3, 5}, 6));
    }

    @Test
    void handlesRepeatedValues() {
        assertArrayEquals(new int[]{0, 1}, solver().findPairIndices(new int[]{3, 3, 4, 5}, 6));
    }

    @Test
    void handlesNegativeNumbersAndZero() {
        assertArrayEquals(new int[]{1, 2}, solver().findPairIndices(new int[]{4, -2, 11, 2, 7}, 9));
    }

    @Test
    void returnsEmptyArrayWhenNoSolutionExists() {
        assertArrayEquals(new int[0], solver().findPairIndices(new int[]{1, 2, 3}, 20));
    }

    @Test
    void returnsEmptyArrayForSingleElementInput() {
        assertArrayEquals(new int[0], solver().findPairIndices(new int[]{5}, 5));
    }

    @Test
    void returnsEmptyArrayForNullInput() {
        assertArrayEquals(new int[0], solver().findPairIndices(null, 10));
    }
}

