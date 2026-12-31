package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day3Part2 {

    int noOfSquares = 0;

    public void execute() throws IOException {
        System.out.println();
        List<List<String>> inputGrid = getInput("src/main/resources/Day3Input.txt");

        int xSize = inputGrid.get(0).size();
        int ySize = inputGrid.size();
        for ( int x = 0; x < ySize; x++ ) {
            for ( int y = 0; y < xSize; y++ ) {
                if ( inputGrid.get(y).get(x).equals("#")) {
                    int maxSquarePossible = Math.min( xSize - x, ySize - y );
                    for (int z = 1; z < maxSquarePossible; z++) {
                        if ( inputGrid.get(y).get(x + z).equals("#") &&
                                inputGrid.get(y + z).get(x).equals("#") &&
                                inputGrid.get(y + z).get(x + z).equals("#") ){
                            noOfSquares++;
                        }
                    }
                }
            }
        }
    }

    protected List<List<String>> getInput(String path) throws IOException {
        List<List<String>> inputLines = new ArrayList<>();
        List<String> lines = Files.readAllLines(Path.of(path));

        for (String line : lines) {
            inputLines.add(Arrays.asList(line.split("")));
        }
        return inputLines;
    }

}
