package dev.flowty.aoc.y26;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toSet;

public class Day06 {

    public record XY(int x, int y) {
        @Override
        public String toString() {
            return x + "," + y;
        }

        public XY reflect() {
            return new XY(y(), x());
        }

        public XY rotate() {
            return new XY(-y(), x());
        }

        public XY translate(XY d) {
            return new XY(x() + d.x(), y() + d.y());
        }

        public static XY delta(XY a, XY b) {
            return new XY(b.x() - a.x(), b.y() - a.y());
        }

        public static int crossProduct(XY a, XY b) {
            return a.x() * b.y() - a.y() * b.x();
        }
    }

    static int part1(String[] data) {
        Grid g = new Grid(data);
        while (g.size() > 1) {
            g.stripPerimeter();
        }
        return g.nodes().first();
    }

    static String part2(String[] data, int target, XY f1, XY f2, XY f3) {
        Grid g = new Grid(data);
        g.orient(f1, f2, f3);
        return g.location(target).toString();
    }

    private static class Grid {
        private final Map<Integer, SortedSet<Integer>> links = new TreeMap<>();
        private final Map<Integer, XY> coords = new TreeMap<>();

        private Grid(String[] data) {
            Pattern p = Pattern.compile("(\\d+)-(.*)");
            for (String line : data) {
                Matcher m = p.matcher(line);
                if (m.matches()) {
                    int src = Integer.parseInt(m.group(1));
                    for (String s : m.group(2).split("\\D+")) {
                        int dst = Integer.parseInt(s);
                        links.computeIfAbsent(src, _ -> new TreeSet<>()).add(dst);
                        links.computeIfAbsent(dst, _ -> new TreeSet<>()).add(src);
                    }
                } else {
                    throw new IllegalArgumentException(line);
                }
            }
        }

        private void orient(XY f1, XY f2, XY f3) {
            // create arbitrary coordinates
            makeGridCoords();
            // compare cross products of fixed and arbitrary
            // coords to decide if we need to reflect
            reflect(f1, f2, f3);
            // rotate to make deltas agree with fixed
            rotate(f1, f2, f3);
            // translate to make positions agree with fixed
            translate(f1, f2, f3);
        }

        private void makeGridCoords() {
            // choose an arbitary corner, make it the origin
            int root = links.entrySet().stream()
                    .filter(e -> e.getValue().size() == 2)
                    .map(Map.Entry::getKey)
                    .findFirst()
                    .orElseThrow();
            coords.put(root, new XY(0, 0));

            // traverse the adjacent edges, make them the ordinals
            Integer right = links.get(root).first();
            fillEdgeLocations(right, 1, 0);
            Integer up = links.get(root).last();
            fillEdgeLocations(up, 0, 1);

            // flood-fill the rest: every node with two located neighbours is at the max of their coordinates
            Deque<Integer> pending = new ArrayDeque<>();
            pending.add(commonUnlocatedNeighbour(right, up));
            while (coords.size() < links.size()) {
                int id = pending.removeFirst();
                Set<XY> neighbours = links.get(id).stream()
                        .map(coords::get)
                        .filter(Objects::nonNull)
                        .collect(toSet());
                if (neighbours.size() != 2) {
                    throw new IllegalStateException();
                }
                coords.put(id, new XY(
                        neighbours.stream().mapToInt(XY::x).max().getAsInt(),
                        neighbours.stream().mapToInt(XY::y).max().getAsInt()));
                // we've added a location, more nodes now have two located neighbours
                links.get(id).stream()
                        .filter(n -> !coords.containsKey(n))
                        .filter(n -> links.get(n).stream()
                                .filter(coords::containsKey)
                                .count() == 2)
                        .forEach(pending::add);
            }
        }

        private void reflect(XY f1, XY f2, XY f3) {
            XY d12 = XY.delta(f1, f2);
            XY d13 = XY.delta(f1, f3);
            int dcp = XY.crossProduct(d12, d13);

            XY a12 = XY.delta(coords.get(1), coords.get(2));
            XY a13 = XY.delta(coords.get(1), coords.get(3));
            int acp = XY.crossProduct(a12, a13);

            if (Math.signum(acp) != Math.signum(dcp)) {
                coords.keySet().forEach(id -> coords.compute(id, (_, xy) -> xy.reflect()));
            }
        }

        private void rotate(XY f1, XY f2, XY f3) {
            XY d12 = XY.delta(f1, f2);
            XY d13 = XY.delta(f1, f3);
            XY a12 = XY.delta(coords.get(1), coords.get(2));
            XY a13 = XY.delta(coords.get(1), coords.get(3));

            while (!(d12.equals(a12) && d13.equals(a13))) {
                coords.keySet().forEach(id -> coords.compute(id, (_, xy) -> xy.rotate()));
                a12 = XY.delta(coords.get(1), coords.get(2));
                a13 = XY.delta(coords.get(1), coords.get(3));
            }
        }

        private void translate(XY f1, XY f2, XY f3) {
            XY d = XY.delta(coords.get(1), f1);
            coords.keySet().forEach(id -> coords.compute(id, (_, xy) -> xy.translate(d)));

            if (!f1.equals(coords.get(1)) || !f2.equals(coords.get(2)) || !f3.equals(coords.get(3))) {
                throw new IllegalStateException();
            }
        }

        private void fillEdgeLocations(int start, int dx, int dy) {
            XY o = links.get(start).stream().map(coords::get)
                    .filter(Objects::nonNull)
                    .findFirst()
                    .orElseThrow();
            int x = o.x;
            int y = o.y;
            int id = start;
            do {
                x += dx;
                y += dy;
                coords.put(id, new XY(x, y));
                id = links.get(id).stream()
                        .filter(c -> !coords.containsKey(c))
                        .filter(c -> links.get(c).size() <= 3)
                        .findFirst()
                        .orElseThrow();
            } while (links.get(id).size() == 3);
            x += dx;
            y += dy;
            coords.put(id, new XY(x, y));
        }

        private XY location(int id) {
            return coords.get(id);
        }

        private int commonUnlocatedNeighbour(int a, int b) {
            SortedSet<Integer> n = new TreeSet<>(links.get(a));
            n.retainAll(links.get(b));
            n.removeIf(coords::containsKey);
            if (n.size() != 1) {
                throw new IllegalArgumentException("no common unlocated neighbours of " + a + " and " + b);
            }
            return n.first();
        }

        private void stripPerimeter() {
            Set<Integer> toRemove = links.entrySet().stream()
                    .filter(e -> e.getValue().size() < 4)
                    .map(Map.Entry::getKey)
                    .collect(toSet());
            toRemove.forEach(links::remove);
            links.values().forEach(v -> v.removeAll(toRemove));
        }

        public int size() {
            return links.size();
        }

        public SortedSet<Integer> nodes() {
            return new TreeSet<>(links.keySet());
        }

        @Override
        public String toString() {
            Map<Integer, Integer> degree = new TreeMap<>();
            links.forEach((id, neighbours) -> degree.compute(
                    neighbours.size(),
                    (_, v) -> v == null ? 1 : v + 1));
            return "Grid with " + links.size() + " nodes and degrees " + degree + "\n"
                    + coords.entrySet().stream()
                    .map(e -> e.getKey() + ":" + e.getValue())
                    .collect(joining("\n"));
        }
    }
}
