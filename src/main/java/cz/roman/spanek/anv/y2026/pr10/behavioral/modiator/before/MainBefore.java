package cz.roman.spanek.anv.y2026.pr10.behavioral.modiator.before;

public class MainBefore {
    public static void main(String[] args) {
        Form form = new Form();
        form.simulateUserAction();
    }
}


/*
Problem:
Button logic knows about all other components.
Adding a new component requires changing button code → violates Open/Closed Principle.
Code is hard to maintain and reuse.
 */