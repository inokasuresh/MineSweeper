package com.example.minesweeper.util;

public class InputParser {

    /**
     * Validate user selected row and column
     * @param input
     * @param gridSize
     * @return
     */
    public static int[] parseInput(String input, int gridSize) {
        input = input.trim().toUpperCase();
        if (input.length() < 2)
            throw new IllegalArgumentException("Invalid input");
        char rowChar = input.charAt(0);
        int col = Integer.parseInt(input.substring(1)) - 1;
        int row = rowChar - 'A';
        if (row < 0 || row >= gridSize || col < 0 || col >= gridSize)
            throw new IllegalArgumentException("Input out of bounds");
        return new int[]{row, col};
    }
}
