package io.github.alekseyshibayev.programmingskills.p18;

import java.util.HashSet;
import java.util.Set;

/**
 * 1572. Matrix Diagonal Sum
 * https://leetcode.com/problems/matrix-diagonal-sum/description/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    public int diagonalSum(int[][] mat) {
        Set<Point> points = new HashSet<>();

        down(mat, points);
        up(mat, points);

        int sum = 0;
        for (Point point : points) {
            int value = getValue(mat, point);
            sum = sum + value;
        }

        return sum;
    }

    private static int getValue(int[][] mat, Point point) {
        int[] ints = mat[point.y];
        return ints[point.x];
    }

    private void down(int[][] mat, Set<Point> points) {
        int x = 0;
        int y = 0;
        while (true) {
            var point = new Point(x, y);
            if (canMove(mat, point)) {
                points.add(point);
                x = x + 1;
                y = y + 1;
            } else {
                break;
            }
        }
    }

    private void up(int[][] mat, Set<Point> points) {
        int x = 0;
        int y = mat.length - 1;
        while (true) {
            var point = new Point(x, y);
            if (canMove(mat, point)) {
                points.add(point);
                x = x + 1;
                y = y - 1;
            } else {
                break;
            }
        }
    }

    private boolean canMove(int[][] matrix, Point point) {
        int length = matrix[0].length;
        int width = matrix.length;
        return point.x < length && point.y < width;
    }

    private record Point(int x, int y) {
    }

}