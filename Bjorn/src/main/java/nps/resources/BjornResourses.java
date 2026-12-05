package npc.resources;

import java.util.HashMap;
import java.util.Map;

public class BjornResources {

    private final Map<String, String> resources;

    public BjornResources() {
        resources = new HashMap<>();
    }

    public void register(String resourceId, String resourcePath) {
        if (resourceId == null || resourceId.isBlank()) {
            throw new IllegalArgumentException(
                "Resource ID cannot be empty"
            );
        }

        if (resourcePath == null || resourcePath.isBlank()) {
            throw new IllegalArgumentException(
                "Resource path cannot be empty"
            );
        }

        resources.put(resourceId, resourcePath);
    }

    public String get(String resourceId) {
        return resources.get(resourceId);
    }

    public boolean contains(String resourceId) {
        return resources.containsKey(resourceId);
    }

    public void remove(String resourceId) {
        resources.remove(resourceId);
    }

    public void clear() {
        resources.clear();
    }

    public Map<String, String> getAll() {
        return Map.copyOf(resources);
    }

    public int size() {
        return resources.size();
    }
}