package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Day03Test {

    private static final String[] DATA = Input.linesFrom("y26", "input_03.txt");

    @Test
    void part1Test() {
        Assertions.assertEquals(1, Day03.part1(Input.linesOf(""
                + "#...#\n"
                + ".....\n"
                + ".....\n"
                + ".....\n"
                + "#...#")));
        Assertions.assertEquals(1, Day03.part1(Input.linesOf(""
                + ".#..#\n"
                + ".....\n"
                + ".....\n"
                + ".#..#\n"
                + ".....")));
        Assertions.assertEquals(1, Day03.part1(Input.linesOf(""
                + ".....\n"
                + ".....\n"
                + ".##..\n"
                + ".##..\n"
                + ".....")));
        Assertions.assertEquals(1, Day03.part1(Input.linesOf(""
                + "#.###\n"
                + ".##.#\n"
                + "##.##\n"
                + ".#.#.\n"
                + ".##.#")));

        Assertions.assertEquals(2, Day03.part1(Input.linesOf(""
                + "#..#\n"
                + ".##.\n"
                + ".##.\n"
                + "#..#")));
        Assertions.assertEquals(2, Day03.part1(Input.linesOf(""
                + "#...#\n"
                + ".....\n"
                + "..#.#\n"
                + ".....\n"
                + "#.#.#")));
        Assertions.assertEquals(2, Day03.part1(Input.linesOf(""
                + "#...#..\n"
                + ".......\n"
                + "..#...#\n"
                + ".......\n"
                + "#...#..\n"
                + ".......\n"
                + "..#...#")));
        Assertions.assertEquals(2, Day03.part1(Input.linesOf(""
                + ".##..\n"
                + ".##.#\n"
                + ".....\n"
                + "#.##.\n"
                + "..##.")));

        Assertions.assertEquals(5, Day03.part1(Input.linesOf(""
                + "#.#.#\n"
                + ".....\n"
                + "#.#.#\n"
                + ".....\n"
                + "#.#.#")));

        Assertions.assertEquals(30, Day03.part1(Input.linesOf(""
                + "#####\n"
                + "#####\n"
                + "#####\n"
                + "#####\n"
                + "#####")));
    }

    @Test
    void part1() {
        Assertions.assertEquals(288, Day03.part1(DATA));
    }

    @Test
    void part2Test() {
        Assertions.assertEquals(1, Day03.part2(Input.linesOf(""
                + "#...#\n"
                + ".....\n"
                + ".....\n"
                + ".....\n"
                + "#...#")));
        Assertions.assertEquals(1, Day03.part2(Input.linesOf(""
                + ".#...\n"
                + "....#\n"
                + ".....\n"
                + "#....\n"
                + "...#.")));
        Assertions.assertEquals(1, Day03.part2(Input.linesOf(""
                + "..#..\n"
                + ".....\n"
                + "#...#\n"
                + ".....\n"
                + "..#..")));
        Assertions.assertEquals(1, Day03.part2(Input.linesOf(""
                + "....#..\n"
                + ".......\n"
                + "#......\n"
                + ".......\n"
                + "......#\n"
                + ".......\n"
                + "..#....")));

        Assertions.assertEquals(6, Day03.part2(Input.linesOf(""
                + "#..#..#\n"
                + ".......\n"
                + ".......\n"
                + "#..#..#\n"
                + ".......\n"
                + ".......\n"
                + "#..#..#")));
        Assertions.assertEquals(6, Day03.part2(Input.linesOf(""
                + "..#....\n"
                + "....#..\n"
                + ".#....#\n"
                + "...#...\n"
                + "#....#.\n"
                + "..#....\n"
                + "....#..")));

        Assertions.assertEquals(5, Day03.part2(Input.linesOf(""
                + "#.###\n"
                + ".##.#\n"
                + "##.##\n"
                + ".#.#.\n"
                + ".##.#")));

        Assertions.assertEquals(196, Day03.part2(Input.linesOf(""
                + "#######\n"
                + "#######\n"
                + "#######\n"
                + "#######\n"
                + "#######\n"
                + "#######\n"
                + "#######")));
    }

    @Test
    void part2() {
        Assertions.assertEquals(1164, Day03.part2(DATA));
    }
}
