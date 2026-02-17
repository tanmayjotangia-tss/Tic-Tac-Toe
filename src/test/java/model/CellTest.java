package model;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CellTest {
    static Cell cell;

    @BeforeAll
    static void init(){
    cell = new Cell();
    }

    @Test
    void getValue() {
        assertEquals(' ',cell.getValue());
    }

    @Test
    void setValue() {
        cell.setValue('X');
        assertEquals('X', cell.getValue());
    }
}