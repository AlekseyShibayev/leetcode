package io.github.alekseyshibayev.programmingskills.p8;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(delimiter = ';', value = {
            "3,5,1; true",
            "1,2,4; false"
    })
    void testMoveZeroes(String inputStr, boolean expected) {
        int[] input = Arrays.stream(inputStr.split(",")).mapToInt(Integer::parseInt).toArray();

        Assertions.assertThat(solution.canMakeArithmeticProgression(input)).isEqualTo(expected);
    }

}