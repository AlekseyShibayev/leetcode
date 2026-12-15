package io.github.alekseyshibayev.programmingskills.p8;

import java.util.Arrays;

/**
 * 1502. Can Make Arithmetic Progression From Sequence
 * https://leetcode.com/problems/can-make-arithmetic-progression-from-sequence/description/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    public boolean canMakeArithmeticProgression(int[] arr) {
        Arrays.sort(arr);
        int range = arr[1] - arr[0];

        for (int i = 1; i < arr.length - 1; i++) {
            if (arr[i] + range == arr[i + 1]) {
                continue;
            } else {
                return false;
            }

        }
        return true;
    }

}