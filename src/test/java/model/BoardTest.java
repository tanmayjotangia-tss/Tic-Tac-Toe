package model;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    private static Board board;

    @BeforeAll
    static void init(){
        board = new Board();
    }

    @Test
    void boardIsInitialized() {
        assertNotNull(board);
    }

    @Test
    void getBoard() {
        assertNotNull(board.getBoard());
    }
}