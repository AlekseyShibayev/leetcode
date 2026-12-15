package io.github.alekseyshibayev.programmingskills.p11;

/**
 * 58. Length of Last Word
 * https://leetcode.com/problems/length-of-last-word/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    public int lengthOfLastWord(String s) {
        int result = 0;
        boolean calcStarted = false;

        char[] charArray = s.toCharArray();

        for (int i = charArray.length - 1; i >= 0; i--) {
            char c = charArray[i];

            if (c == ' ') {

                if (calcStarted) {
                    return result;
                } else {
                    continue;
                }

            } else {

                if (calcStarted) {
                    result++;
                } else {
                    calcStarted = true;
                    result++;
                }

            }

        }

        return result;
    }

}