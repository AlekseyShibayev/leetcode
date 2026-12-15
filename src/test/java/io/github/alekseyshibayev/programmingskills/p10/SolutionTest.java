package io.github.alekseyshibayev.programmingskills.p10;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(value = {
            "III, 3",
            "LVIII, 58",
            "MCMXCIV, 1994"
    })
    void test(String s, int result) {
        Assertions.assertThat(solution.romanToInt(s)).isEqualTo(result);
    }

}