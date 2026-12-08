package dev.flowty.aoc.y26;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day07 {

    static String part1(String[] data) {
        return locate(data, "SHOVEL");
    }

    static String part2(String[] data) {
        return locate(data, "X");
    }

    static String locate(String[] data, String target) {
        Set<Constraint> all = parse(data);
        Set<Constraint> relevant = relevant(all, target);
        Locations locations = new Locations();

        Set<Constraint> satisfied = new HashSet<>();
        // analytic growth
        boolean growing = true;
        while (growing) {
            growing = false;
            Iterator<Constraint> ci = relevant.iterator();
            while (ci.hasNext()) {
                Constraint c = ci.next();
                if (c.apply(locations)) {
                    ci.remove();
                    satisfied.add(c);
                    growing = true;
                }
            }
        }

        double correction = 1;
        while (correction > 0.001) {

//            locations.fluid("X", new XY(-6, 0));
//            locations.fluid("E", new XY(11, 0));
//            locations.fluid("C", new XY(6, 0));

            correction = 0;
            for (Constraint c : relevant) {
                correction += c.relax(locations);
            }
            locations.applyAdjustments();
        }

        if (Double.isNaN(correction)) {
            throw new IllegalStateException("sploded");
        }

        for (Constraint c : satisfied) {
            c.check(locations);
        }


        return locations.get(target).rounded();
    }

    static class Locations {
        private final Map<String, XY> fixed = new TreeMap<>();
        private final Map<String, XY> fluid = new TreeMap<>();

        private final Map<String, List<XY>> adjustments = new TreeMap<>();

        void fixed(String name, XY xy) {
            fixed.put(name, xy);
            fluid.remove(name);
        }

        private XY fixed(String name) {
            return fixed.get(name);
        }

        void fluid(String name, XY xy) {
            if (fixed.containsKey(name)) {
                throw new IllegalStateException(name);
            }
            fluid.put(name, xy);
        }

        private void adjust(String name, XY delta) {
            if (fixed.containsKey(name)) {
                throw new IllegalStateException(name);
            }
            adjustments.computeIfAbsent(name, _ -> new ArrayList<>()).add(delta);
        }

        void applyAdjustments() {

            adjustments.forEach((name, al) -> {
                if (fixed.containsKey(name)) {
                    // no need
                } else {
                    XY adj = al.stream()
                            .reduce(new XY(0, 0), XY::add);
                    fluid(name, get(name).add(adj));
                }
            });
            adjustments.clear();
        }

        private XY fluid(String name) {
            if (!fixed.containsKey(name) && !fluid.containsKey(name)) {
                Random rng = new Random(name.hashCode());
                for (int i = 0; i < 1000; i++) {
                    rng.nextDouble();
                }
                fluid(name, new XY(
                        rng.nextInt(100),
                        rng.nextInt(100)));
                fluid(name, new XY(0, 0));
            }
            return fluid.get(name);
        }


        XY get(String name) {
            return Stream.of(
                            fixed(name),
                            fluid(name))
                    .filter(Objects::nonNull)
                    .findFirst()
                    .orElse(null);
        }

        public String summary() {
            return "Locations: fixed " + fixed.size() + " fluid " + fluid.size();
        }
    }

    record XY(double x, double y) {
        private static XY delta(XY a, XY b) {
            return new XY(b.x() - a.x(), b.y() - a.y());
        }

        private XY scale(double s) {
            return new XY(s * x(), s * y());
        }

        private XY add(XY xy) {
            return new XY(x() + xy.x(), y() + xy.y());
        }

        private double length() {
            return Math.sqrt(x() * x() + y() * y());
        }

        @Override
        public String toString() {
            return x + "," + y;
        }

        public String rounded() {
            return (Math.round(x())) + "," + (Math.round(y()));
        }
    }

    private interface Constraint {

        Set<String> subjects();

        boolean apply(Locations locations);

        double relax(Locations locations);

        void check(Locations locations);
    }

    private static Set<Constraint> parse(String[] data) {
        List<Function<String, Stream<Constraint>>> parsers = List.of(
                Fixed::offer,
                Translated::offer,
                Midpoint::offer);
        return Stream.of(data)
                .flatMap(line -> parsers.stream()
                        .flatMap(p -> p.apply(line)))
                .collect(Collectors.toSet());
    }

    private record Fixed(String name, XY xy) implements Constraint {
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

    private static Set<Constraint> relevant(Set<Constraint> all, String target) {
        Map<String, Set<Constraint>> regarding = new HashMap<>();
        all.forEach(c -> c.subjects()
                .forEach(s -> regarding
                        .computeIfAbsent(s, _ -> new HashSet<>())
                        .add(c)));

        SortedSet<String> pending = new TreeSet<>();
        pending.add(target);
        Set<String> seen = new TreeSet<>();
        Set<Constraint> relevant = new HashSet<>();
        while (!pending.isEmpty()) {
            String t = pending.removeFirst();
            seen.add(t);
            regarding.get(t).forEach(c -> {
                relevant.add(c);
                c.subjects().stream()
                        .filter(s -> !seen.contains(s))
                        .forEach(pending::add);
            });
        }
        return relevant;
    }
}
