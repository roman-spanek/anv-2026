package cz.roman.spanek.anv.y2026.pr10.structural.bridge.after;

public class JSONReport extends StockReport {
    public JSONReport(DataSource dataSource) { super(dataSource); }
    @Override
    public void generateReport() {
        String[] stocks = dataSource.getStockData().split(",");
        System.out.println("JSON Report: {\"stocks\": [\"" + String.join("\",\"", stocks) + "\"]}");
    }
}