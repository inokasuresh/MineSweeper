package com.example.minesweeper.model;

/**
 * This class generate the grid for give size
 */
public class Grid {
    private final int size;
    private final Cell[][] cells;

    public Grid(int size) {
        this.size = size;
        this.cells = new Cell[size][size];
        for (int i = 0; i < size; i++)
            for (int j = 0; j < size; j++)
                cells[i][j] = new Cell();
    }

    public int getSize() { return size; }
    public Cell getCell(int row, int col) { return cells[row][col]; }
    public Cell[][] getCells() { return cells; }
}
