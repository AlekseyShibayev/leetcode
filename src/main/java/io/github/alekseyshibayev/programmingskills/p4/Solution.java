package io.github.alekseyshibayev.programmingskills.p4;

/**
 * 459. Repeated Substring Pattern
 * https://leetcode.com/problems/repeated-substring-pattern/description/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    public boolean repeatedSubstringPattern(String s) {
        for (int i = 1; i < s.length(); i++) {
            String left = s.substring(0, i);
            String right = s.substring(i);
            if (left.equals(right)) {
                return true;
            }

            String[] magicSplit = magicSplit(right, i);
            if (magicSplit == null) {
                continue;
            }

            boolean matchResult = match(magicSplit, left);
            if (matchResult) {
                return true;
            }
        }

        return false;
    }

    private String[] magicSplit(String source, int length) {
        int remainder = source.length() % length;
        if (remainder == 0) {
            String regexp = "(?<=\\G.{%s})".formatted(length);
            return source.split(regexp);
        } else {
            return null;
        }
    }

    private boolean match(String[] array, String string) {
        for (String substring : array) {
            if (string.equals(substring)) {
                continue;
            } else {
                return false;
            }
        }
        return true;
    }

}