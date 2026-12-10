package dev.flowty.aoc.y26.d07;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.TreeMap;
import java.util.stream.Stream;

class Locations {
    private final Map<String, XY> fixed = new TreeMap<>();
    private final Map<String, XY> fluid = new TreeMap<>();

    private final Map<String, List<XY>> adjustments = new TreeMap<>();

    void fixed(String name, XY xy) {
        fixed.put(name, xy);
        fluid.remove(name);
    }

    XY fixed(String name) {
        return fixed.get(name);
    }

    void fluid(String name, XY xy) {
        if (fixed.containsKey(name)) {
            throw new IllegalStateException(name);
        }
        fluid.put(name, xy);
    }

    void adjust(String name, XY delta) {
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
                        .reduce(new XY(0, 0), XY::add)
                        .scale(1.0 / al.size());
                fluid(name, get(name).add(adj));
            }
        });
        adjustments.clear();
    }

    XY fluid(String name) {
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
}
