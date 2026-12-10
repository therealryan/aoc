package dev.flowty.aoc.y26;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Stream;

import static java.util.Comparator.comparing;

public class Day10 {

    private static final Set<CR> DIRECTIONS = Set.of(
            new CR(1, 0),
            new CR(-1, 0),
            new CR(0, 1),
            new CR(0, -1)
    );

    public static long part1(String[] data) {
        return new Labyrinth(data).unicastProduct();
    }

    public static long part2(String[] data) {
        return new Labyrinth(data).broadcastProduct();
    }

    private record CR(int column, int row) {

    }

    private record Labyrinth(List<Region> regions) {
        private Labyrinth(String[] data) {
            this(new ArrayList<>());
            List<String> rl = new ArrayList<>();
            for (String line : data) {
                if (line.isEmpty()) {
                    regions.add(new Region(rl));
                    rl.clear();
                } else {
                    rl.add(line);
                }
            }
            regions.add(new Region(rl));
        }

        public long unicastProduct() {
            return regions.stream()
                    .mapToLong(Region::unicastSum)
                    .reduce(1, (a, b) -> a * b);
        }

        public long broadcastProduct() {
            return regions.stream()
                    .mapToLong(Region::broadcast)
                    .reduce(1, (a, b) -> a * b);
        }
    }

    private record Region(
            Set<CR> navigable, List<CR> start, List<CR> shelters, Map<CR, Integer> distance) {

        public Region(List<String> data) {
            this(new HashSet<>(), new ArrayList<>(), new ArrayList<>(), new HashMap<>());
            for (int i = 0; i < data.size(); i++) {
                for (int j = 0; j < data.get(i).length(); j++) {
                    CR cr = new CR(j, i);
                    char c = data.get(cr.row()).charAt(cr.column());
                    if (c == '.') {
                        navigable.add(cr);
                    } else if (c == '@') {
                        navigable.add(cr);
                        start.add(cr);
                    } else if (c == 'S') {
                        navigable.add(cr);
                        shelters.add(cr);
                    }
                }
            }

            shelters.forEach(s -> distance.put(s, 0));
            Deque<CR> pending = new ArrayDeque<>(distance.keySet());
            while (!pending.isEmpty()) {
                CR p = pending.poll();
                int d = distance.get(p);
                navigableNeighbours(List.of(p))
                        .flatMap(Collection::stream)
                        .forEach(n -> {
                            if (!distance.containsKey(n) || distance.get(n) > d + 1) {
                                distance.put(n, d + 1);
                                pending.add(n);
                            }
                        });
            }
        }

        private Stream<List<CR>> navigableNeighbours(List<CR> locs) {
            Set<List<CR>> next = new HashSet<>();
            for (CR dir : DIRECTIONS) {
                List<CR> nl = locs.stream()
                        .map(cr -> {
                            CR ncr = new CR(
                                    cr.column() + dir.column(),
                                    cr.row() + dir.row());
                            return navigable.contains(ncr) ? ncr : cr;
                        })
                        .toList();
                next.add(nl);
            }
            return next.stream();
        }

        private int unicastSum() {
            int d = 0;
            Iterator<CR> sti = start.iterator();
            Iterator<CR> shi = shelters.iterator();
            while (sti.hasNext() && shi.hasNext()) {
                d += lengthToShelter(List.of(sti.next()), List.of(shi.next()));
            }
            return d;
        }

        private int broadcast() {
            return lengthToShelter(start, shelters);
        }

        private int lengthToShelter(List<CR> start, List<CR> shelter) {
            Map<List<CR>, Integer> lengthTo = new HashMap<>();
            lengthTo.put(start, 0);

            Queue<List<CR>> pending = new PriorityQueue<>(comparing(
                    p -> 10 * lengthTo.get(p)
                            + p.stream()
                            .mapToInt(distance::get)
                            .sum()));
            pending.addAll(lengthTo.keySet());

            while (!pending.isEmpty()) {
                List<CR> pos = pending.poll();
                Integer path = lengthTo.get(pos);
                if (shelter.equals(pos)) {
                    return path;
                }

                navigableNeighbours(pos)
                        .forEach(next -> {
                            if (!lengthTo.containsKey(next)
                                    || lengthTo.get(next) > path + 1) {
                                lengthTo.put(next, path + 1);
                                pending.add(next);
                            }
                        });
            }
            throw new IllegalStateException();
        }
    }
}
