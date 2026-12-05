package npc.model;

public class BjornModel {

    private String modelId;
    private String modelPath;
    private String texturePath;

    private boolean loaded;

    public BjornModel() {
        this.modelId = "bjorn";
        this.modelPath = null;
        this.texturePath = null;
        this.loaded = false;
    }

    public void setModelPath(String modelPath) {
        this.modelPath = modelPath;
    }

    public void setTexturePath(String texturePath) {
        this.texturePath = texturePath;
    }

    public void setModelId(String modelId) {
        this.modelId = modelId;
    }

    public void setLoaded(boolean loaded) {
        this.loaded = loaded;
    }

    public String getModelId() {
        return modelId;
    }

    public String getModelPath() {
        return modelPath;
    }

    public String getTexturePath() {
        return texturePath;
    }

    public boolean isLoaded() {
        return loaded;
    }

    public void reset() {
        loaded = false;
    }
}