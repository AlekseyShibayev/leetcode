package io.github.alekseyshibayev.programmingskills.p17;

/**
 * 1672. Richest Customer Wealth
 * https://leetcode.com/problems/richest-customer-wealth/description/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    public int maximumWealth(int[][] accounts) {
        int result = 0;
        for (int[] account : accounts) {
            int count = 0;

            for (int value : account) {
                count = count + value;
            }

            if (count > result) {
                result = count;
            }

        }
        return result;
    }

}