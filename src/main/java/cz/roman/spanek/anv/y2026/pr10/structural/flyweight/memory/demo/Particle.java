package cz.roman.spanek.anv.y2026.pr10.structural.flyweight.memory.demo;

import java.util.*;

public class Particle {
    private String type;
    private String color;
    private String sprite;

    public Particle(String type, String color, String sprite) {
        this.type = type;
        this.color = color;
        this.sprite = sprite;
    }
}