package cz.roman.spanek.anv.y2026.pr10.behavioral.template_method.after;

class CsvProcessor extends DataProcessor {
    @Override
    protected void readFile() {
        System.out.println("Reading CSV file");
    }

    @Override
    protected void parseData() {
        System.out.println("Parsing CSV data");
    }
}

