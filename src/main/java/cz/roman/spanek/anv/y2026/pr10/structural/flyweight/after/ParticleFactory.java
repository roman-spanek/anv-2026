package cz.roman.spanek.anv.y2026.pr10.structural.flyweight.after;

import java.util.HashMap;
import java.util.Map;

public class ParticleFactory {
    private static final Map<String, ParticleType> particleTypes = new HashMap<>();

    public static ParticleType getParticleType(String color, String sprite) {
        String key = color + "_" + sprite;
        particleTypes.putIfAbsent(key, new ParticleType(color, sprite));
        return particleTypes.get(key);
    }
}
