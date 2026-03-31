package com.interviewprep.java.solutions;

import com.interviewprep.java.Problem04MergeOverlappingIntervals;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Problem04MergeOverlappingIntervalsSolution extends Problem04MergeOverlappingIntervals {

    @Override
    public int[][] mergeIntervals(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0][0];
        }

        int[][] normalizedIntervals = new int[intervals.length][2];

        for (int index = 0; index < intervals.length; index++) {
            int start = intervals[index][0];
            int end = intervals[index][1];

            if (start <= end) {
                normalizedIntervals[index] = new int[]{start, end};
            } else {
                normalizedIntervals[index] = new int[]{end, start};
            }
        }

        Arrays.sort(normalizedIntervals, (left, right) -> Integer.compare(left[0], right[0]));

        List<int[]> merged = new ArrayList<>();
        int[] current = normalizedIntervals[0].clone();

        for (int index = 1; index < normalizedIntervals.length; index++) {
            int[] next = normalizedIntervals[index];

            if (next[0] <= current[1]) {
                current[1] = Math.max(current[1], next[1]);
            } else {
                merged.add(current);
                current = next.clone();
            }
        }

        merged.add(current);
        return merged.toArray(new int[0][]);
    }
}

