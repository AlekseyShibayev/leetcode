package io.github.alekseyshibayev.programmingskills.p10;

/**
 * 13. Roman to Integer
 * https://leetcode.com/problems/roman-to-integer/description/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    /**
     * Roman numerals are represented by seven different symbols: I, V, X, L, C, D and M.
     *
     * Symbol       Value
     * I             1
     * V             5
     * X             10
     * L             50
     * C             100
     * D             500
     * M             1000
     * For example, 2 is written as II in Roman numeral, just two ones added together.
     * 12 is written as XII, which is simply X + II. The number 27 is written as XXVII, which is XX + V + II.
     *
     * Roman numerals are usually written largest to smallest from left to right.
     * However, the numeral for four is not IIII. Instead, the number four is written as IV.
     * Because the one is before the five we subtract it making four.
     * The same principle applies to the number nine, which is written as IX. There are six instances where subtraction is used:
     *
     * I can be placed before V (5) and X (10) to make 4 and 9.
     * X can be placed before L (50) and C (100) to make 40 and 90.
     * C can be placed before D (500) and M (1000) to make 400 and 900.
     * Given a roman numeral, convert it to an integer.
     */
    public int romanToInt(String s) {
        int result = 0;

        char[] charArray = s.toCharArray();
        int offset1 = 0;
        int offset2 = 1;

        while (offset1 < charArray.length) {
            char first = charArray[offset1];
            if (offset1 == charArray.length - 1) {
                result = result + get(first);
                return result;
            }

            char second = charArray[offset2];
            Integer subtraction = getSubtraction(first, second);
            if (subtraction == null) {
                result = result + get(first);
                offset1++;
                offset2++;
            } else {
                result = result + subtraction;
                offset1 = offset1 + 2;
                offset2 = offset2 + 2;
            }
        }

        return result;
    }

    private int get(char c) {
        if (c == 'I') {
            return 1;
        } else if (c == 'V') {
            return 5;
        } else if (c == 'X') {
            return 10;
        } else if (c == 'L') {
            return 50;
        } else if (c == 'C') {
            return 100;
        } else if (c == 'D') {
            return 500;
        } else if (c == 'M') {
            return 1000;
        }
        throw new IllegalArgumentException();
    }

    /**
     * IV 4
     * IX 9
     * XL 40
     * XC 90
     * CD 400
     * CM 900
     */
    private Integer getSubtraction(char first, char second) {
        if (first == 'I' && second == 'V') {
            return 4;
        } else if (first == 'I' && second == 'X') {
            return 9;
        } else if (first == 'X' && second == 'L') {
            return 40;
        } else if (first == 'X' && second == 'C') {
            return 90;
        } else if (first == 'C' && second == 'D') {
            return 400;
        } else if (first == 'C' && second == 'M') {
            return 900;
        } else {
            return null;
        }
    }

}