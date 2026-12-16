package cz.roman.spanek.anv.y2026.pr12.refactoring.refactor;

public class second_decorator {
    //2) Decorator Pattern
    //Used to add additional features such as spell checking or trimming whitespace.

    class FormatDecorator implements first_strategy.FormatStrategy {
        protected first_strategy.FormatStrategy inner;

        public FormatDecorator(first_strategy.FormatStrategy inner) {
            this.inner = inner;
        }
        public String format(String text) { return inner.format(text); }
    }

    static class TrimDecorator extends FormatDecorator {
        public TrimDecorator(first_strategy.FormatStrategy inner) { super(inner); }
        public String format(String text) { return inner.format(text.trim()); }
    }
}
