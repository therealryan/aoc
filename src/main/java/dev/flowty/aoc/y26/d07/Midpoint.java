package dev.flowty.aoc.y26.d07;

import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

record Midpoint(String name, String aName, String bName) implements Constraint {
    private static final Pattern PATTERN = Pattern.compile("(\\S+) is between (\\S+) and (\\S+)");

    public static Stream<Constraint> offer(String line) {
        return Stream.ofNullable(line)
                .map(PATTERN::matcher)
                .filter(Matcher::matches)
                .map(m -> new Midpoint(m.group(1), m.group(2), m.group(3)));
    }

    @Override
    public Set<String> subjects() {
        return Set.of(name, aName, bName);
    }

    @Override
    public boolean apply(Locations locations) {
        XY fixedA = locations.fixed(aName);
        XY fixedMid = locations.fixed(name);
        XY fixedB = locations.fixed(bName);

        if (fixedA != null && fixedMid != null && fixedB != null) {
            return true;
        } else if (fixedA != null && fixedB != null) {
            locations.fixed(name, fixedA.add(XY.delta(fixedA, fixedB).scale(0.5)));
            return true;
        } else if (fixedA != null && fixedMid != null) {
            locations.fixed(bName, fixedMid.add(XY.delta(fixedA, fixedMid)));
            return true;
        } else if (fixedMid != null && fixedB != null) {
            locations.fixed(aName, fixedMid.add(XY.delta(fixedB, fixedMid)));
            return true;
        }
        return false;
    }

    @Override
    public double relax(Locations locations) {
        XY fixedA = locations.fixed(aName);
        XY fixedMid = locations.fixed(name);
        XY fixedB = locations.fixed(bName);

        // we're in the springy zone!
        if (fixedA != null) {
            XY mid = locations.get(name);
            XY b = locations.get(bName);
            XY full = XY.delta(fixedA, b);
            XY half = XY.delta(fixedA, mid);

            XY desiredFull = half.scale(2);
            XY fullError = XY.delta(full, desiredFull);

            XY desiredHalf = full.scale(0.5);
            XY halfError = XY.delta(half, desiredHalf);

            locations.adjust(bName, fullError.scale(0.5));
            locations.adjust(name, halfError.scale(0.5));

            return (fullError.length() + halfError.length()) / 2;
        } else if (fixedMid != null) {
            XY a = locations.get(aName);
            XY b = locations.get(bName);
            XY mid = a.add(XY.delta(a, b).scale(0.5));
            XY error = XY.delta(mid, fixedMid);
            locations.adjust(aName, error);
            locations.adjust(bName, error);

            return error.length();
        } else if (fixedB != null) {
            XY a = locations.get(aName);
            XY mid = locations.get(name);
            XY full = XY.delta(fixedB, a);
            XY half = XY.delta(fixedB, mid);

            XY desiredFull = half.scale(2);
            XY fullError = XY.delta(full, desiredFull);
            XY desiredHalf = full.scale(0.5);
            XY halfError = XY.delta(half, desiredHalf);

            locations.adjust(aName, fullError.scale(0.5));
            locations.adjust(name, halfError.scale(0.5));

            return (fullError.length() + halfError.length()) / 2;
        } else {
            // fully wobbly!
            XY a = locations.get(aName);
            XY mid = locations.get(name);
            XY b = locations.get(bName);
            XY desiredMid = XY.delta(a, b).scale(0.5);
            XY error = XY.delta(mid, desiredMid);

            locations.adjust(aName, error.scale(-0.333));
            locations.adjust(name, error.scale(0.666));
            locations.adjust(bName, error.scale(-0.333));

            return error.length();
        }
    }

    @Override
    public void check(Locations locations) {
        XY a = locations.get(aName);
        XY m = locations.get(name);
        XY b = locations.get(bName);

        if (a == null || b == null || m == null
                || m.x() != (a.x() + b.x()) / 2
                || m.y() != (a.y() + b.y()) / 2) {
            throw new IllegalStateException(name + " : " + a + " - " + m + " - " + b);
        }
    }
}
