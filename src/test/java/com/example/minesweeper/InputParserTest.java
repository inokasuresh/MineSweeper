package com.example.minesweeper;

import com.example.minesweeper.util.InputParser;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InputParserTest {
    @Test
    public void testValidInput() {
        int[] coords = InputParser.parseInput("B2", 4);
        assertArrayEquals(new int[]{1, 1}, coords);
    }

    @Test
    public void testInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> InputParser.parseInput("Z9", 4));
    }
}
