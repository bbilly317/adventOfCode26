package org.example;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day3Test {

    @Test
    void assertNumberOfSquaresTest() throws IOException {
        Day3Mock day3 = new Day3Mock();
        day3.inputPath = "src/test/resources/Day3TestInput1.txt";
        day3.execute();

        assertEquals(5, day3.noOfSquares);
    }

    class Day3Mock extends Day3{

        String inputPath;
        @Override
        protected List<List<String>> getInput(String path) throws IOException {
            List<List<String>> inputLines = new ArrayList<>();
            List<String> lines = Files.readAllLines(Path.of(inputPath));

            for (String line : lines) {
                inputLines.add(Arrays.asList(line.split("")));
            }
            return inputLines;
        }
    }

}