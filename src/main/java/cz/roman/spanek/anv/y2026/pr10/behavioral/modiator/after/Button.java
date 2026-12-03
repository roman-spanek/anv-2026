package cz.roman.spanek.anv.y2026.pr10.behavioral.modiator.after;

class Button extends Component {
    public void click() {
        mediator.notify(this, "click");
    }
}
