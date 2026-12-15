package io.github.alekseyshibayev.programmingskills.p7;

/**
 * 1822. Sign of the Product of an Array
 * https://leetcode.com/problems/sign-of-the-product-of-an-array/description/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    public int arraySign(int[] nums) {
        boolean positive = true;
        for (int num : nums) {
            if (num < 0) {
                if (positive) {
                    positive = false;
                } else {
                    positive = true;
                }
            } else if (num > 0) {
                continue;
            } else {
                return 0;
            }
        }

        if (positive) {
            return 1;
        } else {
            return -1;
        }
    }

}