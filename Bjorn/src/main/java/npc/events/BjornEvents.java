package npc.events;

import java.util.ArrayList;
import java.util.List;

public class BjornEvents {

    public enum EventType {
        ACTIVATED,
        DEACTIVATED,
        INTERACTION_STARTED,
        INTERACTION_ENDED,
        MOVEMENT_STARTED,
        MOVEMENT_STOPPED,
        ANIMATION_CHANGED,
        MODEL_LOADED
    }

    public interface EventListener {
        void onEvent(EventType event);
    }

    private final List<EventListener> listeners = new ArrayList<>();

    public void addListener(EventListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(EventListener listener) {
        listeners.remove(listener);
    }

    public void emit(EventType event) {
        if (event == null) {
            return;
        }

        for (EventListener listener : List.copyOf(listeners)) {
            listener.onEvent(event);
        }
    }

    public void clearListeners() {
        listeners.clear();
    }
}