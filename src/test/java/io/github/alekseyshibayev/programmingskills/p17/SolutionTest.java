package io.github.alekseyshibayev.programmingskills.p17;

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
                    "1,2,3; 3,2,1 | 6",
                    "1,5; 7,3; 3,5 | 10",
                    "2,8,7; 7,1,3; 1,9,5 | 17"
            }
    )
    void testMaximumWealth(String rawAccounts, int expected) {
        int[][] accounts = Arrays.stream(rawAccounts.split(";"))
                .map(row -> Arrays.stream(row.trim().split(","))
                        .mapToInt(s -> Integer.parseInt(s.trim()))
                        .toArray())
                .toArray(int[][]::new);

        Assertions.assertThat(solution.maximumWealth(accounts)).isEqualTo(expected);
    }

}