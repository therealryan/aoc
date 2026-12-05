package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Day05Test {

    public static final String TEST_DATA = "[9] [*9] [/2] [1->9] [oct] [bksp]";
    private static final String DATA = Input.linesFrom("y26", "input_05.txt")[0];

    @Test
    void operations() {
        Assertions.assertEquals(5, Day05.OpPattern.parse("[5]").apply(0));
        Assertions.assertEquals(53, Day05.OpPattern.parse("[3]").apply(5));

        Assertions.assertEquals(0, Day05.OpPattern.parse("[*3]").apply(0));
        Assertions.assertEquals(1353, Day05.OpPattern.parse("[*11]").apply(123));

        Assertions.assertEquals(16, Day05.OpPattern.parse("[/7]").apply(118));
        Assertions.assertEquals(2, Day05.OpPattern.parse("[/7]").apply(16));

        Assertions.assertEquals(808, Day05.OpPattern.parse("[1->8]").apply(101));
        Assertions.assertEquals(8, Day05.OpPattern.parse("[0->8]").apply(0));

        Assertions.assertEquals(173, Day05.OpPattern.parse("[oct]").apply(123));
        Assertions.assertEquals(255, Day05.OpPattern.parse("[oct]").apply(173));

        Assertions.assertEquals(2, Day05.OpPattern.parse("[bksp]").apply(26));
        Assertions.assertEquals(0, Day05.OpPattern.parse("[bksp]").apply(2));
    }

    @Test
    void part1Test() {
        Assertions.assertEquals(4268, Day05.part1(TEST_DATA));
    }

    @Test
    void part1() {
        Assertions.assertEquals(19872, Day05.part1(DATA));
    }

    @Test
    void part2Test() {
        Assertions.assertEquals(35332647, Day05.part2(TEST_DATA));
    }

    @Test
    void part2() {
        Assertions.assertEquals(38115539, Day05.part2(DATA));
    }

}
