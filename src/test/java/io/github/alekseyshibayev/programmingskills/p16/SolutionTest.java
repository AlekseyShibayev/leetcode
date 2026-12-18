package io.github.alekseyshibayev.programmingskills.p16;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(
            delimiter = ';',
            value = {
                    "RLLGGLRGLGLLLGRLRLRLRRRRLRLGRLLLGGL; true",
                    "LRRRRLLLRL; true",
                    "GLGLGGLGL; false",
                    "GGLLGG; true",
                    "GG; false",
                    "GL; true"
            }
    )
    void testIsRobotBounded(String instructions, boolean expected) {
        Assertions.assertThat(solution.isRobotBounded(instructions)).isEqualTo(expected);
    }

}