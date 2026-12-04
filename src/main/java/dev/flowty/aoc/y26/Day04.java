package dev.flowty.aoc.y26;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.stream.Collectors;

import static java.util.Comparator.comparing;

class Day04 {

    static int part1(String[] data) {
        int result = 0;
        for (String barcode : data) {
            result += consumingMinPattern(barcode).length();
        }
        return result;
    }

    static int part2(String[] data) {
        return part1(new String[]{String.join("", data)});
    }

    private static String consumingMinPattern(String barcode) {
        if (barcode.matches("\\?+")) {
            return "r";
        }
        Deque<Character> remaining = barcode.chars().mapToObj(i -> (char) i).collect(Collectors.toCollection(ArrayDeque::new));
        Set<Character> palette = new HashSet<>(remaining);
        palette.remove('?');

//        System.out.println("for " + barcode);

        PriorityQueue<String> patterns = new PriorityQueue<>(comparing(String::length));
        patterns.add("");
        while (!patterns.isEmpty()) {
            String pattern = patterns.remove();
//            System.out.println(" " + pattern);
            if (matches(barcode, pattern)) {
//                System.out.println("  match!");
                return pattern;
            } else if (matches(barcode.substring(0, pattern.length()), pattern)) {
//                System.out.println("  maybe match!");
                Character next = barcode.charAt(pattern.length());
                if (next == '?') {
//                    System.out.println("    branching to " + palette);
                    palette.stream().map(c -> pattern + c).forEach(patterns::add);
                } else {
//                    System.out.println("    next is " + next);
                    patterns.add(pattern + next);
                }
            } else {
//                System.out.println("  no match!");
            }
//            System.out.println("  lopping with " + patterns);
        }

        throw new IllegalStateException(barcode + " " + patterns);
    }

    private static String minPattern(String barcode) {
        if (barcode.matches("\\?+")) {
            return "r";
        }
        Set<Character> palette = barcode.chars().mapToObj(i -> (char) i).collect(Collectors.toSet());
        palette.remove('?');
        PriorityQueue<String> patterns = new PriorityQueue<>(comparing(String::length));
        patterns.add("");

        while (!patterns.isEmpty()) {
            String p = patterns.remove();
            if (matches(barcode, p)) {
                return p;
            } else if (mightMatch(barcode, p)) {
                patterns.addAll(children(barcode, p, palette));
            }
        }
        throw new IllegalStateException();
    }

    private static boolean matches(String barcode, String pattern) {
        for (int i = 0; i < barcode.length(); i++) {
            if (barcode.charAt(i) != '?') {
                if (pattern.isEmpty()
                        || barcode.charAt(i) != pattern.charAt(i % pattern.length())) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean mightMatch(String barcode, String pattern) {
        return true;
    }

    private static Set<String> children(String barcode, String pattern, Set<Character> palette) {
        return palette.stream()
                .map(c -> pattern + c)
                .collect(Collectors.toSet());
    }
}
