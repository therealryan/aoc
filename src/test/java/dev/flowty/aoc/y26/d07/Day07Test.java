package dev.flowty.aoc.y26.d07;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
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

    @Disabled
    @Test
    void part2() {
        Assertions.assertEquals("?,?", Day07.part2(DATA));
    }

    @Disabled
    @Test
    void cases() {

        test("A is at 0,0\n"
                        + "D is at 2,0\n"
                        + "A is between X and C\n"
                        + "D is between X and E\n"
                        + "C is between D and E",
                "-6,0");

//        test("A is at 0,0\n"
//                        + "D is at 2,0\n"
//                        + "A is between B and C\n"
//                        + "D is between B and X\n"
//                        + "C is between D and X",
//                "10,0");
//
//        test("A is at 0,0\n"
//                        + "D is at 2,0\n"
//                        + "A is between B and X\n"
//                        + "D is between B and E\n"
//                        + "X is between D and E",
//                "6,0");
    }

    @Test
    void simpler() {
        test("A is at 0,0\n"
                        + "A is between X and B\n"
                        + "X is 10,10 from B",
                "5,5");
    }

    static void test(String input, String expected) {
        Assertions.assertEquals(expected, Day07.part2(Input.linesOf(input)));
    }

}
