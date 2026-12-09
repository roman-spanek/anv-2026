package cz.roman.spanek.anv.y2026.pr10.structural.flyweight.after;

public class ParticleType {
    private final String color;
    private final String sprite;

    public ParticleType(String color, String sprite) {
        this.color = color;
        this.sprite = sprite;
    }

    public void display(int x, int y) {
        System.out.println("Particle at (" + x + "," + y + ") with color: " + color + " and sprite: " + sprite);
    }
}