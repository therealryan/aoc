package dev.flowty.aoc.y26;

class Day04 {

    static int part1(String[] data) {
        int result = 0;
        for (String barcode : data) {
            result += minPattern(barcode).length();
        }
        return result;
    }

    static int part2(String[] data) {
        return part1(new String[]{String.join("", data)});
    }

    private static String minPattern(String barcode) {
        int patternLength = 1;

        // for increasing pattern lengths
        while (patternLength <= barcode.length()) {
            // copy the barcode into the pattern
            char[] pattern = new char[patternLength];
            for (int i = 0; i < pattern.length; i++) {
                pattern[i] = barcode.charAt(i);
            }

            // advance the pattern over the remaining barcode, letting the wildcards
            // in the pattern take the first colour they hit
            boolean matches = true;
            for (int i = 0; matches && i < barcode.length() / pattern.length + 1; i++) {
                for (int j = 0;
                     matches
                             && j < pattern.length
                             && i * pattern.length + j < barcode.length();
                     j++) {
                    char desired = barcode.charAt(i * pattern.length + j);
                    char have = pattern[j];
                    if (desired == '?') {
                        // who cares?
                    } else if (have == '?') {
                        // it was a wildcard, now we have a colour for it
                        pattern[j] = desired;
                    } else if (desired != have) {
                        // this pattern is a failure
                        matches = false;
                    } else {
                        // pattern matches! advance to the next character!
                    }
                }
            }

            if (matches) {
                // we managed to repeat the pattern over the entire barcode!
                return new String(pattern);
            } else {
                // something didn't match, increase the pattern size and try again
                patternLength++;
            }
        }

        throw new IllegalStateException(barcode);
    }
}
