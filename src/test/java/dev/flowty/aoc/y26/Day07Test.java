package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import dev.flowty.aoc.y26.Day07.Locations;
import dev.flowty.aoc.y26.Day07.Midpoint;
import dev.flowty.aoc.y26.Day07.Translated;
import dev.flowty.aoc.y26.Day07.XY;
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

    @Test
    void translatedAnalytic() {
        test("A is at 0,0\n"
                        + "X is 4,6 from A",
                "4,6");
        test("A is at 0,0\n"
                        + "A is 4,6 from X",
                "-4,-6");

        test("A is at 0,0\n"
                        + "X is -4,-6 from A",
                "-4,-6");
        test("A is at 0,0\n"
                        + "A is -4,-6 from X",
                "4,6");
    }

    @Test
    void translatedSpringy() {
        Translated t = new Translated(
                "A",
                new XY(4, 6),
                "B");
        Locations loc = new Locations();
        loc.fluid("A", new XY(0, 0));
        loc.fluid("B", new XY(0, 0));

        t.relax(loc);
        loc.applyAdjustments();

        Assertions.assertEquals("2,3", loc.get("A").rounded());
        Assertions.assertEquals("-2,-3", loc.get("B").rounded());
    }

    @Test
    void midpointAnalytic() {
        test("A is at 0,0\n"
                        + "B is at 4,6\n"
                        + "B is between A and X",
                "8,12");
        test("A is at 0,0\n"
                        + "B is at 4,6\n"
                        + "B is between X and A",
                "8,12");
        test("A is at 0,0\n"
                        + "B is at 4,6\n"
                        + "X is between A and B",
                "2,3");

        test("A is at 0,0\n"
                        + "B is at -4,-6\n"
                        + "B is between A and X",
                "-8,-12");
        test("A is at 0,0\n"
                        + "B is at -4,-6\n"
                        + "B is between X and A",
                "-8,-12");
        test("A is at 0,0\n"
                        + "B is at -4,-6\n"
                        + "X is between A and B",
                "-2,-3");
    }

    @Test
    void midpointSpringyA() {
        Midpoint mid = new Midpoint("M", "A", "B");
        Locations loc = new Locations();
        loc.fixed("A", new XY(0, 0));
        loc.fluid("M", new XY(1, 1));
        loc.fluid("B", new XY(2, -2));

        mid.relax(loc);
        loc.applyAdjustments();

        Assertions.assertEquals("0,0", loc.get("A").rounded());
        Assertions.assertEquals("1,0", loc.get("M").rounded());
        Assertions.assertEquals("2,0", loc.get("B").rounded());
    }

    @Test
    void midpointSpringyM() {
        Midpoint mid = new Midpoint("M", "A", "B");
        Locations loc = new Locations();
        loc.fluid("A", new XY(0, 0));
        loc.fixed("M", new XY(0, 0));
        loc.fluid("B", new XY(4, 6));

        mid.relax(loc);
        loc.applyAdjustments();

        Assertions.assertEquals("-2,-3", loc.get("A").rounded());
        Assertions.assertEquals("0,0", loc.get("M").rounded());
        Assertions.assertEquals("2,3", loc.get("B").rounded());
    }

    @Test
    void midpointSpringyB() {
        Midpoint mid = new Midpoint("M", "A", "B");
        Locations loc = new Locations();
        loc.fluid("A", new XY(2, -2));
        loc.fluid("M", new XY(1, 1));
        loc.fixed("B", new XY(0, 0));

        mid.relax(loc);
        loc.applyAdjustments();

        Assertions.assertEquals("2,0", loc.get("A").rounded());
        Assertions.assertEquals("1,0", loc.get("M").rounded());
        Assertions.assertEquals("0,0", loc.get("B").rounded());
    }

    @Test
    void midpointWobbly() {
        Midpoint mid = new Midpoint("M", "A", "B");
        Locations loc = new Locations();
        loc.fluid("A", new XY(0, 0));
        loc.fluid("M", new XY(0, 0));
        loc.fluid("B", new XY(6, 12));

        mid.relax(loc);
        loc.applyAdjustments();

        Assertions.assertEquals("-1,-2", loc.get("A").rounded());
        Assertions.assertEquals("2,4", loc.get("M").rounded());
        Assertions.assertEquals("5,10", loc.get("B").rounded());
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
