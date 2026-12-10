package dev.flowty.aoc.y26.d07;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public interface Constraint {

    static Set<Constraint> parse(String[] data) {
        List<Function<String, Stream<Constraint>>> parsers = List.of(
                Fixed::offer,
                Translated::offer,
                Midpoint::offer);
        return Stream.of(data)
                .flatMap(line -> parsers.stream()
                        .flatMap(p -> p.apply(line)))
                .collect(Collectors.toSet());
    }

    static Set<Constraint> relevant(Set<Constraint> all, String target) {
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

    Set<String> subjects();

    boolean apply(Locations locations);

    double relax(Locations locations);

    void check(Locations locations);
}
