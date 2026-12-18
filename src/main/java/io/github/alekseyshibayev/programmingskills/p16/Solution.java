package io.github.alekseyshibayev.programmingskills.p16;

/**
 * 1041. Robot Bounded In Circle
 * https://leetcode.com/problems/robot-bounded-in-circle/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    public boolean isRobotBounded(String instructions) {
        int count = 0;
        Robot robot = new Robot();

        char[] charArray = instructions.toCharArray();

        while (count <= 1000) {
            for (char c : charArray) {
                if (c == 'G') {
                    robot.doStep();
                } else if (c == 'L') {
                    robot.turnLeft();
                } else if (c == 'R') {
                    robot.turnRight();
                } else {
                    throw new IllegalArgumentException();
                }
                count++;
            }

            if (robot.isReturnToBase()) {
                return true;
            }
        }

        return false;
    }

    static class Robot {

        int x = 0;
        int y = 0;
        Direction direction = Direction.UP;

        public boolean isReturnToBase() {
            return x == 0 && y == 0;
        }

        public void doStep() {
            if (Direction.UP.equals(direction)) {
                y = y + 1;
            } else if (Direction.DOWN.equals(direction)) {
                y = y - 1;
            } else if (Direction.LEFT.equals(direction)) {
                x = x - 1;
            } else if (Direction.RIGHT.equals(direction)){
                x = x + 1;
            } else {
                throw new IllegalArgumentException();
            }
        }

        public void turnLeft() {
            if (Direction.UP.equals(direction)) {
                direction = Direction.LEFT;
            } else if (Direction.DOWN.equals(direction)) {
                direction = Direction.RIGHT;
            } else if (Direction.LEFT.equals(direction)) {
                direction = Direction.DOWN;
            }  else if (Direction.RIGHT.equals(direction)){
                direction = Direction.UP;
            } else {
                throw new IllegalArgumentException();
            }
        }

        public void turnRight() {
            if (Direction.UP.equals(direction)) {
                direction = Direction.RIGHT;
            } else if (Direction.DOWN.equals(direction)) {
                direction = Direction.LEFT;
            } else if (Direction.LEFT.equals(direction)) {
                direction = Direction.UP;
            }  else if (Direction.RIGHT.equals(direction)){
                direction = Direction.DOWN;
            } else {
                throw new IllegalArgumentException();
            }
        }
    }

    private enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

}