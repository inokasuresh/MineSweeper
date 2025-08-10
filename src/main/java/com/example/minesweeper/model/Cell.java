package com.example.minesweeper.model;

/**
 * This class represent the one cell of the Grid.
 * one cell has 3 values.
 * 1. cell has mine or not
 * 2. cell has revealed or not
 * 3. adjacent mines count
 */
public class Cell {
    private boolean mine;
    private boolean revealed;
    private int adjacentMines;

    public boolean isMine() { return mine; }
    public void setMine(boolean mine) { this.mine = mine; }
    public boolean isRevealed() { return revealed; }
    public void setRevealed(boolean revealed) { this.revealed = revealed; }
    public int getAdjacentMines() { return adjacentMines; }
    public void setAdjacentMines(int adjacentMines) { this.adjacentMines = adjacentMines; }
}
