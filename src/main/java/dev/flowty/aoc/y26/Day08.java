package dev.flowty.aoc.y26;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class Day08 {

    static String part1(String[] data) {
        Params p = new Params(data);
        return compute(p);
    }

    static String part2(String[] data) {
        Params p = new Params(data);
        p = new Params(p.seed(), p.start() + 100000000000000L, p.length());
        return compute(p);
    }

    static String brute(String[] data) {
        Params p = new Params(data);
        StringBuilder source = new StringBuilder(p.seed());
        int step = 1;
        while (source.length() < p.start() + p.length()) {
            String sub = source.substring(step - 1, step - 1 + step);
            source.append(new StringBuilder(sub)
                    .reverse()
            );
            step++;
        }
        return source.substring((int) p.start() - 1, (int) p.start() - 1 + p.length());
    }

    private static String compute(Params p) {
        Map<Long, Character> chars = new HashMap<>();
        for (int i = 0; i < p.seed().length(); i++) {
            chars.put((long) (i + 1), p.seed().charAt(i));
        }
        StringBuilder pw = new StringBuilder();
        for (long i = p.start; i < p.start + p.length; i++) {
            pw.append(pwChar(p, chars, i));
        }
        return pw.toString();
    }

    private static char pwChar(Params p, Map<Long, Character> chars, long index) {
        if (chars.containsKey(index)) {
            return chars.get(index);
        }
        long step = step(index - p.seed.length());
        long start = stepSize(step);
        long indexInStep = (index - p.seed().length()) - start;
        long reversed = step - indexInStep;
        return pwChar(p, chars, step + reversed);
    }

    static long step(long index) {
        return (long) Math.ceil((Math.sqrt(8 * index + 1) - 1) / 2);
    }

    static long stepSize(long step) {
        return step * (step - 1) / 2;
    }


    private record Params(String seed, long start, int length) {
        private static final Pattern SEED_PATTERN = Pattern.compile("Seed: (.+)");
        private static final Pattern START_PATTERN = Pattern.compile("Password start: (\\d+)");
        private static final Pattern LENGTH_PATTERN = Pattern.compile("Password length: (\\d+)");

        Params(String[] data) {
            this(
                    Stream.of(data)
                            .map(SEED_PATTERN::matcher)
                            .filter(Matcher::matches)
                            .map(m -> m.group(1))
                            .findAny()
                            .orElseThrow(),
                    Stream.of(data)
                            .map(START_PATTERN::matcher)
                            .filter(Matcher::matches)
                            .map(m -> m.group(1))
                            .map(Integer::parseInt)
                            .findAny()
                            .orElseThrow(),
                    Stream.of(data)
                            .map(LENGTH_PATTERN::matcher)
                            .filter(Matcher::matches)
                            .map(m -> m.group(1))
                            .map(Integer::parseInt)
                            .findAny()
                            .orElseThrow()
            );
        }
    }
}
