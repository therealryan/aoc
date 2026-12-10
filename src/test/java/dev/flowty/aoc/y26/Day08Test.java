package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

@Disabled("WIP")
class Day08Test {

    private static final String[] TEST_DATA = Input.linesOf(""
            + "Seed: abcde\n"
            + "Password start: 60\n"
            + "Password length: 8");
    private static final String[] DATA = Input.linesFrom("y26", "input_08.txt");

    @Test
    void part1Test() {
        Assertions.assertEquals("dceacbed", Day08.part1(TEST_DATA));
    }

    @Test
    void part1() {
        Assertions.assertEquals("hbcqvrhdnhbnvrhb", Day08.part1(DATA));
    }

    @Disabled
    @Test
    void part2() {
        Assertions.assertEquals("hbcqvrhdnhbnvrhb", Day08.part2(DATA));
    }

    @Test
    void cases() {
        test(""
                + "Seed: 12345\n"
                + "Password start: 4\n"
                + "Password length: 4");
    }

    @Test
    void brute() {
        Assertions.assertEquals(
                "12345" + "1" + "32" + "543" + "3154" + "52315",
                Day08.brute(Input.linesOf(""
                        + "Seed: 12345\n"
                        + "Password start: 1\n"
                        + "Password length: 20")));
    }

    private static void test(String data) {
        String[] lines = Input.linesOf(data);
        Assertions.assertEquals(
                Day08.brute(lines),
                Day08.part1(lines));
    }
}
