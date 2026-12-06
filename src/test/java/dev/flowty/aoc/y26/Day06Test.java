package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import dev.flowty.aoc.y26.Day06.XY;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Day06Test {
    public static final String[] TEST_DATA = Input.linesOf("7-8\n"
            + "6-9,8\n"
            + "1-4,6\n"
            + "5-7,6,2\n"
            + "9-2,4\n"
            + "3-1\n"
            + "8-3");
    private static final String[] DATA = Input.linesFrom("y26", "input_06.txt");

    @Test
    void part1Test() {
        Assertions.assertEquals(6, Day06.part1(TEST_DATA));
    }

    @Test
    void part1() {
        Assertions.assertEquals(1313, Day06.part1(DATA));
    }

    @Test
    void part2Test() {
        Assertions.assertEquals("12,22", Day06.part2(TEST_DATA,
                7,
                new XY(11, 20),
                new XY(10, 22),
                new XY(12, 20)));
    }

    @Test
    void part2() {
        Assertions.assertEquals("46,56", Day06.part2(DATA,
                2026,
                new XY(47, 30),
                new XY(29, 59),
                new XY(56, 35)));
    }
}
