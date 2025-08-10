package com.example.minesweeper.view;

import com.example.minesweeper.model.Cell;
import com.example.minesweeper.model.Grid;

import java.util.Scanner;

public class ConsoleView {
    private final Scanner scanner = new Scanner(System.in);

    public int promptGridSize() {
        System.out.println("Enter the size of the grid (e.g. 4 for a 4x4 grid): ");
        return Integer.parseInt(scanner.nextLine());
    }

    public int promptMineCount(int maxMines) {
        System.out.println("Enter the number of mines to place on the grid (maximum is " + maxMines + "): ");
        return Integer.parseInt(scanner.nextLine());
    }

    public String promptUserInput() {
        System.out.println("Select a square to reveal (e.g. A1): ");
        return scanner.nextLine();
    }

    public void displayGrid(Grid grid) {
        int size = grid.getSize();
        System.out.print("  ");
        for (int i = 1; i <= size; i++) System.out.print(i + " ");
        System.out.println();
        for (int r = 0; r < size; r++) {
            System.out.print((char) ('A' + r) + " ");
            for (int c = 0; c < size; c++) {
                Cell cell = grid.getCell(r, c);
                if (!cell.isRevealed()) System.out.print("_ ");
                else if (cell.getAdjacentMines() > 0) System.out.print(cell.getAdjacentMines() + " ");
                else System.out.print("0 ");
            }
            System.out.println();
        }
    }

    public void displayLoss(Grid grid) {
        System.out.println("Oh no, you detonated a mine! Game over.");
    }

    public void displayWin(Grid grid) {
        System.out.println("Congratulations, you have won the game!");
    }

    public boolean promptReplay() {
        System.out.println("Press any key to play again or type 'n' to exit...");
        return !scanner.nextLine().trim().equalsIgnoreCase("n");
    }
}
