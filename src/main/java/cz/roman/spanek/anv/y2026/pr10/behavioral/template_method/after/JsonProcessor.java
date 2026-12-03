package cz.roman.spanek.anv.y2026.pr10.behavioral.template_method.after;

class JsonProcessor extends DataProcessor {
    @Override
    protected void readFile() {
        System.out.println("Reading JSON file");
    }

    @Override
    protected void parseData() {
        System.out.println("Parsing JSON data");
    }
}
