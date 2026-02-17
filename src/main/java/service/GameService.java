package service;

import model.Board;
import model.GameStatus;
import model.Player;

public class GameService {
    private Board board;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private GameStatus gameStatus;
    private BoardService boardService;

    public GameService( Player player1, Player player2) {
        this.board = new Board();
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
        this.gameStatus = GameStatus.IN_PROGRESS;
        this.boardService = new BoardService();
    }

    public boolean makeMove(int row, int col) {
        if(!boardService.placeMark(board,row,col, currentPlayer.getSymbol()))
            return false;

        if(WinLogic.checkWin(board,currentPlayer.getSymbol()))
            gameStatus = GameStatus.WIN;

        else if (boardService.isBoardFull(board)) {
            gameStatus = GameStatus.DRAW;
        }else{
            currentPlayer = currentPlayer == player1 ? player2 : player1;
        }
        return true;
    }

    public Board getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }
}
