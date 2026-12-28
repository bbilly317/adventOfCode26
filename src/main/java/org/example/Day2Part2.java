package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class Day2Part2 {

    static HashMap<Character, Integer> charPosMap = new HashMap<>();

    static {
        charPosMap.put('r', 0);
        charPosMap.put('o', 1);
        charPosMap.put('y', 2);
        charPosMap.put('g', 3);
        charPosMap.put('b', 4);
        charPosMap.put('v', 5);
    }

    int distance = 0;

    public void execute() throws IOException {
        char startChar = 'r';
        char nextChar;

        List<Character> chars = getInputList();
        for (char c : chars) {
            nextChar = c;
            int startPosIndex = charPosMap.get(startChar);
            int nextPosIndex = charPosMap.get(nextChar);
            if (nextChar == startChar) {
                distance = distance + 6;
            }

            if (startPosIndex < nextPosIndex) {
                distance = distance + (nextPosIndex - startPosIndex);
            }

            if (startPosIndex > nextPosIndex) {
                distance = distance + (6 - startPosIndex) + nextPosIndex;
            }

            startChar = c;
        }

        System.out.println("Total distance: " + distance);
    }

    protected List<Character> getInputList() throws IOException {
        List<String> lines = Files.readAllLines(Path.of("src/main/resources/Day2Input.txt"));
        return lines.getFirst().chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.toList());
    }

    private class CloserComparator implements Comparator {
        @Override
        public int compare(Object inputChar1, Object inputChar2) {
            char char1 = (char) inputChar1;
            char char2 = (char) inputChar2;

            if (char1 > char2) {
                return 1;
            }
            if (char1 < char2) {
                return -1;
            }
            return 0;
        }

        @Override
        public boolean equals(Object obj) {
            return false;
        }
    }
}