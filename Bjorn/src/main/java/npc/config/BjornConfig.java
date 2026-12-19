package npc.config;

public class BjornConfig {

    private final String id;
    private final String name;
    private String modelId;
    private boolean enabled;

    public BjornConfig(String id, String name) {
        this.id = id;
        this.name = name;
        this.modelId = null;
        this.enabled = true;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getModelId() {
        return modelId;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setModelId(String modelId) {
        this.modelId = modelId;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}