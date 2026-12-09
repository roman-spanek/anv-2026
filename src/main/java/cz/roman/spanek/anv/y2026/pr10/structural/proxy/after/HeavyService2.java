package cz.roman.spanek.anv.y2026.pr10.structural.proxy.after;

class HeavyService2 implements IService {
    public HeavyService2() {
        System.out.println("HeavyService2: Inicializuji zdroje...");
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
    }

    @Override
    public void performTask() {
        System.out.println("HeavyService2: Provádím úkol!");
    }
}