package cz.roman.spanek.anv.y2026.pr10.structural.proxy.after.shared;

class HeavyService implements IService {
    public HeavyService() {
        System.out.println("HeavyService: Inicializuji zdroje...");
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
    }

    @Override
    public void performTask() {
        System.out.println("HeavyService: Provádím úkol!");
    }
}