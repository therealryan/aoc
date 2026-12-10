package dev.flowty.aoc.y26.d07;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Day07 {

    static String part1(String[] data) {
        return locate(data, "SHOVEL");
    }

    static String part2(String[] data) {
        return locate(data, "X");
    }

    static String locate(String[] data, String target) {
        Set<Constraint> all = Constraint.parse(data);
        Set<Constraint> relevant = Constraint.relevant(all, target);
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

        if (locations.fixed(target) != null) {
            return locations.fixed(target).rounded();
        }

        locations.fluid("X", new XY(-6, 0));
        locations.fluid("E", new XY(10.1, 0));
        locations.fluid("C", new XY(6, 0));

        double correction = 1;
        while (correction > 0.001) {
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

}
