package io.github.alekseyshibayev.programmingskills.p9;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(delimiter = ';', value = {
            "-2,-2,-2,-1,1,2,1; false",
            "-2,-2,-2,-1,1,2; true",
            "1,3,2; false",
            "1,2,2,3; true",
            "6,5,4,4; true"
    })
    void testMoveZeroes(String inputStr, boolean expected) {
        int[] input = Arrays.stream(inputStr.split(",")).mapToInt(Integer::parseInt).toArray();

        Assertions.assertThat(solution.isMonotonic(input)).isEqualTo(expected);
    }

}