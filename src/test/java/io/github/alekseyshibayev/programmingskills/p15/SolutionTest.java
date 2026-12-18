package io.github.alekseyshibayev.programmingskills.p15;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(
            delimiter = ';',
            value = {
                    "0,0|2,0|1,1|2,1|2,2; A",
                    "0,0|1,1|0,1|0,2|1,0|2,0; B",
                    "0,0|1,1|2,0|1,0|1,2|2,1|0,1|0,2|2,2; Draw",
                    "0,0|1,1; Pending"
            }
    )
    void testTictactoe(String movesStr, String expected) {
        int[][] moves = Arrays.stream(movesStr.split("\\|"))
                .map(pair -> Arrays.stream(pair.split(","))
                        .map(String::trim)
                        .mapToInt(Integer::parseInt)
                        .toArray())
                .toArray(int[][]::new);

        Assertions.assertThat(solution.tictactoe(moves)).isEqualTo(expected);
    }

}