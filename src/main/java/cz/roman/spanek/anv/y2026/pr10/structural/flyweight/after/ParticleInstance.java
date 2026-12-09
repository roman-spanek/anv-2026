package cz.roman.spanek.anv.y2026.pr10.structural.flyweight.after;

public class ParticleInstance {
    private int x, y;
    private ParticleType type;

    public ParticleInstance(int x, int y, ParticleType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public void display() {
        type.display(x, y);
    }
}