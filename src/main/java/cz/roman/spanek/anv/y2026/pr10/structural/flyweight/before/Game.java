package cz.roman.spanek.anv.y2026.pr10.structural.flyweight.before;

public class Game {
    public static void main(String[] args) {
        Particle[] particles = new Particle[100000];

        // Vytvoříme 100 000 částic
        for (int i = 0; i < particles.length; i++) {
            // Všechny částice mají stejné barvy a sprite
            particles[i] = new Particle("Red", "Bullet");
        }

        System.out.println("Created " + particles.length + " particles without Flyweight.");
    }
}