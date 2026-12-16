package cz.roman.spanek.anv.y2026.pr12.refactoring.refactor;

public class fifth_command {
    //5) Command Pattern
    //Encapsulates editor operations (save, export, format).

    interface Command {
        void execute();
    }

    static class SaveCommand implements Command {
        private final fourth_factory.SaveHandler handler;
        private final String text;

        SaveCommand(fourth_factory.SaveHandler handler, String text) {
            this.handler = handler;
            this.text = text;
        }
        public void execute() { handler.save(text); }
    }
}
