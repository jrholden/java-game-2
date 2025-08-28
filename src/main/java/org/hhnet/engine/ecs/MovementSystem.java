package org.hhnet.engine.ecs;


public final class MovementSystem extends SystemBase {
    @Override
    public void update(double dt, World w) {
        w.forEach(Velocity.class, (e, vel) -> {
            var t = w.get(e, Transform.class);
            if (t != null) {
                t.x += vel.vx * (float) dt;
                t.y += vel.vy * (float) dt;
            }
        });
    }
}

