package cz.roman.spanek.anv.y2026.pr10.structural.flyweight.memory.demo;

public class FlyweightMemoryDemo {
    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();

        System.out.println("=== WITHOUT FLYWEIGHT ===");
        System.out.println("Free memory: " + runtime.freeMemory() / 1024 + " KB");

        // Simulace 100 000 částic bez Flyweight
        Particle[] particles = new Particle[100_000];
        for (int i = 0; i < particles.length; i++) {
            particles[i] = new Particle("bullet", "red", "bullet.png");
        }

        System.out.println("After allocation:");
        System.out.println("Free memory: " + runtime.freeMemory() / 1024 + " KB");


        System.out.println("\n=== WITH FLYWEIGHT ===");
        ParticleFactory factory = new ParticleFactory();
        System.out.println("Free memory: " + runtime.freeMemory() / 1024 + " KB");

        class ParticleContext {
            int x, y;
            ParticleFlyweight flyweight;

            ParticleContext(int x, int y, ParticleFlyweight flyweight) {
                this.x = x;
                this.y = y;
                this.flyweight = flyweight;
            }
        }

        ParticleContext[] particleContexts = new ParticleContext[100_000];
        for (int i = 0; i < particleContexts.length; i++) {
            ParticleFlyweight fly = factory.getFlyweight("bullet", "red", "bullet.png");
            particleContexts[i] = new ParticleContext(i, i, fly);
        }

        System.out.println("After allocation:");
        System.out.println("Free memory: " + runtime.freeMemory() / 1024 + " KB");

        particleContexts = null;
        System.gc();

        System.out.println("After GC:");
        System.out.println("Free memory: " + runtime.freeMemory() / 1024 + " KB");
    }
}