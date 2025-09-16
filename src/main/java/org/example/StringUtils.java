package org.example;

public class StringUtils {
    public boolean isPalindrome(String input) {
        if (input == null) return false;
        String reversed = reverse(input);
        return input.equals(reversed);
    }
    public String reverse(String input) {
        if (input == null) return null;
        return new StringBuilder(input).reverse().toString();
    }
    public boolean isBlank(String input) {
        return input == null || input.trim().isEmpty();
    }
}