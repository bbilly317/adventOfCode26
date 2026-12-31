package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day4Part2 {

    int instructions;

    static String[] colours = new String[]{"r", "o", "y", "g", "b", "v"};

    void execute() throws IOException {
        List<String> inputLines = Files.readAllLines(Path.of("src/main/resources/Day4Input.txt"));
        StringBuilder builder = new StringBuilder();
        for( String inputLine : inputLines) {
            builder.append(inputLine);
        }

            List<String> combinations = generateCombinations(builder.toString());
            int smallestSequence = 999999999;
            for (String combination : combinations) {
                for (int i = combination.length(); i > 0; i--) {
                    if (isRepeatedSequence(builder.toString(), combination.substring(0, i))) {
                        smallestSequence = Math.min(i, smallestSequence);
                    }
                }
            }
            if(smallestSequence > 8){
                throw new RuntimeException("sequenceTooLarge");
            }
            instructions += smallestSequence;
    }

    static boolean isRepeatedSequence(String input, String potentialSequence) {
        String[] inputArray = input.split("");
        String[] sequenceArray = potentialSequence.split("");

        int sequenceIndex;
        for (int i = 0; i < input.length(); i++) {
            sequenceIndex = i > sequenceArray.length - 1 ? i % sequenceArray.length : i;
            if (!(inputArray[i].equals(sequenceArray[sequenceIndex]) || inputArray[i].equals("?"))) {
                return false;
            }
        }

        return true;
    }

    public static List<String> generateCombinations(String input) {
        List<String> combinations = new ArrayList<>();
        generateCombinations(input, 0, new StringBuilder(), combinations);
        return combinations;
    }

    static void generateCombinations(String input, int index, StringBuilder current, List<String> combinations) {
        if (index == input.length()) {
            combinations.add(current.toString());
            return;
        }

        if (input.charAt(index) == '?') {
            for (String colour : colours) {
                current.append(colour);
                generateCombinations(input, index + 1, current, combinations);
                current.deleteCharAt(current.length() - 1);
            }
        } else {
            current.append(input.charAt(index));
            generateCombinations(input, index + 1, current, combinations);
            current.deleteCharAt(current.length() - 1);
        }
    }
}
