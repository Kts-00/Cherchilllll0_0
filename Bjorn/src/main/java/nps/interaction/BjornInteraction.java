package npc.interaction;

import npc.controller.BjornController;

public class BjornInteraction {

    private final BjornController controller;

    private String playerId;
    private boolean interactionActive;

    public BjornInteraction(BjornController controller) {
        this.controller = controller;
        this.playerId = null;
        this.interactionActive = false;
    }

    public boolean start(String playerId) {
        if (!controller.isEnabled() || interactionActive) {
            return false;
        }

        if (playerId == null || playerId.isBlank()) {
            return false;
        }

        this.playerId = playerId;
        this.interactionActive = true;

        controller.startInteraction();

        return true;
    }

    public void stop() {
        if (!interactionActive) {
            return;
        }

        controller.endInteraction();

        playerId = null;
        interactionActive = false;
    }

    public boolean isActive() {
        return interactionActive;
    }

    public String getPlayerId() {
        return playerId;
    }
}