package dev.flowty.aoc.y26;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day09 {

    static long part1(String[] data) {
        Board b = new Board(data);
        b.infer();
        return b.cost();
    }

    static long part2(String[] data) {
        Board b = new Board(data);
        b.fill();
        return b.cost();
    }

    private static class Board {

        private record CR(int column, int row) {
            CR north() {
                return new CR(column(), row() - 1);
            }

            CR south() {
                return new CR(column(), row() + 1);
            }

            CR east() {
                return new CR(column() + 1, row());
            }

            CR west() {
                return new CR(column() - 1, row());
            }

            int positionCost() {
                return (row + 1) + (column * 1000);
            }
        }

        private final Trace[][] grid;
        private final List<CR> cells = new ArrayList<>();
        private final Map<CR, Trace> placed = new HashMap<>();

        Board(String[] data) {
            grid = new Trace[data.length][];
            for (int i = 0; i < grid.length; i++) {
                grid[i] = new Trace[data[i].length()];
                for (int j = 0; j < grid[i].length; j++) {
                    grid[i][j] = Trace.parse(data[i].charAt(j));
                }
            }
            iterate(cells::add);
        }

        void infer() {
            while (cells.stream()
                    .mapToInt(this::infer)
                    .sum() > 0) {
                // we're adding traces!
            }
        }

        private int infer(CR cr) {
            int a = 0;
            Trace t = at(cr);
            if (t == Trace.DG) {
                // two directions are blocked
                boolean n = at(cr.north()).south;
                boolean s = at(cr.south()).north;
                boolean e = at(cr.east()).west;
                boolean w = at(cr.west()).east;
                a += populate(n, s, e, w, cr);
            }
            t = at(cr);
            if (t == Trace.DG) {
                // two directions are incoming connections
                boolean n = at(cr.north()) != Trace.DG
                        && at(cr.north()).south;
                boolean s = at(cr.south()) != Trace.DG
                        && at(cr.south()).north;
                boolean e = at(cr.east()) != Trace.DG
                        && at(cr.east()).west;
                boolean w = at(cr.west()) != Trace.DG
                        && at(cr.west()).east;
                a += populate(n, s, e, w, cr);
            }
            return a;
        }

        private record Solution(List<CR> path, Map<CR, Trace> traces) {
            boolean isComplete(Board board, Set<CR> damaged) {
                if (!traces.keySet().equals(damaged)) {
                    return false;
                }
                // TODO
                return false;
            }

            boolean isValid(Board board, Set<CR> damaged) {
                board.place(traces);
                //TODO
                return false;
            }
        }

        void fill() {
            infer();
            collapse();
            Set<CR> damaged = cells.stream()
                    .filter(cr -> at(cr) == Trace.DG)
                    .collect(Collectors.toUnmodifiableSet());

            Deque<Solution> pending = new ArrayDeque<>();

            while (!pending.isEmpty()) {
                Solution s = pending.pop();
            }
        }

        private void collapse() {
            placed.forEach((cr, t) -> grid[cr.row()][cr.column()] = t);
            placed.clear();
        }

        private Map<CR, Trace> placements() {
            return new HashMap<>(placed);
        }

        private void place(Map<CR, Trace> traces) {
            placed.clear();
            placed.putAll(traces);
        }


        private int populate(boolean n, boolean s, boolean e, boolean w, CR cr) {
            if (n && s && !e && !w) {
                placed.put(cr, Trace.NS);
                return 1;
            } else if (!n && !s && e && w) {
                placed.put(cr, Trace.EW);
                return 1;
            } else if (n && !s && e && !w) {
                placed.put(cr, Trace.NE);
                return 1;
            } else if (n && !s && !e && w) {
                placed.put(cr, Trace.NW);
                return 1;
            } else if (!n && s && e && !w) {
                placed.put(cr, Trace.SE);
                return 1;
            } else if (!n && s && !e && w) {
                placed.put(cr, Trace.SW);
                return 1;
            }
            return 0;
        }

        Trace at(CR cr) {
            if (cr.row() < 0 || cr.row() >= grid.length) {
                return Trace.XX;
            }
            if (cr.column() < 0 || cr.column() >= grid[cr.row()].length) {
                return Trace.XX;
            }
            return placed.getOrDefault(cr, grid[cr.row()][cr.column()]);
        }

        long cost() {
            return cells.stream()
                    .mapToLong(cr -> (long) at(cr).cost * cr.positionCost())
                    .sum();
        }

        void iterate(Consumer<CR> action) {
            for (int row = 0; row < grid.length; row++) {
                for (int col = 0; col < grid[row].length; col++) {
                    action.accept(new CR(col, row));
                }
            }
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < grid.length; row++) {
                for (int col = 0; col < grid[row].length; col++) {
                    CR cr = new CR(col, row);
                    sb.append(at(cr).vis);
                }
                sb.append("\n");
            }
            return sb.toString();
        }
    }

    private enum Trace {
        DG('.', ' ', true, true, true, true, 0),
        XX('#', '█', false, false, false, false, 0),
        NS('|', '│', true, true, false, false, 2),
        EW('-', '─', false, false, true, true, 3),
        SE('F', '┌', false, true, true, false, 5),
        SW('7', '┐', false, true, false, true, 7),
        NE('L', '└', true, false, true, false, 11),
        NW('J', '┘', true, false, false, true, 13),
        ;

        private final char parse;
        private final char vis;
        private final boolean north;
        private final boolean south;
        private final boolean east;
        private final boolean west;
        private final int cost;

        Trace(char parse, char vis, boolean north, boolean south, boolean east, boolean west, int cost) {
            this.parse = parse;
            this.vis = vis;
            this.north = north;
            this.south = south;
            this.east = east;
            this.west = west;
            this.cost = cost;
        }

        static Trace parse(char c) {
            return Stream.of(values())
                    .filter(t -> t.parse == c)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("'" + c + "'"));
        }
    }
}
