package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Day02Test {

    private static final String DATA = Input.linesFrom("y26", "input_02.txt")[0];

    @Test
    void part1Test() {
        Assertions.assertEquals(16, Day02.part1("obbvb"));
        Assertions.assertEquals(11, Day02.part1("roygbv"));
        Assertions.assertEquals(30, Day02.part1("vbgyor"));
        Assertions.assertEquals(35, Day02.part1("vvvvvv"));
    }

    @Test
    void part1() {
        Assertions.assertEquals(3883, Day02.part1(DATA));
    }

    @Test
    void part2Test() {
        Assertions.assertEquals(32, Day02.part2("rybryb"));
        Assertions.assertEquals(33, Day02.part2("vrvbvg"));
        Assertions.assertEquals(55, Day02.part2("groovyyoyo"));
        Assertions.assertEquals(103, Day02.part2("roygbvroygbvroygbv"));
    }

    @Test
    void part2() {
        Assertions.assertEquals(6367, Day02.part2(DATA));
    }
}
