package io.github.alekseyshibayev.programmingskills.p4;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(value = {
            "aa, true",
            "abab, true",
            "aba, false",
            "abcabcabcabc, true"
    })
    void test(String s, boolean result) {
        Assertions.assertThat(solution.repeatedSubstringPattern(s)).isEqualTo(result);
    }

}