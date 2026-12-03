package cz.roman.spanek.anv.y2026.pr10.behavioral.modiator.after;

abstract class Component {
    protected Mediator mediator;
    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }
}
