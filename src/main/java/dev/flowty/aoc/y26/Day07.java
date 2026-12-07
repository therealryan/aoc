package dev.flowty.aoc.y26;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
        Set<Constraint> pending = parse(data);

        Map<String, Set<Constraint>> regarding = new HashMap<>();
        pending.forEach(c -> c.subjects()
                .forEach(s -> regarding
                        .computeIfAbsent(s, _ -> new HashSet<>())
                        .add(c)));

        Set<Constraint> applied = new HashSet<>();
        Map<String, XY> locations = new HashMap<>();
        boolean growing = true;
        while (growing) {
            int before = locations.size();
            growing = false;
            Iterator<Constraint> ci = pending.iterator();
            while (ci.hasNext()) {
                Constraint c = ci.next();
                if (c.apply(locations)) {
                    ci.remove();
                    applied.add(c);
                    growing = true;
                }
            }
            if (locations.size() != before) {
                growing = true;
            }
        }

        for (Constraint c : applied) {
            c.check(locations);
        }

        return locations.get(target).toString();
    }

    private record XY(int x, int y) {

        private static XY delta(XY a, XY b) {
            return new XY(b.x() - a.x(), b.y() - a.y());
        }

        @Override
        public String toString() {
            return x + "," + y;
        }
    }

    private interface Constraint {

        Set<String> subjects();

        boolean apply(Map<String, XY> locations);

        void check(Map<String, XY> locations);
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
        public boolean apply(Map<String, XY> locations) {
            locations.put(name, xy);
            return true;
        }

        @Override
        public void check(Map<String, XY> locations) {
            if (!locations.get(name).equals(xy)) {
                throw new IllegalStateException("name : " + xy + " != " + locations.get(name));
            }
        }
    }

    private record Translated(String name, XY translation, String referenceName) implements Constraint {
        private static final Pattern PATTERN = Pattern.compile("(\\S+) is \\+?(-?\\d+),\\+?(-?\\d+) from (\\S+)");

        public static Stream<Constraint> offer(String line) {
            return Stream.of(line)
                    .map(PATTERN::matcher)
                    .filter(Matcher::matches)
                    .map(m -> new Translated(
                            m.group(1),
                            new XY(Integer.parseInt(m.group(2)), Integer.parseInt(m.group(3))),
                            m.group(4)))
                    .flatMap(t -> Stream.of(
                            t,
                            new Translated(
                                    t.referenceName,
                                    new XY(-t.translation().x(), -t.translation().y()),
                                    t.name())));
        }

        @Override
        public Set<String> subjects() {
            return Set.of(name);
        }

        @Override
        public boolean apply(Map<String, XY> locations) {
            XY from = locations.get(referenceName);

            if (from != null) {
                XY xy = new XY(from.x() + translation.x(), from.y() + translation.y());
                locations.put(name, xy);
                return true;
            }
            return false;
        }

        @Override
        public void check(Map<String, XY> locations) {
            XY from = locations.get(referenceName);
            XY to = locations.get(name);
            if (from == null || to == null || !translation.equals(XY.delta(from, to))) {
                throw new IllegalStateException(name + " : " + from + " -> " + to + " != " + translation());
            }
        }
    }

    private record Midpoint(String name, String aName, String bName) implements Constraint {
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
        public boolean apply(Map<String, XY> locations) {
            XY a = locations.get(aName);
            XY m = locations.get(name);
            XY b = locations.get(bName);

            if (a != null && m != null && b != null) {
            } else if (a != null && b != null) {

                XY xy = new XY(
                        (a.x() + b.x()) / 2,
                        (a.y() + b.y()) / 2);
                locations.put(name, xy);
            } else if (a != null && m != null) {
                XY xy = new XY(
                        m.x() + (m.x() - a.x()),
                        m.y() + (m.y() - a.y()));
                locations.put(bName, xy);
            } else if (m != null && b != null) {
                XY xy = new XY(
                        m.x() - (m.x() - b.x()),
                        m.y() - (m.y() - b.y()));
                locations.put(aName, xy);
            }

            // do I have contradictory constraints?
            return false;//subjects().stream().filter(locations::containsKey).count() == subjects().size();
        }

        @Override
        public void check(Map<String, XY> locations) {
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
}
