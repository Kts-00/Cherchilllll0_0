package npc.core;

public class Bjorn {

    private final String id = "bjorn";
    private final String name = "Bjorn";

    private boolean active = true;
    private State currentState = State.IDLE;

    public enum State {
        IDLE,
        INTERACTING,
        INACTIVE
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public State getCurrentState() {
        return currentState;
    }

    public void interact() {
        if (!active) {
            return;
        }

        currentState = State.INTERACTING;
    }

    public void stopInteraction() {
        if (!active) {
            return;
        }

        currentState = State.IDLE;
    }

    public void deactivate() {
        active = false;
        currentState = State.INACTIVE;
    }

    public void activate() {
        active = true;
        currentState = State.IDLE;
    }
}