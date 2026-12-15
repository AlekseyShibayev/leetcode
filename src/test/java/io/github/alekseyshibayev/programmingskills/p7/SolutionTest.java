package io.github.alekseyshibayev.programmingskills.p7;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(delimiter = ';', value = {
            "9,72,34,29,-49,-22,-77,-17,-66,-75,-44,-30,-24; -1",
            "41,65,14,80,20,10,55,58,24,56,28,86,96,10,3,84,4,41,13,32,42,43,83,78,82,70,15,-41; -1",
            "-1,-2,-3,-4,3,2,1; 1",
            "1,5,0,2,-3; 0",
            "-1,1,-1,1,-1; -1"
    })
    void testMoveZeroes(String inputStr, int expected) {
        int[] input = Arrays.stream(inputStr.split(",")).mapToInt(Integer::parseInt).toArray();

        Assertions.assertThat(solution.arraySign(input)).isEqualTo(expected);
    }

}