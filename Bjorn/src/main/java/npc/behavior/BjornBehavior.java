package npc.behavior;

import npc.controller.BjornController;
import npc.core.Bjorn;

public class BjornBehavior {

    private final BjornController controller;

    public BjornBehavior(BjornController controller) {
        if (controller == null) {
            throw new IllegalArgumentException("BjornController cannot be null");
        }

        this.controller = controller;
    }

    public void onInteract() {
        controller.startInteraction();
    }

    public void onInteractionEnd() {
        controller.endInteraction();
    }

    public void onDisable() {
        controller.disable();
    }

    public void onEnable() {
        controller.enable();
    }

    public Bjorn.State getState() {
        return controller.getBjorn().getCurrentState();
    }
}
