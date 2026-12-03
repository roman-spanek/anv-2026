package cz.roman.spanek.anv.y2026.pr10.behavioral.composition.composition;

public class Vehicle {
    // možnost měnit motor dynamicky
    private Engine engine;

    public Vehicle(Engine engine) {
        this.engine = engine;
    }

    public void start() {
        engine.start();
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

}

