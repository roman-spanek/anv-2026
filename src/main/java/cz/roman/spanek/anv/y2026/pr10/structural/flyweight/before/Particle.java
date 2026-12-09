package cz.roman.spanek.anv.y2026.pr10.structural.flyweight.before;

public class Particle {
    private String color;
    private String sprite;

    public Particle(String color, String sprite) {
        this.color = color;
        this.sprite = sprite;
    }

    public void display() {
        System.out.println("Particle with color: " + color + " and sprite: " + sprite);
    }
}
