package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

@Disabled("WIP")
class Day08Test {

    private static final String[] TEST_DATA = Input.linesOf(""
            + "Seed: abcde\n"
            + "Password start: 60\n"
            + "Password length: 8");
    private static final String[] DATA = Input.linesFrom("y26", "input_08.txt");

    @Test
    void part1Test() {
        Assertions.assertEquals("dceacbed", Day08.part1(TEST_DATA));
    }

    @Test
    void part1() {
        Assertions.assertEquals("hbcqvrhdnhbnvrhb", Day08.part1(DATA));
    }

    @Disabled
    @Test
    void part2() {
        Assertions.assertEquals("cqvvnbhdncqhrvnb", Day08.part2(DATA));
    }

    @Test
    void cases() {
        test(""
                + "Seed: 12345\n"
                + "Password start: 5\n"
                + "Password length: 8");
    }

    @Test
    void brute() {
        Assertions.assertEquals(
                "12345"
                        + "1"
                        + "32"
                        + "543"
                        + "3154"
                        + "52315",
                Day08.brute(Input.linesOf(""
                        + "Seed: 12345\n"
                        + "Password start: 1\n"
                        + "Password length: 20")));
    }

    @Test
    void step() {
        StringBuilder step = new StringBuilder();
        StringBuilder sum = new StringBuilder();
        for (int i = 1; i < 30; i++) {
            step.append(Day08.step(i));
            sum.append(Day08.stepSize(Day08.step(i)));
        }

        Assertions.assertEquals("12233344445555566666677777778", step.toString());
        Assertions.assertEquals("011333666610101010101515151515152121212121212128", sum.toString());
    }

    private static void test(String data) {
        String[] lines = Input.linesOf(data);
        Assertions.assertEquals(
                Day08.brute(lines),
                Day08.part1(lines));
    }
}
