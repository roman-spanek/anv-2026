package cz.roman.spanek.anv.y2026.pr12.refactoring.refactor;

import java.util.ArrayList;
import java.util.List;

class CleanTextEditor {

    private final List<third_observer.EditorObserver> observers = new ArrayList<>();
    private first_strategy.FormatStrategy formatter;

    public void setFormatter(first_strategy.FormatStrategy formatter) {
        this.formatter = formatter;
        notifyAll("Changed formatter to: " + formatter.getClass().getSimpleName());
    }

    public String format(String text) {
        return formatter.format(text);
    }

    public void notifyAll(String msg) {
        for (third_observer.EditorObserver obs : observers) obs.onEvent(msg);
    }

    public void addObserver(third_observer.EditorObserver obs) {
        observers.add(obs);
    }
}

