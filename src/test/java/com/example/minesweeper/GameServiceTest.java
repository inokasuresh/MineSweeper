package com.example.minesweeper;

import com.example.minesweeper.model.Grid;
import com.example.minesweeper.service.GameService;
import com.example.minesweeper.view.ConsoleView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GameServiceTest {
    private ConsoleView viewMock;
    GameService gameService;

    @BeforeEach
    void setUp() {
        viewMock = mock(ConsoleView.class);
        gameService = new GameService(viewMock);
    }

    @Test
    void testSetupGame() {
        when(viewMock.promptGridSize()).thenReturn(5);
        when(viewMock.promptMineCount(anyInt())).thenReturn(5);

        gameService.setupGame();

        Grid grid = gameService.grid;
        assertNotNull(grid);
        assertEquals(5, grid.getSize());
    }

    @Test
    void testCalculateAdjacency() {
        Grid grid = new Grid(3);
        grid.getCell(1, 1).setMine(true);

        gameService.grid = grid;

        gameService.calculateAdjacency(grid);

        assertEquals(1, grid.getCell(0, 0).getAdjacentMines());
        assertEquals(1, grid.getCell(2, 2).getAdjacentMines());
    }

    @Test
    void testRevealNonMineCell() {
        Grid grid = new Grid(3);
        gameService.reveal(1, 1, grid);

        assertTrue(grid.getCell(1, 1).isRevealed());
    }

    @Test
    void testRevealMineCell() {
        Grid grid = new Grid(3);
        grid.getCell(1, 1).setMine(true);
        gameService.reveal(1, 1, grid);

        assertFalse(grid.getCell(1, 1).isRevealed()); // Should remain unrevealed since game would end
    }

}