package com.interviewprep.java;

import com.interviewprep.java.solutions.Problem03FirstNonRepeatingCharacterSolution;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Problem03FirstNonRepeatingCharacterTest {

    private Problem03FirstNonRepeatingCharacter solver() {
        return Boolean.getBoolean("solutionMode")
            ? new Problem03FirstNonRepeatingCharacterSolution()
            : new Problem03FirstNonRepeatingCharacter();
    }

    @Test
    void findsFirstUniqueCharacterInSimpleWord() {
        assertEquals(0, solver().firstUniqueCharacterIndex("leetcode"));
    }

    @Test
    void findsFirstUniqueCharacterInLongerWord() {
        assertEquals(2, solver().firstUniqueCharacterIndex("loveleetcode"));
    }

    @Test
    void returnsNegativeOneWhenAllCharactersRepeat() {
        assertEquals(-1, solver().firstUniqueCharacterIndex("aabbcc"));
    }

    @Test
    void handlesSingleCharacterInput() {
        assertEquals(0, solver().firstUniqueCharacterIndex("z"));
    }

    @Test
    void handlesRepeatedValuesWithOneUniqueCharacterInMiddle() {
        assertEquals(1, solver().firstUniqueCharacterIndex("swiss"));
    }

    @Test
    void handlesLateUniqueCharacter() {
        assertEquals(4, solver().firstUniqueCharacterIndex("aabbcddef"));
    }

    @Test
    void returnsNegativeOneForEmptyString() {
        assertEquals(-1, solver().firstUniqueCharacterIndex(""));
    }

    @Test
    void returnsNegativeOneForNullInput() {
        assertEquals(-1, solver().firstUniqueCharacterIndex(null));
    }
}

