package cz.roman.spanek.anv.y2026.pr10.behavioral.modiator.after;

public class MainAfter {
    public static void main(String[] args) {
        TextBox name = new TextBox();
        CheckBox subscribe = new CheckBox();
        Button submit = new Button();

        FormMediator mediator = new FormMediator(name, subscribe, submit);

        name.setText("Alice");
        subscribe.setChecked(true);
        submit.click();
    }
}


/*

Benefits of Using Mediator

Reduced Coupling:
Components no longer directly reference each other; they only interact with the mediator.

Improved Maintainability:
Adding new components or changing interactions requires updating only the mediator.

SOLID Principles:

Single Responsibility: Components only handle their own state, mediator handles coordination.

Open/Closed: Add new components without changing existing ones.

Dependency Inversion: Components depend on mediator abstraction, not concrete components.

Cleaner Code:
Complex logic centralized in mediator, not scattered across components.
 */
