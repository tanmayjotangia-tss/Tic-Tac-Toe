package model;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {
    static private Player player;

    @BeforeAll
    static void init(){
        player = new Player("Tanmay",'X');
    }

    @Test
    void getName() {
        assertEquals("Tanmay", player.getName());
    }

    @Test
    void getSymbol() {
        assertEquals('X', player.getSymbol());
    }
}