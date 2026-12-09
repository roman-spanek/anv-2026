package cz.roman.spanek.anv.y2026.pr10.structural.adapter.after;

import cz.roman.spanek.anv.y2026.pr10.structural.adapter.before.XMLStockService;

class XMLtoJSONAdapter implements JSONStockProvider {
    private final XMLStockService xmlService;

    public XMLtoJSONAdapter(XMLStockService xmlService) {
        this.xmlService = xmlService;
    }

    @Override
    public String getStockDataJSON() {
        String xmlData = xmlService.getStockDataXML();
        // Here, we could have a real XML -> JSON conversion
        // For simplicity, just return a JSON string
        return "{\"stocks\": [\"APPL\", \"GOOGL\"]}";
    }
}
