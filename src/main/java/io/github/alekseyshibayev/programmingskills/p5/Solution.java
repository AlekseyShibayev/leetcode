package io.github.alekseyshibayev.programmingskills.p5;

/**
 * 283. Move Zeroes
 * https://leetcode.com/problems/move-zeroes/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    //  "0,1,0,3,12; 1,3,12,0,0"
    public void moveZeroes(int[] nums) {
        int offset1 = 0;
        int offset2 = 1;

        while (offset2 < nums.length) {
            if (nums[offset1] == 0) {
                if (nums[offset2] == 0) {
                    offset2++;
                } else {
                    nums[offset1] = nums[offset2];
                    nums[offset2] = 0;
                    offset1++;
                    offset2++;
                }
            } else {
                offset1++;
                offset2++;
            }
        }
    }

}