package dev.flowty.aoc.y26;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class Day05 {

    interface Op extends UnaryOperator<Integer> {
    }

    enum OpPattern {
        APPEND("\\[(\\d+)]",
                m -> {
                    int value = Integer.parseInt(m.group(1));
                    return i -> i * 10 + value;
                }),
        MULTIPLY("\\[\\*(\\d+)]",
                m -> {
                    int value = Integer.parseInt(m.group(1));
                    return i -> i * value;
                }),
        DIVIDE("\\[/(\\d+)]",
                m -> {
                    int value = Integer.parseInt(m.group(1));
                    return i -> i / value;
                }),
        REPLACE("\\[(\\d+)->(\\d+)]",
                m -> {
                    String from = m.group(1);
                    String to = m.group(2);
                    return i -> Integer.parseInt(String.valueOf(i).replaceAll(from, to));
                }),
        OCT("\\[oct]",
                _ -> i -> Integer.parseInt(Integer.toOctalString(i))),
        BKSP("\\[bksp]",
                _ -> i -> i / 10),
        ;

        private final Pattern pattern;
        private final Function<Matcher, Op> builder;

        OpPattern(String regex, Function<Matcher, Op> builder) {
            pattern = Pattern.compile(regex);
            this.builder = builder;
        }

        private Optional<Op> offer(String token) {
            return Optional.ofNullable(token)
                    .map(pattern::matcher)
                    .filter(Matcher::matches)
                    .map(builder);
        }

        static Op parse(String token) {
            return Stream.of(values())
                    .map(op -> op.offer(token))
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .findAny()
                    .orElseThrow();
        }
    }

    static int part1(String data) {
        return destinationSum(data, (path, _) -> path <= 3);
    }

    static int part2(String data) {
        return destinationSum(data, (_, value) -> value <= 9999);
    }

    private static int destinationSum(String data, BiPredicate<Integer, Integer> limit) {
        List<Op> ops = Stream.of(data.split(" "))
                .map(OpPattern::parse)
                .toList();

        Map<Integer, Integer> minPaths = new TreeMap<>();
        minPaths.put(0, 0);
        SortedSet<Integer> pending = new TreeSet<>(minPaths.keySet());

        while (!pending.isEmpty()) {
            Integer value = pending.removeFirst();
            Integer path = minPaths.get(value);
            ops.forEach(op -> {
                int nextValue = op.apply(value);
                int nextPath = path + 1;
                if (limit.test(nextPath, nextValue)) {
                    if ((!minPaths.containsKey(nextValue)
                            || minPaths.get(nextValue) > nextPath)) {
                        minPaths.put(nextValue, nextPath);
                        pending.add(nextValue);
                    }
                }
            });
        }

        return minPaths.keySet().stream()
                .mapToInt(i -> i)
                .sum();
    }
}
