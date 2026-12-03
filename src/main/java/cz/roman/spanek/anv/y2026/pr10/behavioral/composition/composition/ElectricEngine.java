package cz.roman.spanek.anv.y2026.pr10.behavioral.composition.composition;

public class ElectricEngine implements Engine {
    @Override
    public void start() {
        System.out.println("Electric engine starting silently");
    }
}
