package cz.roman.spanek.anv.y2026.pr10.structural.proxy.after;

class ServiceProxy implements IService {
    private HeavyService2 realService;

    @Override
    public void performTask() {
        if (realService == null) {
            System.out.println("Proxy: Tvořím HeavyService2 až nyní...");
            realService = new HeavyService2(); // lazy initialization
        }
        realService.performTask();
    }
}