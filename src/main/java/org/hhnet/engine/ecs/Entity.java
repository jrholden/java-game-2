package org.hhnet.engine.ecs;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.Objects;

public class Entity {
    private static final AtomicInteger GEN = new AtomicInteger();
    public final int id;
    public Entity() {
        this.id = GEN.incrementAndGet();
    }
    public int id(){return id;}

    @Override public boolean equals(Object o) {
        return (this == o) || (o instanceof Entity e && e.id == id);
    }
    @Override public int hashCode() { return Objects.hash(id); }
    @Override public String toString() { return "Entity{" + id + "}"; }
}
