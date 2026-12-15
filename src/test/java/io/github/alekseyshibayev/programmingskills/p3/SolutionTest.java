package io.github.alekseyshibayev.programmingskills.p3;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SolutionTest {

   Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(value = {
            "abc, cb, false",
            "anagram, nagaram, true",
            "rat, car, false"
    })
    void test(String s, String t, boolean result) {
        Assertions.assertThat(solution.isAnagram(s, t)).isEqualTo(result);
    }

}