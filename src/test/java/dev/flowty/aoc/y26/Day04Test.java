package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Day04Test {
    private static final String[] DATA = Input.linesFrom("y26", "input_04.txt");


    @Test
    void part1Test() {
        Assertions.assertEquals(3, Day04.part1(Input.linesOf("rgbrgbrgbr")));
        Assertions.assertEquals(2, Day04.part1(Input.linesOf("?rv")));
        Assertions.assertEquals(5, Day04.part1(Input.linesOf("o??v???y")));
        Assertions.assertEquals(4, Day04.part1(Input.linesOf("??bg?v??")));
        Assertions.assertEquals(1, Day04.part1(Input.linesOf("???")));
        Assertions.assertEquals(1, Day04.part1(Input.linesOf("??b?????")));
    }

    @Test
    void part1() {
        Assertions.assertEquals(8112, Day04.part1(DATA));
    }

    @Test
    void part2Test() {
        Assertions.assertEquals(16, Day04.part2(Input.linesOf(""
                + "rro??\n"
                + "?g\n"
                + "?g???\n"
                + "??r?????\n"
                + "??g?\n"
                + "??\n"
                + "yy?v?o\n"
                + "???v\n"
                + "b?g??\n"
                + "?y??v?or\n"
                + "????r?o\n"
                + "??\n"
                + "?????\n"
                + "?r??v?r")));
    }

    @Test
    void part2() {
        Assertions.assertEquals(1668, Day04.part2(DATA));
    }
}
