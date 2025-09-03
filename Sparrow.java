package oop.lsp;

public class Sparrow implements Flyable {
    @Override
    public void move() {
        System.out.println("Sparrow hops on the branch.");
    }

    @Override
    public void fly() {
        System.out.println("Sparrow flies in the sky.");
    }

    // LSP - sparrow can move and fly
}
