package cz.roman.spanek.anv.y2026.pr10.structural.proxy.after.shared;

class SharedServiceProxy implements IService {
    private static HeavyService realService;

    @Override
    public void performTask() {
        if (realService == null) {
            System.out.println("Proxy: Tvořím HeavyService jen jednou...");
            realService = new HeavyService(); // lazy initialization
        } else {
            System.out.println("Proxy: Používám již existující HeavyService");
        }
        realService.performTask();
    }
}
