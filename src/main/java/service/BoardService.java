package service;

import model.Board;

import java.util.Arrays;

public class BoardService {
    public boolean placeMark(Board board, int row, int col, char symbol) {
        if(row < 0 || row >= 3 || col < 0 || col >= 3) {
            return false;
        }

        if(board.getBoard()[row][col].getValue() != ' '){
            return false;
        }

        board.getBoard()[row][col].setValue(symbol);
        return true;
    }

    public boolean isBoardFull(Board board) {
        return Arrays.stream(board.getBoard())
                .flatMap(Arrays::stream)
                .noneMatch(cell -> cell.getValue() == ' ');
    }

    public void displayBoard(Board board) {
        System.out.println("-------------");

        Arrays.stream(board.getBoard()).forEach(row -> {
            System.out.print("| ");
            Arrays.stream(row)
                    .forEach(cell -> System.out.print(cell.getValue() + " | "));
            System.out.println();
            System.out.println("-------------");
        });
    }
}
