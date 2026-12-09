package cz.roman.spanek.anv.y2026.pr10.structural.proxy.after.shared;

public class MainSharedProxy {
    public static void main(String[] args) {
        System.out.println("Klient 1 začíná...");
        IService service1 = new SharedServiceProxy();
        service1.performTask();

        System.out.println("Klient 2 začíná...");
        IService service2 = new SharedServiceProxy();
        service2.performTask();

        System.out.println("Klient 3 začíná...");
        IService service3 = new SharedServiceProxy();
        service3.performTask();
    }
}


/*
Výhody této verze Proxy

Lazy Initialization – těžký objekt se vytvoří až při prvním požadavku.
Sdílená instance – všechny klienty používají stejnou instanci, žádná duplicita.
Open/Closed Principle – proxy je snadno rozšiřitelná, aniž by se měnila původní třída.
Kontrola přístupu / logování / cachování – všechny tyto funkce lze přidat do proxy bez úprav původního HeavyService.
 */
