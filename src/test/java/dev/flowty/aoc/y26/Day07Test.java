package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Day07Test {

    public static final String[] TEST_DATA = Input.linesOf("A is at 10606,13707\n"
            + "B is +17,-161 from A\n"
            + "C is -91,+60 from D\n"
            + "E is at 10379,13888\n"
            + "G is +0,-0 from H\n"
            + "SHOVEL is between F and C\n"
            + "F is at 9960,13817\n"
            + "D is between E and B");
    private static final String[] DATA = Input.linesFrom("y26", "input_07.txt");

    @Test
    void part1Test() {
        Assertions.assertEquals("10185,13797", Day07.part1(TEST_DATA));
    }

    @Test
    void part1() {
        Assertions.assertEquals("17147,16737", Day07.part1(DATA));
    }

    @Test
    void part2() {
        // this ain't happening - apparently requires gaussian elimination
    }
}
