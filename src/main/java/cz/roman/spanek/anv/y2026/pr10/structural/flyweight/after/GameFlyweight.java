package cz.roman.spanek.anv.y2026.pr10.structural.flyweight.after;

public class GameFlyweight {
    public static void main(String[] args) {
        ParticleInstance[] particles = new ParticleInstance[100000];

        for (int i = 0; i < particles.length; i++) {
            // Sdílíme typ částice přes Flyweight
            ParticleType type = ParticleFactory.getParticleType("Red", "Bullet");
            particles[i] = new ParticleInstance(i, i, type);
        }

        System.out.println("Created " + particles.length + " particles using Flyweight.");
    }
}



/*
Výhoda Flyweightu

Barva a sprite (ParticleType) jsou sdílené mezi všemi částicemi stejného typu.
Extrinsic state (souřadnice x, y) je jediný unikátní stav pro každou částici.
Paměťová spotřeba se výrazně snižuje při velkém počtu částic
*/