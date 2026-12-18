package io.github.alekseyshibayev.programmingskills.p15;

import java.util.List;

/**
 * 1275. Find Winner on a Tic Tac Toe Game
 * https://leetcode.com/problems/find-winner-on-a-tic-tac-toe-game/?envType=study-plan-v2&envId=programming-skills
 */
class Solution {

    private static final String A = "A";
    private static final String B = "B";
    private static final String DRAW = "Draw";
    private static final String PENDING = "Pending";

    private static final List<List<int[]>> WINNING_ROWS = List.of(
            List.of(new int[]{0, 0}, new int[]{1, 1}, new int[]{2, 2}),
            List.of(new int[]{0, 2}, new int[]{1, 1}, new int[]{2, 0}),
            List.of(new int[]{0, 0}, new int[]{0, 1}, new int[]{0, 2}),
            List.of(new int[]{1, 0}, new int[]{1, 1}, new int[]{1, 2}),
            List.of(new int[]{2, 0}, new int[]{2, 1}, new int[]{2, 2}),
            List.of(new int[]{0, 0}, new int[]{1, 0}, new int[]{2, 0}),
            List.of(new int[]{0, 1}, new int[]{1, 1}, new int[]{2, 1}),
            List.of(new int[]{0, 2}, new int[]{1, 2}, new int[]{2, 2})
    );

    public String tictactoe(int[][] moves) {
        Deck deck = new Deck();

        for (int[] move : moves) {
            deck.move(move);
        }

        return deck.calc();
    }

    private static class Deck {

        private final String[][] deck = new String[3][3];
        private String next = "X";

        public void move(int[] move) {
            int x = move[0];
            int y = move[1];
            deck[x][y] = next;
            replaceNext();
        }

        private void replaceNext() {
            if (next.equals("X")) {
                next = "0";
            } else {
                next = "X";
            }
        }

        public String calc() {
            boolean isWinX = checkWinnerRows("X");
            if (isWinX) {
                return A;
            }

            boolean isWin0 = checkWinnerRows("0");
            if (isWin0) {
                return B;
            }

            boolean isDraft = checkDraw();
            if (isDraft) {
                return DRAW;
            } else {
                return PENDING;
            }
        }

        private boolean checkWinnerRows(String value) {
            for (List<int[]> winningRow : WINNING_ROWS) {
                boolean isWinner = checkOneRow(winningRow, value);
                if (isWinner) {
                    return true;
                }
            }
            return false;
        }

        private boolean checkOneRow(List<int[]> winningRow, String value) {
            for (int[] coordinates : winningRow) {
                if (value.equals(deck[coordinates[0]][coordinates[1]])) {
                    continue;
                } else {
                    return false;
                }
            }
            return true;
        }

        private boolean checkDraw() {
            for (String[] strings : deck) {
                for (String string : strings) {
                    if (string == null) {
                        return false;
                    }
                }
            }
            return true;
        }

    }

}