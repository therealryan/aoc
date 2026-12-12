package dev.flowty.aoc.y26;

import dev.flowty.aoc.Input;
import dev.flowty.aoc.util.Range;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

class Day11Test {

    private static String[] TEST_DATA = Input.linesOf(""
            + "acc = acc + 48 if acc < 460\n"
            + "acc = 1538 - acc\n"
            + "acc = 2109 - acc if acc > 1055\n"
            + "acc = acc + 513\n"
            + "acc = acc + -8 if acc > 1554\n"
            + "acc = 3937 - acc\n"
            + "acc = 4773 - acc if acc > 2385\n"
            + "acc = acc + 1 if acc > 2380\n"
            + "acc = 4765 - acc if acc < 2382\n"
            + "acc = acc + -1 if acc < 2384\n"
            + "acc = 4769 - acc if acc < 2385\n"
            + "acc = acc + -359");

    private static final String[] DATA = Input.linesFrom("y26", "input_11.txt");

    @Test
    void part1Test() {
        Assertions.assertEquals(3545, Day11.part1(TEST_DATA));
    }

    @Test
    void part1() {
        Assertions.assertEquals(14149136, Day11.part1(DATA));
    }

    @Test
    void add() {
        Set<Integer> values = IntStream.rangeClosed(-10, 10)
                .boxed()
                .collect(Collectors.toCollection(TreeSet::new));
        for (int value : values) {
            reverse(String.format("acc = acc + %s", value));
        }
    }

    @Test
    void sub() {
        Set<Integer> values = IntStream.rangeClosed(-10, 10)
                .boxed()
                .collect(Collectors.toCollection(TreeSet::new));
        for (int value : values) {
            reverse(String.format("acc = %s - acc", value));
        }
    }

    @Test
    void conditionalAdd() {
        Set<Integer> values = IntStream.rangeClosed(-10, 10)
                .boxed()
                .collect(Collectors.toCollection(TreeSet::new));
        Set<String> ops = Set.of("<", ">");
        for (int value : values) {
            for (int threshold : values) {
                for (String op : ops) {
                    reverse(String.format(
                            "acc = acc + %s if acc %s %s",
                            value, op, threshold));
                }
            }
        }
    }

    @Test
    void conditionalSub() {
        Set<Integer> values = IntStream.rangeClosed(-10, 10)
                .boxed()
                .collect(Collectors.toSet());
        Set<String> ops = Set.of("<", ">");
        for (int value : values) {
            for (int threshold : values) {
                for (String op : ops) {
                    reverse(String.format(
                            "acc = %s - acc if acc %s %s",
                            value, op, threshold));
                }
            }
        }
    }

    static void reverse(String instructions) {
        Day11.Program p = new Day11.Program(Input.linesOf(instructions));
        long target = 0L;
        Set<Long> brute = LongStream.rangeClosed(-100, 100)
                .filter(input -> target == p.forward(input))
                .boxed()
                .collect(Collectors.toCollection(TreeSet::new));

        Set<Long> actual = new TreeSet<>(p.backwards(target));
        Assertions.assertEquals(brute, actual, p.toString());

        Set<Long> ranged = p.backwards(new Range(target, target)).stream()
                .flatMap(r -> LongStream.rangeClosed(r.min(), r.max()).boxed())
                .collect(Collectors.toSet());

        Assertions.assertEquals(brute, ranged, p.toString());

        for (long l : actual) {
            Assertions.assertEquals(target, p.forward(l), p + "for " + l);
        }
    }

    @Test
    void range() {
        Range low = new Range(0, 10);
        Range high = new Range(10, 20);

        Assertions.assertEquals(
                List.of(new Range(0, 20)),
                Range.merge(low, high).toList());
    }

    @Test
    void part2Test() {
        Assertions.assertEquals(40, Day11.part2a(TEST_DATA));
        Assertions.assertEquals(40, Day11.part2b(TEST_DATA));
    }

    @Test
    void part2() {
        Assertions.assertEquals(128582293467940L, Day11.part2b(DATA));
    }
}
