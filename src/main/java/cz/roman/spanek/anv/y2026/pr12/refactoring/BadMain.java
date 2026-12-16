package cz.roman.spanek.anv.y2026.pr12.refactoring;

public class BadMain {
    public static void main(String[] args) {
        BadTextEditor editor = new BadTextEditor();
        editor.notifyUI("Starting...");
        editor.format("upper", "hello world");
        editor.save("xml", "hello world");
    }
}
