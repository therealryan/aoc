package dev.flowty.aoc.y26;

import dev.flowty.aoc.util.Range;
import dev.flowty.aoc.util.Range.RangeSet;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day11 {
    private static final Set<Function<String, Optional<Instruction>>> PARSERS = Set.of(
            Add::offer, Sub::offer, Conditional::offer);

    static long part1(String[] data) {
        return new Program(data)
                .forward(2026);
    }

    static long part2a(String[] data) {
        return new Program(data)
                .backwards(2026)
                .size();
    }

    static long part2b(String[] data) {
        return new Program(data)
                .backwards(new Range(2026, 2026))
                .stream()
                .mapToLong(Range::span)
                .sum();
    }

    private interface Instruction {
        long forward(long before);

        Set<Long> backwards(long after);

        Set<Range> backwards(Range after);
    }

    record Program(List<Instruction> instructions) implements Instruction {
        Program(String... lines) {
            this(Stream.of(lines)
                    .map(line -> PARSERS.stream()
                            .map(p -> p.apply(line))
                            .filter(Optional::isPresent)
                            .map(Optional::get)
                            .findFirst()
                            .orElseThrow(() -> new IllegalArgumentException("Failed to grok '" + line + "'")))
                    .toList());
        }

        Instruction compile() {
            // performance tweak to avoid singleton-list iteration
            if (instructions().size() == 1) {
                return instructions().getFirst();
            }
            return this;
        }


        @Override
        public long forward(long before) {
            long value = before;
            for (Instruction op : instructions()) {
                value = op.forward(value);
            }
            return value;
        }

        @Override
        public Set<Long> backwards(long after) {
            SortedSet<Long> values = new TreeSet<>();
            values.add(after);
            List<Instruction> reversed = new ArrayList<>(instructions()).reversed();
            for (Instruction op : reversed) {
                values = values.stream()
                        .map(op::backwards)
                        .flatMap(Set::stream)
                        .collect(Collectors.toCollection(TreeSet::new));
            }
            return values;
        }

        @Override
        public Set<Range> backwards(Range after) {
            RangeSet values = new RangeSet();
            values.add(after);
            List<Instruction> reversed = new ArrayList<>(instructions()).reversed();
            for (Instruction op : reversed) {
                values = values.stream()
                        .map(op::backwards)
                        .flatMap(Set::stream)
                        .collect(Collectors.toCollection(RangeSet::new));
                values = values.merge();
            }
            return values;
        }

        @Override
        public String toString() {
            return instructions.stream().map(String::valueOf).collect(Collectors.joining("\n"));
        }
    }

    private record Add(long value) implements Instruction {
        private static final Pattern PATTERN = Pattern.compile("acc = acc \\+ (-?\\d+)");

        static Optional<Instruction> offer(String line) {
            return Optional.ofNullable(line)
                    .map(PATTERN::matcher)
                    .filter(Matcher::matches)
                    .map(m -> new Add(Long.parseLong(m.group(1))));
        }

        @Override
        public long forward(long before) {
            return before + value;
        }

        @Override
        public Set<Long> backwards(long after) {
            return Set.of(after - value);
        }

        @Override
        public Set<Range> backwards(Range after) {
            return Set.of(new Range(
                    after.min() - value,
                    after.max() - value));
        }

        @Override
        public String toString() {
            return "acc = acc + " + value();
        }
    }


    private record Sub(long value) implements Instruction {
        private static final Pattern PATTERN = Pattern.compile("acc = (-?\\d+) - acc");

        static Optional<Instruction> offer(String line) {
            return Optional.ofNullable(line)
                    .map(PATTERN::matcher)
                    .filter(Matcher::matches)
                    .map(m -> new Sub(Long.parseLong(m.group(1))));
        }

        @Override
        public long forward(long before) {
            return value - before;
        }

        @Override
        public Set<Long> backwards(long after) {
            return Set.of(value - after);
        }

        @Override
        public Set<Range> backwards(Range after) {
            return Set.of(new Range(
                    backwards(after.min()).iterator().next(),
                    backwards(after.max()).iterator().next()));
        }

        @Override
        public String toString() {
            return "acc = " + value() + " - acc";
        }
    }

    private record Conditional(Instruction operation, String condition, long threshold) implements Instruction {
        private static final Pattern PATTERN = Pattern.compile("(.*) if acc ([<>]) (-?\\d+)");

        static Optional<Instruction> offer(String line) {
            return Optional.ofNullable(line)
                    .map(PATTERN::matcher)
                    .filter(Matcher::matches)
                    .map(m -> new Conditional(
                            new Program(m.group(1)).compile(),
                            m.group(2),
                            Long.parseLong(m.group(3))));
        }

        @Override
        public long forward(long before) {
            boolean apply;
            if (condition().equals("<")) {
                apply = before < threshold;
            } else if (condition().equals(">")) {
                apply = before > threshold;
            } else {
                throw new IllegalArgumentException(condition());
            }
            return apply ? operation.forward(before) : before;
        }

        private long opBack(long after) {
            Set<Long> before = operation.backwards(after);
            if (before.size() != 1) {
                throw new IllegalStateException("We assume non-splitting operation! " + after + " -> " + before);
            }
            return before.iterator().next();
        }

        @Override
        public Set<Long> backwards(long after) {
            long branchTaken = opBack(after);
            Set<Long> inputs = new HashSet<>();

            if (condition().equals("<")) {
                if (after >= threshold) {
                    inputs.add(after);
                }
                if (branchTaken < threshold) {
                    inputs.add(branchTaken);
                }
            } else if (condition().equals(">")) {
                if (after <= threshold) {
                    inputs.add(after);
                }
                if (branchTaken > threshold) {
                    inputs.add(branchTaken);
                }
            } else {
                throw new IllegalArgumentException(condition());
            }
            return inputs;
        }

        @Override
        public Set<Range> backwards(Range after) {
            Range branchTaken = new Range(
                    opBack(after.min()),
                    opBack(after.max()));
            Set<Range> inputs = new HashSet<>();

            if (condition().equals("<")) {
                Range.intersection(
                                branchTaken,
                                new Range(Long.MIN_VALUE, threshold - 1))
                        .ifPresent(inputs::add);
                Range.intersection(
                                after,
                                new Range(threshold, Long.MAX_VALUE))
                        .ifPresent(inputs::add);
            } else if (condition().equals(">")) {
                Range.intersection(
                                branchTaken,
                                new Range(threshold + 1, Long.MAX_VALUE))
                        .ifPresent(inputs::add);
                Range.intersection(
                                after,
                                new Range(Long.MIN_VALUE, threshold))
                        .ifPresent(inputs::add);
            } else {
                throw new IllegalArgumentException(condition());
            }
            return inputs;
        }

        @Override
        public String toString() {
            return operation + " if acc " + condition() + " " + threshold();
        }
    }
}
