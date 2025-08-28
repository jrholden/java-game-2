package org.hhnet.engine.ecs;

public abstract class SystemBase {
    public abstract void update(double dt, World w);
}