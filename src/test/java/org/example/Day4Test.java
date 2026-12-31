package org.example;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class Day4Test {


    @Test
    void test1() throws IOException {
        String input = "o??v???y";

        Day4 day4 = new Day4();
        day4.execute();

        assertEquals(5, day4.instructions);
    }

    @Test
    void test2() throws IOException {
        String input = "??bg?v??";

        Day4 day4 = new Day4();
        day4.execute();

        assertEquals(4, day4.instructions);
    }

    @Test
    void isRepeatedSequenceCheck() {
        assertFalse(Day4.isRepeatedSequence("??bg?v??", "rg"));
        assertTrue(Day4.isRepeatedSequence("??rg????", "rg"));
        assertTrue(Day4.isRepeatedSequence("??rg?gr?", "rg"));
        assertTrue(Day4.isRepeatedSequence("??rg?r?v", "gvr"));
        assertFalse(Day4.isRepeatedSequence("??rg?r?r", "gvr"));
    }
}