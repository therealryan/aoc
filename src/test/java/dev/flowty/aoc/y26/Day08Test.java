package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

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

    @Test
    void part2() {
        Assertions.assertEquals("hbcqvrhdnhbnvrhb", Day08.part2(DATA));
    }
}
