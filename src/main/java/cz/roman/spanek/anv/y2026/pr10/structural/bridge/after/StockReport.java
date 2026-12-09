package cz.roman.spanek.anv.y2026.pr10.structural.bridge.after;

abstract class StockReport {
    protected DataSource dataSource;

    public StockReport(DataSource dataSource) { this.dataSource = dataSource; }

    abstract void generateReport();
}
