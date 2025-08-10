package com.example.minesweeper.service;

import com.example.minesweeper.model.Cell;
import com.example.minesweeper.model.Grid;
import com.example.minesweeper.util.InputParser;
import com.example.minesweeper.view.ConsoleView;

import java.util.*;

public class GameService {
    public final ConsoleView view;
    public Grid grid;
    public int totalMines;

    public GameService(ConsoleView view) {
        this.view = view;
    }

    /**
     * Setup game board for given grid size,
     * place mines and add adjacency counts.
     */
    public void setupGame() {
        int size = view.promptGridSize();
        int maxMines = (int) (size * size * 0.35);
        totalMines = view.promptMineCount(maxMines);
        grid = new Grid(size);
        placeMines(grid, totalMines);
        calculateAdjacency(grid);
    }

    public void playGame() {
        while (true) {
            view.displayGrid(grid);
            String input = view.promptUserInput();
            int[] coords = InputParser.parseInput(input, grid.getSize());
            int row = coords[0], col = coords[1];

            Cell cell = grid.getCell(row, col);
            // if user selected cell contained mine, display game over.
            if (cell.isMine()) {
                view.displayLoss(grid);
                return;
            }
            reveal(row, col, grid);
            // Check user has won the game.
            if (checkWin()) {
                view.displayWin(grid);
                return;
            }
        }
    }


    /**
     * Randomly pick cell given Grid and place mine in that cell.
     * @param grid
     * @param totalMines number of mines to place in the Grid
     */
    public void placeMines(Grid grid, int totalMines) {
        Random random = new Random();
        int placed = 0;
        int size = grid.getSize();
        while (placed < totalMines) {
            int row = random.nextInt(size);
            int col = random.nextInt(size);
            Cell cell = grid.getCell(row, col);
            if (!cell.isMine()) {
                cell.setMine(true);
                placed++;
            }
        }
    }

    /**
     * Add Adjacency for each cell based on the mine placed in the Grid.
     * @param grid
     */
    public void calculateAdjacency(Grid grid) {
        int size = grid.getSize();
        // Select row
        for (int r = 0; r < size; r++) {
            // Select column
            for (int c = 0; c < size; c++) {
                // if selected cell does not contain mine,
                // start calculate Adjacent Mines count.
                if (!grid.getCell(r, c).isMine()) {
                    int count = 0;
                    // This loop select previous, current and next row
                    for (int dr = -1; dr <= 1; dr++) {
                        // This loop select previous, current and next column
                        for (int dc = -1; dc <= 1; dc++) {
                            // if selected cell based on previous,
                            // current and next row and column has mine,
                            // increase the Adjacent Mines count.
                            if (isMineAt(r + dr, c + dc)) count++;
                        }
                    }

                    // Once Adjacent Mines count finalized,
                    // assign that value to selected Cell (based on selected row and column).
                    grid.getCell(r, c).setAdjacentMines(count);
                }
            }
        }
    }

    /**
     * Check selected cell has mine or not
     * @param row
     * @param col
     * @return
     */
    public boolean isMineAt(int row, int col) {
        if (row < 0 || row >= grid.getSize() || col < 0 || col >= grid.getSize()) return false;
        return grid.getCell(row, col).isMine();
    }


    /**
     * Reveal the given cell contain
     * @param row
     * @param col
     * @param grid
     */
    public void reveal(int row, int col, Grid grid) {
        if (row < 0 || col < 0 || row >= grid.getSize() || col >= grid.getSize()) return;
        Cell cell = grid.getCell(row, col);
        if (cell.isRevealed() || cell.isMine()) return;
        cell.setRevealed(true);
        // if cell value is 0, reveal nearest cells value except mines.
        if (cell.getAdjacentMines() == 0) {
            for (int dr = -1; dr <= 1; dr++)
                for (int dc = -1; dc <= 1; dc++)
                    if (dr != 0 || dc != 0)
                        reveal(row + dr, col + dc, grid);
        }
    }

    /**
     *  Check all the cell revealed except mine placed cells.
     * @return boolean value to identify win.
     */
    public boolean checkWin() {
        int size = grid.getSize();
        for (int r = 0; r < size; r++)
            for (int c = 0; c < size; c++) {
                Cell cell = grid.getCell(r, c);
                if (!cell.isMine() && !cell.isRevealed())
                    return false;
            }
        return true;
    }
}
