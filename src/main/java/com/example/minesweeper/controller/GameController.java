package com.example.minesweeper.controller;

import com.example.minesweeper.service.GameService;
import com.example.minesweeper.view.ConsoleView;

public class GameController {
    private final ConsoleView view = new ConsoleView();
    private final GameService service = new GameService(view);

    public void start() {
        boolean playAgain;
        do {
            service.setupGame();
            service.playGame();
            playAgain = view.promptReplay();
        } while (playAgain);
    }
}
