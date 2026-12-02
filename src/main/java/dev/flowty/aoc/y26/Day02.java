package dev.flowty.aoc.y26;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Day02 {

    private static String[] WAYPOINTS = "roygbv".split("");

    /**
     * Map from source point to destination point to travel cost
     */
    private static Map<String, Map<String, Integer>> COST = new HashMap<>();

    static {
        // calculate the cost between all points. There's a non-iterative way to do
        // this but it's a one-time cost, so meh
        for (int i = 0; i < WAYPOINTS.length; i++) {
            for (int j = 0; j < WAYPOINTS.length; j++) {
                String src = WAYPOINTS[i];
                String dst = WAYPOINTS[j];
                int cost = 1;
                String cur = WAYPOINTS[(i + cost) % WAYPOINTS.length];
                while (!dst.equals(cur)) {
                    cost++;
                    cur = WAYPOINTS[(i + cost) % WAYPOINTS.length];
                }

                COST.computeIfAbsent(src, _ -> new HashMap<>()).put(dst, cost);
            }
        }
    }

    /**
     * Consume each waypoint and accumulate the travel costs
     */
    public static long part1(String input) {
        int cost = 0;
        String cur = "r";
        for (String dst : input.split("")) {
            cost += COST.get(cur).get(dst);
            cur = dst;
        }
        return cost;
    }

    /**
     * Optimal distance reached by repeating waypoints as much as possible, then choosing the
     * most-distant waypoint to repeat next
     */
    public static long part2(String input) {
        // count how many of each waypoint we have
        Map<String, Integer> points = new HashMap<>();
        for (String wp : input.split("")) {
            points.compute(wp, (k, v) -> v == null ? 1 : v + 1);
        }

        String cur = "r";
        StringBuilder optimised = new StringBuilder();
        while (!points.isEmpty()) {
            String c = cur;
            // find the most distant waypoint
            String dst = points.keySet().stream()
                    .max(Comparator.comparing(wp -> COST.get(c).get(wp)))
                    .get();
            // repeat it
            optimised.append(dst.repeat(points.get(dst)));
            points.remove(dst);
            cur = dst;
        }

        return part1(optimised.toString());
    }
}
