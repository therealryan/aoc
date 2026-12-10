package dev.flowty.aoc.y26.d07;

import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

record Translated(String name, XY translation, String referenceName) implements Constraint {
    private static final Pattern PATTERN = Pattern.compile("(\\S+) is \\+?(-?\\d+),\\+?(-?\\d+) from (\\S+)");

    public static Stream<Constraint> offer(String line) {
        return Stream.of(line)
                .map(PATTERN::matcher)
                .filter(Matcher::matches)
                .map(m -> new Translated(
                        m.group(1),
                        new XY(Integer.parseInt(m.group(2)), Integer.parseInt(m.group(3))),
                        m.group(4)));
    }

    @Override
    public Set<String> subjects() {
        return Set.of(name, referenceName);
    }

    @Override
    public boolean apply(Locations locations) {
        XY fixedFrom = locations.fixed(referenceName);
        XY fixedTo = locations.fixed(name);

        // is one fixed? we can resolve
        if (fixedFrom != null && fixedTo != null) {
            return true;
        } else if (fixedFrom != null) {
            XY xy = new XY(fixedFrom.x() + translation.x(), fixedFrom.y() + translation.y());
            locations.fixed(name, xy);
            return true;
        } else if (fixedTo != null) {
            XY xy = new XY(fixedTo.x() - translation.x(), fixedTo.y() - translation.y());
            locations.fixed(referenceName, xy);
            return true;
        }

        return false;
    }

    @Override
    public double relax(Locations locations) {
        // we're in the wobble-zone!
        XY fluidFrom = locations.get(referenceName);
        XY fluidTo = locations.get(name);
        XY delta = XY.delta(fluidFrom, fluidTo);
        XY error = XY.delta(delta, translation);
        locations.adjust(referenceName, error.scale(-0.5));
        locations.adjust(name, error.scale(0.5));

        return error.length();
    }

    @Override
    public void check(Locations locations) {
        XY from = locations.get(referenceName);
        XY to = locations.get(name);
        if (from == null || to == null || !translation.equals(XY.delta(from, to))) {
            throw new IllegalStateException(name + " : " + from + " -> " + to + " != " + translation());
        }
    }
}
