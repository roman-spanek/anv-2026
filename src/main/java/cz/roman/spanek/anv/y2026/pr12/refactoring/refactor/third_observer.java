package cz.roman.spanek.anv.y2026.pr12.refactoring.refactor;
import java.util.*;
public class third_observer {

//3) Observer Pattern

  //  Allows the UI to be notified about changes without tight coupling.

    interface EditorObserver {
        void onEvent(String msg);
    }

    static class ConsoleUI implements EditorObserver {
        @Override public void onEvent(String msg) {
            System.out.println("[UI] " + msg);
        }
    }
}
