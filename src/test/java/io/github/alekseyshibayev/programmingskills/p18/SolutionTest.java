package io.github.alekseyshibayev.programmingskills.p18;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(
            delimiter = '|',
            value = {
                    "1,2,3; 4,5,6; 7,8,9 | 25",
                    "1,1,1,1; 1,1,1,1; 1,1,1,1; 1,1,1,1 | 8",
                    "5 | 5"
            }
    )
    void testDiagonalSum(String rawMat, int expected) {
        int[][] mat = Arrays.stream(rawMat.split(";"))
                .map(row -> Arrays.stream(row.trim().split(","))
                        .mapToInt(s -> Integer.parseInt(s.trim()))
                        .toArray())
                .toArray(int[][]::new);

        Assertions.assertThat(solution.diagonalSum(mat)).isEqualTo(expected);
    }

}