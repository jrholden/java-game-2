package org.hhnet.engine.ecs;

public final class Velocity implements Component {
    public float vx, vy;

    public Velocity(float vx, float vy) {
        this.vx = vx;
        this.vy = vy;
    }
}
