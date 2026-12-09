package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        MoveblePoint move1 =new MoveblePoint(50,60,3,6);
        System.out.println("x " +move1.getX());
        System.out.println("y " +move1.getY());
        System.out.println("xSpeed " +move1.getxSpeed());
        System.out.println("ySpeed " +move1.getySPeed());
        move1.moveUp();
        move1.moveDown();
        move1.moveLeft();
        move1.moveRight();
        move1.moveRight();
        System.out.println("x " +move1.getX());
        System.out.println("y " +move1.getY());
        System.out.println("xSpeed " +move1.getxSpeed());
        System.out.println("ySpeed " +move1.getySPeed());

    }
}
