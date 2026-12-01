package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Day01Test {

    public static final String[] TEST_DATA = Input.linesOf(""
            + "57\n"
            + "57\n"
            + "55\n"
            + "57\n"
            + "76\n"
            + "78\n"
            + "57\n"
            + "45\n"
            + "43\n"
            + "78\n"
            + "43\n"
            + "76\n"
            + "43\n"
            + "78\n"
            + "57\n"
            + "45\n"
            + "57\n"
            + "76\n"
            + "43\n"
            + "43\n"
            + "76");

    private static final String[] DATA = Input.linesFrom("y26", "input_01.txt");

    @Test
    void part1Test() {
        Assertions.assertEquals(186276, Day01.part1(TEST_DATA));
    }

    @Test
    void part1() {
        Assertions.assertEquals(281965740, Day01.part1(DATA));
    }

    @Test
    void part2Test() {
        Assertions.assertEquals(193050, Day01.part2(TEST_DATA));
    }

    @Test
    void part2() {
        Assertions.assertEquals(143638748, Day01.part2(DATA));
    }
}
