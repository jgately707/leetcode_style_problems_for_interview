package com.interviewprep.java;

import com.interviewprep.java.solutions.Problem02ValidPalindromeSolution;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Problem02ValidPalindromeTest {

    private Problem02ValidPalindrome solver() {
        return Boolean.getBoolean("solutionMode")
            ? new Problem02ValidPalindromeSolution()
            : new Problem02ValidPalindrome();
    }

    @Test
    void acceptsClassicPalindromePhrase() {
        assertTrue(solver().isValidPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    void rejectsNonPalindromePhrase() {
        assertFalse(solver().isValidPalindrome("race a car"));
    }

    @Test
    void treatsEmptyStringAsPalindrome() {
        assertTrue(solver().isValidPalindrome(""));
    }

    @Test
    void treatsPunctuationOnlyInputAsPalindrome() {
        assertTrue(solver().isValidPalindrome(".,!?"));
    }

    @Test
    void handlesMixedLettersAndNumbers() {
        assertTrue(solver().isValidPalindrome("1a2 2A1"));
    }

    @Test
    void handlesSingleCharacterInput() {
        assertTrue(solver().isValidPalindrome("x"));
    }

    @Test
    void returnsFalseForNullInput() {
        assertFalse(solver().isValidPalindrome(null));
    }
}

