package io.github.alekseyshibayev.programmingskills.p11;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(value = {
            "Hello World, 5",
            "   fly me   to   the moon  , 4",
            "luffy is still joyboy, 6"
    })
    void test(String s, int result) {
        Assertions.assertThat(solution.lengthOfLastWord(s)).isEqualTo(result);
    }

}