package cz.roman.spanek.anv.y2026.pr10.structural.bridge.after;

public class RemoteData implements DataSource {
    @Override
    public String getStockData() { return "MSFT,AMZN"; }
}