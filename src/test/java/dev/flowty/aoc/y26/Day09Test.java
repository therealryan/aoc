package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Day09Test {

    private static final String[] TEST_DATA = Input.linesOf(""
            + "...#..\n"
            + "......\n"
            + "F...F.\n"
            + "L..7..\n"
            + "......\n"
            + "...#..");
    private static final String[] DATA = Input.linesFrom("y26", "input_09.txt");

    @Test
    void part1Test() {
        Assertions.assertEquals(290521, Day09.part1(Input.linesOf(""
                + "...#..\n"
                + "......\n"
                + "F...F.\n"
                + "L..7..\n"
                + "......\n"
                + "...#..")));
        Assertions.assertEquals(50104, Day09.part1(Input.linesOf(""
                + "F-7\n"
                + "|#|\n"
                + "L-J")));
        Assertions.assertEquals(1853455, Day09.part1(Input.linesOf(""
                + "F7F-.....7\n"
                + "|||F..|L..\n"
                + "..||FJL-..\n"
                + "...LJF-..J\n"
                + "L..7#L..-7\n"
                + "F..JF-.F7|\n"
                + "|F7#L..|||\n"
                + "|||F...JLJ\n"
                + "||||..---7\n"
                + "LJLJL----J")));
    }

    @Test
    void part1() {
        Assertions.assertEquals(8068587192L, Day09.part1(DATA));
    }

    @Disabled
    @Test
    void part2Test() {
        Assertions.assertEquals(662985, Day09.part2(Input.linesOf(""
                + "...#..\n"
                + "......\n"
                + "F...F.\n"
                + "L..7..\n"
                + "......\n"
                + "...#..")));
        Assertions.assertEquals(2663193, Day09.part2(Input.linesOf(""
                + "F7F-.....7\n"
                + "|||F..|L..\n"
                + "..||FJL-..\n"
                + "...LJF-..J\n"
                + "L..7#L..-7\n"
                + "F..JF-.F7|\n"
                + "|F7#L..|||\n"
                + "|||F...JLJ\n"
                + "||||..---7\n"
                + "LJLJL----J")));
    }
}
