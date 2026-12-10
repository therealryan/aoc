package dev.flowty.aoc.y26.d07;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TranslatedTest {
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

    static void test(String input, String expected) {
        Assertions.assertEquals(expected, Day07.part2(Input.linesOf(input)));
    }
}
