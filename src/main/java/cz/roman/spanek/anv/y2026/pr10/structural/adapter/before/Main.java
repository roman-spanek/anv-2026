package cz.roman.spanek.anv.y2026.pr10.structural.adapter.before;

public class Main {
    public static void main(String[] args) {
        XMLStockService xmlService = new XMLStockService();
        AnalyticsLibrary analytics = new AnalyticsLibrary();

        // We have XML, but AnalyticsLibrary wants JSON
        String xmlData = xmlService.getStockDataXML();

        // Problem: we need to manually convert XML to JSON each time
        String fakeJson = "{\"stocks\": [\"APPL\", \"GOOGL\"]}"; // manual conversion
        analytics.processJSON(fakeJson);

        // This is repetitive and error-prone if we have many calls
    }
}

/*
Problems without Adapter:

Every client must know about conversion from XML → JSON.
Violates Single Responsibility Principle (client does conversion + processing).
Error-prone and hard to maintain.
 */
