package dev.flowty.aoc.y26.d07;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class MidpointTest {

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

    static void test(String input, String expected) {
        Assertions.assertEquals(expected, Day07.part2(Input.linesOf(input)));
    }
}
