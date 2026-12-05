package npc.behavior;

import npc.core.Bjorn;

public class BjornBehavior {

    private final Bjorn bjorn;

    public BjornBehavior(Bjorn bjorn) {
        this.bjorn = bjorn;
    }

    public void onInteract() {
        bjorn.interact();
    }

    public void onInteractionEnd() {
        bjorn.stopInteraction();
    }

    public void onDisable() {
        bjorn.deactivate();
    }

    public void onEnable() {
        bjorn.activate();
    }

    public Bjorn.State getState() {
        return bjorn.getCurrentState();
    }
}