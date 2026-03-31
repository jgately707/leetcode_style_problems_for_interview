package com.interviewprep.java.solutions;

import com.interviewprep.java.Problem02ValidPalindrome;

public class Problem02ValidPalindromeSolution extends Problem02ValidPalindrome {

    @Override
    public boolean isValidPalindrome(String text) {
        if (text == null) {
            return false;
        }

        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(text.charAt(left))) {
                left++;
            }

            while (left < right && !Character.isLetterOrDigit(text.charAt(right))) {
                right--;
            }

            if (Character.toLowerCase(text.charAt(left)) != Character.toLowerCase(text.charAt(right))) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}

