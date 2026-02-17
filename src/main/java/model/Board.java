package model;

public class Board {
    private Cell[][] board;

    public Board(){
        board = new Cell[3][3];
        intializeBoard();
    }

    private void intializeBoard(){
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                board[i][j] = new Cell();
            }
        }
    }

    public Cell[][] getBoard() {
        return board;
    }
}