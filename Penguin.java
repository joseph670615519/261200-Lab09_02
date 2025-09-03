package oop.lsp;

public class Penguin implements Moveable {
    @Override
    public void move() {
        System.out.println("Penguin waddles on land.");
    }

    // penguin doesn't implement Flyable since it can't fly
}
