package io.github.alekseyshibayev.programmingskills.p9;

/**
 * 896. Monotonic Array
 * https://leetcode.com/problems/monotonic-array/description/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    // 1 1 2 3

    public boolean isMonotonic(int[] nums) {
        Boolean increasing = null;
        int offset1 = 0;
        int offset2 = 1;

        while (offset2 < nums.length) {
            int previous = nums[offset1];
            int next = nums[offset2];

            if (previous == next) {
                offset1++;
                offset2++;
            } else if (previous < next) {
                if (increasing == null) {
                    increasing = true;
                } else {
                    if (increasing) {
                        offset1++;
                        offset2++;
                        continue;
                    } else {
                        return false;
                    }
                }

            } else if (previous > next) {
                if (increasing == null) {
                    increasing = false;
                } else {
                    if (increasing) {
                        return false;
                    } else {
                        offset1++;
                        offset2++;
                        continue;
                    }
                }

            }

        }
        return true;
    }

}