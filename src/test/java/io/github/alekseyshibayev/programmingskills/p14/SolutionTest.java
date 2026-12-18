package io.github.alekseyshibayev.programmingskills.p14;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(
            delimiter = ';',
            value = {
                    "UD; true",
                    "LL; false",
                    "RRDD; false",
                    "LDRRLRUULR; false",
                    "UDLR; true"
            }
    )
    void testJudgeCircle(String moves, boolean expected) {
        Assertions.assertThat(solution.judgeCircle(moves)).isEqualTo(expected);
    }

}