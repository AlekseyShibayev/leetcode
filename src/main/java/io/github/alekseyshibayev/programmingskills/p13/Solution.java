package io.github.alekseyshibayev.programmingskills.p13;

import java.util.ArrayList;
import java.util.List;

/**
 * 682. Baseball Game
 * https://leetcode.com/problems/baseball-game/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    public int calPoints(String[] operations) {
        List<String> result = new ArrayList<>();

        for (String operation : operations) {
            switch (operation) {
                case "C" -> result.removeLast();
                case "D" -> {
                    int last = Integer.parseInt(result.getLast());
                    result.add(String.valueOf( last * 2 ));
                }
                case "+" -> {
                    int size = result.size();
                    int sum = Integer.parseInt(result.getLast()) + Integer.parseInt(result.get(size - 2));
                    result.add(String.valueOf(sum));
                }
                default -> result.add(operation);
            }
        }

        return getSum(result);
    }

    private static int getSum(List<String> result) {
        int counter = 0;
        for (String num : result) {
            int i = Integer.parseInt(num);
            counter = counter + i;
        }
        return counter;
    }

}