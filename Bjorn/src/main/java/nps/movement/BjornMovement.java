package npc.movement;

public class BjornMovement {

    private double x;
    private double y;
    private double z;

    private double targetX;
    private double targetY;
    private double targetZ;

    private double speed;
    private boolean moving;

    public BjornMovement(double x, double y, double z, double speed) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.speed = Math.max(0, speed);

        this.targetX = x;
        this.targetY = y;
        this.targetZ = z;

        this.moving = false;
    }

    public void moveTo(double x, double y, double z) {
        targetX = x;
        targetY = y;
        targetZ = z;

        moving = true;
    }

    public void update(double deltaTime) {
        if (!moving || deltaTime <= 0) {
            return;
        }

        double dx = targetX - x;
        double dy = targetY - y;
        double dz = targetZ - z;

        double distance = Math.sqrt(
            dx * dx + dy * dy + dz * dz
        );

        if (distance <= speed * deltaTime || distance == 0) {
            x = targetX;
            y = targetY;
            z = targetZ;
            moving = false;
            return;
        }

        double step = speed * deltaTime;

        x += dx / distance * step;
        y += dy / distance * step;
        z += dz / distance * step;
    }

    public void stop() {
        moving = false;
        targetX = x;
        targetY = y;
        targetZ = z;
    }

    public boolean isMoving() {
        return moving;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public void setSpeed(double speed) {
        this.speed = Math.max(0, speed);
    }

    public double getSpeed() {
        return speed;
    }
}