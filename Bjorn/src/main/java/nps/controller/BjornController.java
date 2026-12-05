package npc.controller;

import npc.core.Bjorn;
import npc.config.BjornConfig;

public class BjornController {

    private final Bjorn bjorn;
    private final BjornConfig config;

    public BjornController(Bjorn bjorn, BjornConfig config) {
        this.bjorn = bjorn;
        this.config = config;
    }

    public void enable() {
        config.setEnabled(true);
        bjorn.activate();
    }

    public void disable() {
        config.setEnabled(false);
        bjorn.deactivate();
    }

    public void startInteraction() {
        if (!config.isEnabled()) {
            return;
        }

        bjorn.interact();
    }

    public void endInteraction() {
        if (!config.isEnabled()) {
            return;
        }

        bjorn.stopInteraction();
    }

    public Bjorn getBjorn() {
        return bjorn;
    }

    public BjornConfig getConfig() {
        return config;
    }

    public boolean isEnabled() {
        return config.isEnabled();
    }
}