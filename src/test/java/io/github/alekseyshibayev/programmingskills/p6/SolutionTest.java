package io.github.alekseyshibayev.programmingskills.p6;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(delimiter = ';', value = {
            "1,2,3; 1,2,4",
            "4,3,2,1; 4,3,2,2",
            "8,8,8,9; 8,8,9,0",
            "9,9,9,9; 1,0,0,0,0",
            "9; 1,0"
    })
    void testMoveZeroes(String inputStr, String expectedStr) {
        int[] input = Arrays.stream(inputStr.split(",")).mapToInt(Integer::parseInt).toArray();
        int[] expected = Arrays.stream(expectedStr.split(",")).mapToInt(Integer::parseInt).toArray();

        Assertions.assertThat(solution.plusOne(input)).isEqualTo(expected);
    }

}