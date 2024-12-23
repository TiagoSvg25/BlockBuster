package com.t07g02.blockbuster.model.game.elements;
import com.t07g02.blockbuster.model.Position;

public class Element {
    private Position position;

    public Element(int x, int y) {
        this.position = new Position(x, y);
    }

    public Position getPosition() {
        return this.position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }
    public void setPosition(int x, int y){this.position = new Position(x,y);}


}
