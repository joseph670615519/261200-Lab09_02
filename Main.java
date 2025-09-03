package oop.lsp;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Moveable> moveableBirds = new ArrayList<>();
        moveableBirds.add(new Penguin());
        moveableBirds.add(new Ostrich());
        moveableBirds.add(new Sparrow());
        moveableBirds.add(new Eagle());

        for (Moveable bird : moveableBirds) {
            bird.move(); // All birds can move (polymorphism)
        }

        ArrayList<Flyable> flyingBirds = new ArrayList<>();
        flyingBirds.add(new Sparrow());
        flyingBirds.add(new Eagle());

        for (Flyable bird : flyingBirds) {
            bird.fly();  // Only flying birds
            bird.move(); // birds can still move
        }


    }
}
