package cz.roman.spanek.anv.y2026.pr12.refactoring.refactor;

public class fourth_factory {
   // 4) Factory Method Pattern
   // Used instead of a big if-else to create appropriate saving strategies.

    interface SaveHandler {
        void save(String text);
    }

    static class TxtSaveHandler implements SaveHandler {
        public void save(String text) {
            System.out.println("Saving TXT: " + text);
        }
    }
    static class JsonSaveHandler implements SaveHandler {
        public void save(String text) {
            System.out.println("Saving JSON: {\"text\":\"" + text + "\"}");
        }
    }
    static class XmlSaveHandler implements SaveHandler {
        public void save(String text) {
            System.out.println("Saving XML: <text>" + text + "</text>");
        }
    }

    class SaveFactory {
        public static SaveHandler create(String type) {
            return switch (type) {
                case "txt" -> new TxtSaveHandler();
                case "json" -> new JsonSaveHandler();
                case "xml" -> new XmlSaveHandler();
                default -> throw new IllegalArgumentException("Unknown save format");
            };
        }
    }
}
