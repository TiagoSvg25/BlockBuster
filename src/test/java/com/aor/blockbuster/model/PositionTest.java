package com.aor.blockbuster.model;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
        n.getLeft();
        Position expected = new Position(9,10);

        Assertions.assertEquals(expected, n);
    }

    @Test
    public void PositionGetRight(){
        Position n = new Position(10,10);
        n.getLeft();
        Position expected = new Position(11,10);

        Assertions.assertEquals(expected, n);
    }

    @Test
    public void PositionGetUp(){
        Position n = new Position(10,10);
        n.getLeft();
        Position expected = new Position(10,9);

        Assertions.assertEquals(expected, n);
    }

    @Test
    public void PositionGetDown(){
        Position n = new Position(10,10);
        n.getLeft();
        Position expected = new Position(10,11);

        Assertions.assertEquals(expected, n);
    }

}
