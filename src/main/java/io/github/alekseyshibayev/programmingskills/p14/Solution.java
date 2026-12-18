package io.github.alekseyshibayev.programmingskills.p14;

/**
 * 657. Robot Return to Origin
 * https://leetcode.com/problems/robot-return-to-origin/description/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    public boolean judgeCircle(String moves) {
        char[] charArray = moves.toCharArray();
        int x = 0;
        int y = 0;

        for (char c : charArray) {
            if (c == 'U') {
                y = y + 1;
            } else if (c == 'D') {
                y = y - 1;
            } else if (c == 'L') {
                x = x - 1;
            } else if (c == 'R') {
                x = x + 1;
            }
        }

        return x == 0 && y == 0;
    }

}