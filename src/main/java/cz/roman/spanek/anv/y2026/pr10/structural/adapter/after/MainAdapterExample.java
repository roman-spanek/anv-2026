package cz.roman.spanek.anv.y2026.pr10.structural.adapter.after;

import cz.roman.spanek.anv.y2026.pr10.structural.adapter.before.XMLStockService;

public class MainAdapterExample {
    public static void main(String[] args) {
        XMLStockService xmlService = new XMLStockService();
        JSONStockProvider adapter = new XMLtoJSONAdapter(xmlService);
        AnalyticsLibrary analytics = new AnalyticsLibrary();

        // Client just calls adapter
        String jsonData = adapter.getStockDataJSON();
        analytics.processJSON(jsonData);
    }
}

/*
Benefits with Adapter:

Client code doesn’t need to know about XML → JSON conversion.
Code is cleaner, easier to maintain.
Follows Single Responsibility Principle (conversion logic is inside adapter).
You can easily swap XMLStockService with another source without changing the analytics client.
 */