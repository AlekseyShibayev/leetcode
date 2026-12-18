package io.github.alekseyshibayev.programmingskills.p13;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(delimiter = ';', value = {
            "5,2,C,D,+; 30",
            "5,-2,4,C,D,9,+,+; 27",
            "1,C; 0"
    })
    void testCalPoints(String inputStr, int expected) {
        String[] ops = inputStr.split(",");

        Assertions.assertThat(solution.calPoints(ops)).isEqualTo(expected);
    }

}