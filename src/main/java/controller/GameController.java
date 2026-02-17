package controller;

import model.GameStatus;
import service.TicTacToe;
import util.InputUtil;

public class GameController {

    private static TicTacToe ticTacToe = new TicTacToe();

    public static void start() {
        String p1 = InputUtil.readString("Enter Player 1 Name: ");

        String p2 = InputUtil.readString("Enter Player 2 Name: ");
        while(true){
            ticTacToe.startGame(p1, p2);

            while (ticTacToe.getStatus() == GameStatus.IN_PROGRESS) {

                ticTacToe.displayBoard();
                System.out.println(ticTacToe.getCurrentPlayerName() + "'s turn");

                int row = InputUtil.readInt("Enter Row(0-2): ");
                int col = InputUtil.readInt("Enter Col(0-2): ");

                if (!ticTacToe.playMove(row, col))
                    System.out.println("Invalid move! Try again.");
            }

            ticTacToe.displayBoard();

            if (ticTacToe.getStatus() == GameStatus.WIN)
                System.out.println("Winner: " + ticTacToe.getCurrentPlayerName());
            else
                System.out.println("Game Draw!");

            if(!InputUtil.confirmAction("Do you want to play next game ? ")){
                return;
            }
        }
    }
}
