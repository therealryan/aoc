package dev.flowty.aoc.util;

import java.util.Optional;
import java.util.TreeSet;
import java.util.stream.LongStream;
import java.util.stream.Stream;

import static java.util.Comparator.comparing;

public record Range(long min, long max) {

    /**
     * A collection of {@link Range} instances
     */
    public static class RangeSet extends TreeSet<Range> {
        public RangeSet() {
            super(comparing(Range::min));
        }

        /**
         * @return a (possibly smaller) set with equivalent value coverage
         */
        public RangeSet merge() {
            RangeSet merged = new RangeSet();
            if (!isEmpty()) {
                merged.add(removeFirst());
                for (Range n : this) {
                    Range.merge(merged.removeLast(), n)
                            .forEach(merged::add);
                }
            }
            return merged;
        }
    }

    /**
     * @param min the smallest value in the span
     * @param max the largest value in the span
     */
    public Range(long min, long max) {
        this.min = Math.min(min, max);
        this.max = Math.max(min, max);
    }

    /**
     * @return the number of values in the span
     */
    public long span() {
        return max() - min() + 1;
    }

    /**
     * @return the values in the span
     */
    public LongStream values() {
        return LongStream.rangeClosed(min(), max());
    }

    @Override
    public String toString() {
        return "[" + min() + "<->" + max() + "]";
    }

    /**
     * @return {@code true} if the two spans share values
     */
    public static boolean intersecting(Range a, Range b) {
        return !(a.max() < b.min() || a.min() > b.max());
    }

    /**
     * @return {@code true} if the two spans perfectly butt together with no overlap
     */
    public static boolean contiguous(Range a, Range b) {
        return a.max() + 1 == b.min() || a.min() == b.max() + 1;
    }

    /**
     * @return {@code true} if there is no gap between the two spans
     */
    public static boolean continuous(Range a, Range b) {
        return !(a.max() + 1 < b.min() || a.min() > b.max() + 1);
    }

    /**
     * @return The values (if any exist) that exist in both spans
     */
    public static Optional<Range> intersection(Range a, Range b) {
        if (intersecting(a, b)) {
            return Optional.of(new Range(Math.max(a.min(), b.min()), Math.min(a.max(), b.max())));
        }
        return Optional.empty();
    }

    /**
     * @return an equivalent value set, possible expressed in fewer {@link Range} instances
     */
    public static Stream<Range> merge(Range a, Range b) {
        if (continuous(a, b)) {
            return Stream.of(new Range(Math.min(a.min(), b.min()), Math.max(a.max(), b.max())));
        }
        return Stream.of(a, b);
    }
}
