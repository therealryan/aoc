package dev.flowty.aoc.y26.d07;

import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

record Fixed(String name, XY xy) implements Constraint {
    private static final Pattern PATTERN = Pattern.compile("(\\S+) is at (-?\\d+),(-?\\d+)");

    public static Stream<Constraint> offer(String line) {
        return Stream.of(line)
                .map(PATTERN::matcher)
                .filter(Matcher::matches)
                .map(m -> new Fixed(
                        m.group(1),
                        new XY(Integer.parseInt(m.group(2)), Integer.parseInt(m.group(3)))));
    }

    @Override
    public Set<String> subjects() {
        return Set.of(name);
    }

    @Override
    public boolean apply(Locations locations) {
        locations.fixed(name, xy);
        return true;
    }

    @Override
    public double relax(Locations locations) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void check(Locations locations) {
        if (!locations.get(name).equals(xy)) {
            throw new IllegalStateException("name : " + xy + " != " + locations.get(name));
        }
    }
}
