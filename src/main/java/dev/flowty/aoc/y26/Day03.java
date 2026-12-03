package dev.flowty.aoc.y26;

public class Day03 {

    /**
     * For each tree in the grid, iterate from there to the right edge of
     * the grid and check if a square with that edge length exists
     */
    public static int part1(String[] data) {
        Grid grid = new Grid(data);
        int squares = 0;
        for (int x = 0; x < grid.width(); x++) {
            for (int y = 0; y < grid.height(); y++) {
                if (grid.isTree(x, y)) {
                    for (int d = 1; d < grid.width() - x; d++) {
                        if (isAASquare(grid, x, y, d)) {
                            squares++;
                        }
                    }
                }
            }
        }
        return squares;
    }

    /**
     * For each tree in the grid, iterate over the grid points in the
     * lower-right quadrant and check if a square with that edge delta exists
     */
    public static int part2(String[] data) {
        Grid grid = new Grid(data);
        int squares = 0;
        for (int x = 0; x < grid.width(); x++) {
            for (int y = 0; y < grid.height(); y++) {
                if (grid.isTree(x, y)) {
                    for (int dx = 1; dx < grid.width() - x; dx++) {
                        for (int dy = 0; dy < grid.height() - y; dy++) {
                            if (isSquare(grid, x, y, dx, dy)) {
                                squares++;
                            }
                        }
                    }
                }
            }
        }
        return squares;
    }

    private static boolean isAASquare(Grid grid, int x, int y, int d) {
        return grid.isTree(x, y)
                && grid.isTree(x + d, y)
                && grid.isTree(x, y + d)
                && grid.isTree(x + d, y + d);
    }

    private static boolean isSquare(Grid grid, int x, int y, int dx, int dy) {
        return grid.isTree(x, y)
                && grid.isTree(x + dx, y + dy)
                && grid.isTree(x + dx - dy, y + dy + dx)
                && grid.isTree(x - dy, y + dx);
    }

    private static class Grid {
        private final char[][] grid;

        private Grid(String[] data) {
            grid = new char[data.length][];
            for (int i = 0; i < data.length; i++) {
                grid[i] = data[i].toCharArray();
            }
        }

        public boolean isTree(int x, int y) {
            return x >= 0
                    && y >= 0
                    && y < grid.length
                    && x < grid[y].length
                    && grid[y][x] == '#';
        }

        private int height() {
            return grid.length;
        }

        private int width() {
            return grid[0].length;
        }
    }
}
