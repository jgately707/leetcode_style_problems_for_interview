package com.interviewprep.java.solutions;

import com.interviewprep.java.Problem03FirstNonRepeatingCharacter;
import java.util.LinkedHashMap;
import java.util.Map;

public class Problem03FirstNonRepeatingCharacterSolution extends Problem03FirstNonRepeatingCharacter {

    @Override
    public int firstUniqueCharacterIndex(String text) {
        if (text == null || text.isEmpty()) {
            return -1;
        }

        Map<Character, Integer> counts = new LinkedHashMap<>();

        for (char currentCharacter : text.toCharArray()) {
            counts.put(currentCharacter, counts.getOrDefault(currentCharacter, 0) + 1);
        }

        for (int index = 0; index < text.length(); index++) {
            if (counts.get(text.charAt(index)) == 1) {
                return index;
            }
        }

        return -1;
    }
}

