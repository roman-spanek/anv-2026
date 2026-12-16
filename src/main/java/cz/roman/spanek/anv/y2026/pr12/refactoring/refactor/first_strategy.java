package cz.roman.spanek.anv.y2026.pr12.refactoring.refactor;

public class first_strategy {
    //1) Strategy Pattern

    //Replaces format(String mode) and removes if-else chains.

    interface FormatStrategy {
        String format(String text);
    }

    static class UpperCaseFormat implements FormatStrategy {
        public String format(String text) { return text.toUpperCase(); }
    }

    class LowerCaseFormat implements FormatStrategy {
        public String format(String text) { return text.toLowerCase(); }
    }

    static class CapitalFormat implements FormatStrategy {
        public String format(String text) {
            return text.substring(0,1).toUpperCase() + text.substring(1);
        }
    }
}
