package cz.roman.spanek.anv.y2026.pr10.behavioral.template_method.after;

abstract class DataProcessor {
    // Template method (final so subclasses can't override the algorithm structure)
    public final void process() {
        readFile();
        parseData();
        analyzeData();
        generateReport();
    }

    // Steps that can vary
    protected abstract void readFile();
    protected abstract void parseData();

    // Common steps
    protected void analyzeData() {
        System.out.println("Analyzing data");
    }

    protected void generateReport() {
        System.out.println("Generating report");
    }
}


/*
Advantages of using Template Method

DRY – common steps (analyzeData, generateReport) are implemented once in the base class.

OCP – adding a new file type only requires creating a new subclass and implementing readFile & parseData.

SRP – each class focuses on a single responsibility:

Base class: defines algorithm structure.

Subclasses: implement file-specific steps.
 */