package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class Day2Test {

    String inputString;

    @ParameterizedTest
    @CsvSource({"vrvbvg,33", "rvvvbg,33", "groovyyoyo,55", "roygbvroygbvroygbv,103"})
    void testDay2(String input, String distance) throws IOException {
        inputString = input;

        MyDay2 day2 = new MyDay2();
        day2.execute();
        assert (Integer.parseInt(distance) == day2.distance);
    }

    class MyDay2 extends Day2Part2 {
        @Override
        protected List<Character> getInputList() throws IOException {
            return inputString.chars()
                    .mapToObj(c -> (char) c)
                    .collect(Collectors.toList());
        }
    }
}
