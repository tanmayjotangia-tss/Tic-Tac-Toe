package service;

import model.Board;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WinLogicTest {
    private Board board1;
    private Board board2;
    private Board board3;

    @BeforeEach
     void init(){
        board1 = new Board();
        board2 = new Board();
        board3 = new Board();
    }

    @Test
    void checkWinByRowX() {
        board1.getBoard()[0][0].setValue('X');
        board1.getBoard()[0][1].setValue('X');
        board1.getBoard()[0][2].setValue('X');
        assertTrue(WinLogic.rowWin(board1,'X'));
        board2.getBoard()[1][0].setValue('X');
        board2.getBoard()[1][1].setValue('X');
        board2.getBoard()[1][2].setValue('X');
        assertTrue(WinLogic.rowWin(board2,'X'));
        board3.getBoard()[2][0].setValue('X');
        board3.getBoard()[2][1].setValue('X');
        board3.getBoard()[2][2].setValue('X');
        assertTrue(WinLogic.rowWin(board3,'X'));
    }

    @Test
    void checkWinByRowO() {
        board1.getBoard()[0][0].setValue('O');
        board1.getBoard()[0][1].setValue('O');
        board1.getBoard()[0][2].setValue('O');
        assertTrue(WinLogic.rowWin(board1,'O'));
        board2.getBoard()[1][0].setValue('O');
        board2.getBoard()[1][1].setValue('O');
        board2.getBoard()[1][2].setValue('O');
        assertTrue(WinLogic.rowWin(board2,'O'));
        board3.getBoard()[2][0].setValue('O');
        board3.getBoard()[2][1].setValue('O');
        board3.getBoard()[2][2].setValue('O');
        assertTrue(WinLogic.rowWin(board3,'O'));
    }

    @Test
    void checkWinByColX(){
        board1.getBoard()[0][0].setValue('X');
        board1.getBoard()[1][0].setValue('X');
        board1.getBoard()[2][0].setValue('X');
        assertTrue(WinLogic.colWin(board1,'X'));
        board2.getBoard()[0][1].setValue('X');
        board2.getBoard()[1][1].setValue('X');
        board2.getBoard()[2][1].setValue('X');
        assertTrue(WinLogic.colWin(board2,'X'));
        board3.getBoard()[0][2].setValue('X');
        board3.getBoard()[1][2].setValue('X');
        board3.getBoard()[2][2].setValue('X');
        assertTrue(WinLogic.colWin(board3,'X'));
    }

    @Test
    void checkWinByColO(){
        board1.getBoard()[0][0].setValue('O');
        board1.getBoard()[1][0].setValue('O');
        board1.getBoard()[2][0].setValue('O');
        assertTrue(WinLogic.colWin(board1,'O'));
        board2.getBoard()[0][1].setValue('O');
        board2.getBoard()[1][1].setValue('O');
        board2.getBoard()[2][1].setValue('O');
        assertTrue(WinLogic.colWin(board2,'O'));
        board3.getBoard()[0][2].setValue('O');
        board3.getBoard()[1][2].setValue('O');
        board3.getBoard()[2][2].setValue('O');
        assertTrue(WinLogic.colWin(board3,'O'));
    }

    @Test
    void checkWinByPrimeDiagonalX(){
        board1.getBoard()[0][0].setValue('X');
        board1.getBoard()[1][1].setValue('X');
        board1.getBoard()[2][2].setValue('X');
        assertTrue(WinLogic.primeDiagonalWin(board1,'X'));
    }

    @Test
    void checkWinByPrimeDiagonalO(){
        board1.getBoard()[0][0].setValue('O');
        board1.getBoard()[1][1].setValue('O');
        board1.getBoard()[2][2].setValue('O');
        assertTrue(WinLogic.primeDiagonalWin(board1,'O'));
    }

    @Test
    void checkWinByAntiDiagonalX(){
        board1.getBoard()[0][2].setValue('X');
        board1.getBoard()[1][1].setValue('X');
        board1.getBoard()[2][0].setValue('X');
        assertTrue(WinLogic.antiDiagonalWin(board1,'X'));
    }

    @Test
    void checkWinByAntiDiagonalO(){
        board1.getBoard()[0][2].setValue('O');
        board1.getBoard()[1][1].setValue('O');
        board1.getBoard()[2][0].setValue('O');
        assertTrue(WinLogic.antiDiagonalWin(board1,'O'));
    }
}