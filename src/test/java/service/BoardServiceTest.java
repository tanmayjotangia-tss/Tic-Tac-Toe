package service;

import model.Board;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardServiceTest {
    private BoardService boardService;
    private Board board;

    @BeforeEach
     void init(){
        boardService = new BoardService();
        board = new Board();
    }

    @Test
    void testCanNotPlaceMarkOutOfBoundary() {
        assertFalse(boardService.placeMark(board,6,10,'X'));
    }

    @Test
    void testCanNotPlaceMarkAtSamePlace(){
        boardService.placeMark(board,0,0,'X');
        assertFalse(boardService.placeMark(board,0,0,'X'));
    }

    @Test
    void testBoardNotFullInitially() {
        assertFalse(boardService.isBoardFull(board));
    }

    @Test
    void testBoardNotFullinBetween(){
        board.getBoard()[0][0].setValue('X');
        board.getBoard()[0][1].setValue('O');
        board.getBoard()[1][0].setValue('X');
        assertFalse(boardService.isBoardFull(board));
    }

    @Test
    void testBoardFullAtEnd(){
        char symbol = 'X';
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board.getBoard()[i][j].setValue(symbol);
                symbol = (symbol == 'X') ? 'O' : 'X';
            }
        }
        assertTrue(boardService.isBoardFull(board));
    }
}