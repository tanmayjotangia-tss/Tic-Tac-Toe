package service;

import model.Board;
import model.GameStatus;
import model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameServiceTest {

    private GameService gameService;
    private Player player1;
    private Player player2;

    @BeforeEach
    void init() {
        player1 = new Player("P1", 'X');
        player2 = new Player("P2", 'O');
        gameService = new GameService(player1, player2);
    }

    @Test
    void testNormalMove_PlayerSwitches() {
        Player startingPlayer = gameService.getCurrentPlayer();

        boolean result = gameService.makeMove(0, 0);

        assertTrue(result);
        assertNotEquals(startingPlayer, gameService.getCurrentPlayer());
        assertEquals(GameStatus.IN_PROGRESS, gameService.getGameStatus());
    }

    @Test
    void testPlayerWins_Row() {
        // Simulate moves leading to a win
        gameService.makeMove(0, 0);  // X
        gameService.makeMove(1, 0);  // O
        gameService.makeMove(0, 1);  // X
        gameService.makeMove(1, 1);  // O
        boolean result = gameService.makeMove(0, 2);  // X

        assertTrue(result);
        assertEquals(GameStatus.WIN, gameService.getGameStatus());
        assertEquals(player1, gameService.getCurrentPlayer());
    }

    @Test
    void testPlayerWins_Column() {
        // Simulate moves
        gameService.makeMove(0, 0); // X
        gameService.makeMove(0, 1); // O
        gameService.makeMove(1, 0); // X
        gameService.makeMove(1, 1); // O
        gameService.makeMove(2, 2); // X
        boolean result = gameService.makeMove(2, 1); // O

        assertTrue(result);
        assertEquals(GameStatus.WIN, gameService.getGameStatus());
        assertEquals(player2, gameService.getCurrentPlayer());
    }

    @Test
    void testDrawScenario() {
        // Fill board to reach draw
        gameService.makeMove(0,0); // X
        gameService.makeMove(0,1); // O
        gameService.makeMove(0,2); // X
        gameService.makeMove(1,1); // O
        gameService.makeMove(1,0); // X
        gameService.makeMove(1,2); // O
        gameService.makeMove(2,1); // X
        gameService.makeMove(2,0); // O
        boolean result = gameService.makeMove(2,2); // X

        assertTrue(result);
        assertEquals(GameStatus.DRAW, gameService.getGameStatus());
    }

    @Test
    void testInvalidMove_CellOccupied() {
        boolean firstMove = gameService.makeMove(0,0);
        boolean secondMove = gameService.makeMove(0,0);

        assertTrue(firstMove);
        assertFalse(secondMove);
        assertEquals(GameStatus.IN_PROGRESS, gameService.getGameStatus());
    }

    @Test
    void testPlayerWins_Diagonal() {
        gameService.makeMove(0,0); // X
        gameService.makeMove(0,1); // O
        gameService.makeMove(1,1); // X
        gameService.makeMove(0,2); // 0
        boolean result = gameService.makeMove(2,2); // X

        assertTrue(result);
        assertEquals(GameStatus.WIN, gameService.getGameStatus());
        assertEquals(player1, gameService.getCurrentPlayer());
    }

    @Test
    void testPlayerWins_AntiDiagonal() {
        gameService.makeMove(0,2); // X
        gameService.makeMove(0,0); // O
        gameService.makeMove(1,1); // X
        gameService.makeMove(1,0); // O
        boolean result = gameService.makeMove(2,0); // X

        assertTrue(result);
        assertEquals(GameStatus.WIN, gameService.getGameStatus());
        assertEquals(player1, gameService.getCurrentPlayer());
    }

}
