package cz.roman.spanek.anv.y2026.pr10.behavioral.template_method.after;

public class Main {
    public static void main(String[] args) {
        DataProcessor csvProcessor = new CsvProcessor();
        csvProcessor.process();

        DataProcessor jsonProcessor = new JsonProcessor();
        jsonProcessor.process();
    }
}

