package dev.flowty.aoc.util;

import dev.flowty.aoc.util.Range.RangeSet;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toCollection;

class RangeTest {

    @Test
    void construction() {
        Assertions.assertEquals(new Range(2, 8), new Range(8, 2));
    }

    @Test
    void span() {
        Assertions.assertEquals(1, new Range(2, 2).span());
        Assertions.assertEquals(2, new Range(2, 3).span());
        Assertions.assertEquals(4, new Range(2, 5).span());
        Assertions.assertEquals(8, new Range(2, 9).span());
    }

    @Test
    void values() {
        Assertions.assertArrayEquals(new long[]{2}, new Range(2, 2).values().toArray());
        Assertions.assertArrayEquals(new long[]{2, 3}, new Range(2, 3).values().toArray());
        Assertions.assertArrayEquals(new long[]{2, 3, 4, 5}, new Range(2, 5).values().toArray());
    }

    @Test
    void intersecting() {
        reflective(Range::intersecting,
                new Range(2, 4), new Range(6, 8),
                false);
        reflective(Range::intersecting,
                new Range(2, 5), new Range(6, 8),
                false);
        reflective(Range::intersecting,
                new Range(2, 5), new Range(5, 8),
                true);
        reflective(Range::intersecting,
                new Range(2, 6), new Range(5, 8),
                true);
        reflective(Range::intersecting,
                new Range(2, 5), new Range(4, 8),
                true);
    }

    @Test
    void contiguous() {
        reflective(Range::contiguous,
                new Range(2, 4), new Range(6, 8),
                false);
        reflective(Range::contiguous,
                new Range(2, 5), new Range(6, 8),
                true);
        reflective(Range::contiguous,
                new Range(2, 5), new Range(5, 8),
                false);
        reflective(Range::contiguous,
                new Range(2, 6), new Range(5, 8),
                false);
        reflective(Range::contiguous,
                new Range(2, 5), new Range(4, 8),
                false);
    }

    @Test
    void continuous() {
        reflective(Range::continuous,
                new Range(2, 4), new Range(6, 8),
                false);
        reflective(Range::continuous,
                new Range(2, 5), new Range(6, 8),
                true);
        reflective(Range::continuous,
                new Range(2, 5), new Range(5, 8),
                true);
        reflective(Range::continuous,
                new Range(2, 6), new Range(5, 8),
                true);
        reflective(Range::continuous,
                new Range(2, 5), new Range(4, 8),
                true);
    }

    @Test
    void intersection() {
        reflective(Range::intersection,
                new Range(2, 4), new Range(6, 8),
                Optional.empty());
        reflective(Range::intersection,
                new Range(2, 5), new Range(6, 8),
                Optional.empty());
        reflective(Range::intersection,
                new Range(2, 5), new Range(5, 8),
                Optional.of(new Range(5, 5)));
        reflective(Range::intersection,
                new Range(2, 6), new Range(5, 8),
                Optional.of(new Range(5, 6)));
        reflective(Range::intersection,
                new Range(2, 5), new Range(4, 8),
                Optional.of(new Range(4, 5)));
    }

    @Test
    void merge() {
        BiFunction<Range, Range, String> intersection = (a, b) ->
                Range.merge(a, b)
                        .collect(toCollection(RangeSet::new))
                        .toString();
        reflective(intersection,
                new Range(2, 4), new Range(6, 8),
                "[[2<->4], [6<->8]]");
        reflective(intersection,
                new Range(2, 5), new Range(6, 8),
                "[[2<->8]]");
        reflective(intersection,
                new Range(2, 5), new Range(5, 8),
                "[[2<->8]]");
        reflective(intersection,
                new Range(2, 6), new Range(5, 8),
                "[[2<->8]]");
        reflective(intersection,
                new Range(2, 5), new Range(4, 8),
                "[[2<->8]]");
    }

    @Test
    void setMerge() {
        RangeSet rs = new RangeSet();
        // distinct
        rs.add(new Range(1, 1));

        // contiguous
        rs.add(new Range(3, 4));
        rs.add(new Range(5, 6));

        // intersecting
        rs.add(new Range(7, 8));
        rs.add(new Range(8, 9));

        // overlapping
        rs.add(new Range(12, 13));
        rs.add(new Range(11, 14));

        Assertions.assertEquals(""
                + "[1<->1]\n"
                + "[3<->4]\n"
                + "[5<->6]\n"
                + "[7<->8]\n"
                + "[8<->9]\n"
                + "[11<->14]\n"
                + "[12<->13]", rs
                .stream()
                .map(String::valueOf)
                .collect(Collectors.joining("\n")));
        Assertions.assertEquals(""
                + "[1<->1]\n"
                + "[3<->9]\n"
                + "[11<->14]", rs.merge()
                .stream()
                .map(String::valueOf)
                .collect(Collectors.joining("\n")));
    }

    private static <T> void reflective(BiFunction<Range, Range, T> op, Range a, Range b, T expected) {
        Assertions.assertEquals(expected, op.apply(a, b), a + ", " + b);
        Assertions.assertEquals(expected, op.apply(b, a), b + ", " + a);
    }
}
