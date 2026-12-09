package org.example;

public class MoveblePoint implements Movable{
    private int x;
   private int y;
   private int xSpeed;
   private int ySPeed;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getxSpeed() {
        return xSpeed;
    }

    public void setxSpeed(int xSpeed) {
        this.xSpeed = xSpeed;
    }

    public int getySPeed() {
        return ySPeed;
    }

    public void setySPeed(int ySPeed) {
        this.ySPeed = ySPeed;
    }

    public MoveblePoint(int x, int y, int xSpeed, int ySPeed) {
        this.x = x;
        this.y = y;
        this.xSpeed = xSpeed;
        this.ySPeed = ySPeed;
    }

    @Override
    public void moveUp() {
        y += ySPeed;

    }

    @Override
    public void moveDown() {
    y-=ySPeed;
    }

    @Override
    public void moveLeft() {
     x-=xSpeed;
    }

    @Override
    public void moveRight() {
        x+=xSpeed;

    }

}
