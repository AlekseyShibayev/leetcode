package io.github.alekseyshibayev.programmingskills.p5;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;

class SolutionTest {

   Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(delimiter = ';', value = {
            "0,0,1; 1,0,0",
            "0,9,0; 9,0,0",
            "0; 0",
            "0,1,0,3,12; 1,3,12,0,0"
    })
    void testMoveZeroes(String inputStr, String expectedStr) {
        int[] input = Arrays.stream(inputStr.split(",")).mapToInt(Integer::parseInt).toArray();
        int[] expected = Arrays.stream(expectedStr.split(",")).mapToInt(Integer::parseInt).toArray();

        solution.moveZeroes(input);
        Assertions.assertThat(input).isEqualTo(expected);
    }

}