package dev.flowty.aoc.y26;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

class Day01 {

    static long part1(String[] input) {
        return findTripleProduct(input, counts -> Comparator.<Long, Long>comparing(counts::get).reversed());
    }

    static long part2(String[] input) {
        return findTripleProduct(input, counts -> Comparator.comparing(counts::get));
    }

    private static long findTripleProduct(String[] input, Function<Map<Long, Long>, Comparator<Long>> order) {
        Map<Long, Long> counts = new HashMap<>();
        for (String id : input) {
            counts.compute(Long.parseLong(id), (_, v) -> v == null ? 1 : v + 1);
        }

        List<Long> ids = new ArrayList<>(counts.keySet());
        ids.sort(order.apply(counts));

        long product = 1;
        for (int i = 0; i < 3; i++) {
            product *= ids.get(i);
        }

        return product;
    }
}
