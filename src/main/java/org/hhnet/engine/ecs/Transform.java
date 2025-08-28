package org.hhnet.engine.ecs;

public final class Transform implements Component {
    public float x, y;
    public int w, h;

    public Transform(float x, float y, int w, int h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }
}
