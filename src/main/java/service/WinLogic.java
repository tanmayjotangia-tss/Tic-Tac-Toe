package service;

import model.Board;

import java.util.stream.IntStream;

public class WinLogic {

    public static boolean rowWin(Board board, char symbol){
        return IntStream.range(0, 3)
                .anyMatch(i ->
                        IntStream.range(0, 3)
                                .allMatch(j -> board.getBoard()[i][j].getValue() == symbol)
                );
    }

    public static boolean colWin(Board board,char symbol){
        return IntStream.range(0,3)
                .anyMatch(i ->
                        IntStream.range(0,3)
                                .allMatch(j -> board.getBoard()[j][i].getValue() == symbol)
                );
    }

    public static boolean primeDiagonalWin(Board board,char symbol){
        return IntStream.range(0,3)
                .allMatch(i -> board.getBoard()[i][i].getValue() == symbol);
    }

    public static boolean antiDiagonalWin(Board board, char symbol){
        return IntStream.range(0,3)
                .allMatch(i -> board.getBoard()[i][2-i].getValue() == symbol);
    }

    public static boolean checkWin(Board board, char symbol) {
        return rowWin(board,symbol) || colWin(board,symbol) || primeDiagonalWin(board,symbol) || antiDiagonalWin(board,symbol);
    }
}
