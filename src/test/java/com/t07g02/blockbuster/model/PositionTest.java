package com.t07g02.blockbuster.model;

import com.t07g02.blockbuster.model.game.Arena;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PositionTest {
    private Position p;

    @BeforeEach
    public void setup(){
        p = new Position(10,10);
    }

    @Test
    public void PositionTestX(){
        Position n = new Position(10,10);
        Assertions.assertTrue(p.equals(n));

        n.setX(11);
        Assertions.assertFalse(p.equals(n));
    }

    @Test
    public void PositionTestY(){
        Position n = new Position(10,10);
        Assertions.assertTrue(p.equals(n));

        n.setY(12);
        Assertions.assertFalse(p.equals(n));
    }

    @Test
    public void PositionGetLeft(){
        Position n = new Position(10,10);
        Position pos = n.getLeft();
        Position expected = new Position(7,10);

        Assertions.assertEquals(expected.getX(), pos.getX());
    }

    @Test
    public void PositionGetRight(){
        Position n = new Position(10,10);
        Position pos = n.getRight();
        Position expected = new Position(13,10);

        Assertions.assertEquals(expected.getX(), pos.getX());
    }

    @Test
    public void PositionGetUp(){
        Position n = new Position(10,10);
        Position pos = n.getUp();
        Position expected = new Position(10,9);

        Assertions.assertEquals(expected, pos);
    }

    @Test
    public void PositionGetDown(){
        Position n = new Position(10,10);
        Position pos = n.getDown();
        Position expected = new Position(10,11);

        Assertions.assertEquals(expected, pos);
    }

}
