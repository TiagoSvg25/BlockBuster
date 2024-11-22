<<<<<<< HEAD:src/main/java/com/t07g02/blockbuster/model/game/elements/Ball.java
package com.t07g02.blockbuster.model.game.elements;
=======
package com.aor.blockbuster.model.game.elements;
>>>>>>> testing:src/main/java/com/aor/blockbuster/model/game/elements/Ball.java

public class Ball extends Element{
    private int velocity_x;
    private int velocity_y;
    public Ball(int pos_x,int pos_y){
        super(pos_x,pos_y);
        velocity_x = 0;
        velocity_y = 1;
    }

    public int getVelocity_x() {
        return velocity_x;
    }

    public int getVelocity_y() {
        return velocity_y;
    }

    public void setVelocity_x(int velocity_x) {
        this.velocity_x = velocity_x;
    }

    public void setVelocity_y(int velocity_y) {
        this.velocity_y = velocity_y;
    }

}
