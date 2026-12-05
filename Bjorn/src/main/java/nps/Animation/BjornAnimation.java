package npc.animation;

public class BjornAnimation {

    public enum AnimationState {
        NONE,
        IDLE,
        WALKING,
        INTERACTING,
        CUSTOM
    }

    private AnimationState currentAnimation;
    private String customAnimationId;
    private boolean paused;

    public BjornAnimation() {
        currentAnimation = AnimationState.NONE;
        customAnimationId = null;
        paused = false;
    }

    public void play(AnimationState animation) {
        if (animation == null) {
            return;
        }

        currentAnimation = animation;
        customAnimationId = null;
        paused = false;
    }

    public void playCustom(String animationId) {
        if (animationId == null || animationId.isBlank()) {
            return;
        }

        currentAnimation = AnimationState.CUSTOM;
        customAnimationId = animationId;
        paused = false;
    }

    public void pause() {
        paused = true;
    }

    public void resume() {
        paused = false;
    }

    public void stop() {
        currentAnimation = AnimationState.NONE;
        customAnimationId = null;
        paused = false;
    }

    public AnimationState getCurrentAnimation() {
        return currentAnimation;
    }

    public String getCustomAnimationId() {
        return customAnimationId;
    }

    public boolean isPaused() {
        return paused;
    }
}