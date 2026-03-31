package com.interviewprep.java.solutions;

import com.interviewprep.java.Problem01TwoSumVariant;
import java.util.HashMap;
import java.util.Map;

public class Problem01TwoSumVariantSolution extends Problem01TwoSumVariant {

    @Override
    public int[] findPairIndices(int[] numbers, int target) {
        if (numbers == null || numbers.length < 2) {
            return new int[0];
        }

        Map<Integer, Integer> seenIndices = new HashMap<>();

        for (int index = 0; index < numbers.length; index++) {
            int currentValue = numbers[index];
            int neededValue = target - currentValue;

            if (seenIndices.containsKey(neededValue)) {
                return new int[]{seenIndices.get(neededValue), index};
            }

            seenIndices.putIfAbsent(currentValue, index);
        }

        return new int[0];
    }
}

