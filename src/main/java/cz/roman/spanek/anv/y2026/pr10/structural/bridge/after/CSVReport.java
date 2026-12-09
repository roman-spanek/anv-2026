package cz.roman.spanek.anv.y2026.pr10.structural.bridge.after;

public class CSVReport extends StockReport {
    public CSVReport(DataSource dataSource) { super(dataSource); }
    @Override
    public void generateReport() {
        System.out.println("CSV Report: " + dataSource.getStockData());
    }
}