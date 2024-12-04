package com.t07g02.blockbuster.model.game.elements;


public class Ball extends Element {
    private int velocity_x;
    private int velocity_y;
    private double velocity_mod;
    public Ball(int pos_x,int pos_y){
        super(pos_x,pos_y);
        velocity_x = 1;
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
        updateVelocity_mod();
    }

    public void setVelocity_y(int velocity_y) {
        this.velocity_y = velocity_y;
        updateVelocity_mod();
    }

    public double getVelocity_mod() {
        return velocity_mod;
    }

    public void updateVelocity_mod() {
        this.velocity_mod = Math.sqrt(Math.pow(velocity_x, 2) + Math.pow(velocity_y, 2));;
    }
}
