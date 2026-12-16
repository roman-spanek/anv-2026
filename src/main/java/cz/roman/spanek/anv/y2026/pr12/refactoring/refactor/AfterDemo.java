package cz.roman.spanek.anv.y2026.pr12.refactoring.refactor;

public class AfterDemo {
    public static void main(String[] args) {

        CleanTextEditor editor = new CleanTextEditor();
        editor.addObserver(new third_observer.ConsoleUI());

        // Set initial strategy
        editor.setFormatter(new first_strategy.UpperCaseFormat());

        String text = "hello world";
        String formatted = editor.format(text);
        System.out.println("Formatted: " + formatted);

        // Add decorator (Trim + Capital)
        editor.setFormatter(
                new second_decorator.TrimDecorator(
                        new first_strategy.CapitalFormat()
                )
        );

        formatted = editor.format("   another example   ");
        System.out.println("Formatted: " + formatted);

        // Save using factory + command
        fourth_factory.SaveHandler handler = fourth_factory.SaveFactory.create("xml");
        fifth_command.Command saveCmd = new fifth_command.SaveCommand(handler, formatted);
        saveCmd.execute();
    }
}
/*
--------------------------------
        ✔ BENEFITS of Applying the Patterns
--------------------------------
        🟩 Strategy
--------------------------------
Removes if/else formatting

Add new formats without editing editor code

🟩 Decorator
--------------------------------
Dynamically add features to formatting

Cleaner than inheritance

🟩 Observer
--------------------------------
UI receives notifications without coupling

🟩 Factory Method
--------------------------------
Centralized object creation

Adding new saving formats is trivial

🟩 Command
--------------------------------
Editor actions are reusable, undoable, and testable

🟩 Clean Code Principles Achieved
--------------------------------
SRP (editor has single responsibility)
OCP (new behavior added without modifying existing code)
DIP (UI depends on abstractions, not editor internals)
LSP / ISP supported via interfaces
 */