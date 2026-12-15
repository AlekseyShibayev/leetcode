package io.github.alekseyshibayev.programmingskills.p6;

/**
 * 66. Plus One
 * https://leetcode.com/problems/plus-one/description/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    public int[] plusOne(int[] digits) {
        int length = digits.length;
        if (digits[length - 1] == 9) {
            if (allOf(digits, 9)) {
                int[] newArray = new int[length + 1];
                init(newArray);
                newArray[0] = 1;
                return newArray;
            } else {
                for (int i = digits.length - 1; i >= 0; i--) {
                    int previous = digits[i - 1];
                    if (previous == 9) {
                        digits[i] = 0;
                    } else {
                        digits[i - 1] = previous + 1;
                        digits[i] = 0;
                        break;
                    }
                }
                return digits;
            }
        } else {
            int last = digits[length - 1];
            last++;
            digits[length - 1] = last;
            return digits;
        }
    }

    private void init(int[] array) {
        for (int i : array) {
            array[i] = 0;
        }
    }

    private boolean allOf(int[] digits, int i) {
        for (int digit : digits) {
            if (digit == i) {
                continue;
            } else {
                return false;
            }
        }
        return true;
    }

}