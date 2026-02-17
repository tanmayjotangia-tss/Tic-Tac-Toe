package service;

import model.GameStatus;
import model.Player;

public class TicTacToe {
    private GameService gameService;

    public void startGame(String p1Name, String p2Name) {
        Player p1 = new Player(p1Name, 'X');
        Player p2 = new Player(p2Name, 'O');
        gameService = new GameService(p1, p2);
    }

    public boolean playMove(int row, int col) {
        return gameService.makeMove(row, col);
    }

    public void displayBoard() {
        new BoardService().displayBoard(gameService.getBoard());
    }

    public String getCurrentPlayerName() {
        return gameService.getCurrentPlayer().getName();
    }

    public GameStatus getStatus() {
        return gameService.getGameStatus();
    }
}
