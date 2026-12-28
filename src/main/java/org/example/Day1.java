package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class Day1 {
    void execute() throws IOException {
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> numbers = getInputList();

        for (Integer number : numbers) {
            map.computeIfAbsent(number, key -> 1);
            map.computeIfPresent(number, (key, count) -> count + 1);
        }

        LinkedHashMap<Integer, Integer> sortedCounts = map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())) // removed Comparator.reverseOrder() for part 2
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
        for(Map.Entry<Integer, Integer> entry : sortedCounts.entrySet()){
            System.out.println( entry.getKey() + " : " + entry.getValue() );
        }
        System.out.println("Top 3 values multipled together total: " + multipleTopThreeValues(sortedCounts));
    }

    private static Integer multipleTopThreeValues(LinkedHashMap<Integer, Integer> sortedCounts) {

        int count = 0;
        int total = 0;
        for (Map.Entry<Integer, Integer> entry : sortedCounts.entrySet()) {
            total = total == 0 ? total + entry.getKey() : total * entry.getKey();
            count++;
            if (count == 3) {
                return total;
            }
        }
        return -1;
    }


    private static List<Integer> getInputList() throws IOException {
        List<String> lines = Files.readAllLines(Path.of("src/main/resources/Day1Input.txt"));
        return lines.stream().map(Integer::parseInt).toList();
    }

    private static Integer incrementValue(Integer integer) {
        return integer + 1;
    }
}
