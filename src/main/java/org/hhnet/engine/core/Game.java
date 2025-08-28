package org.hhnet.engine.core;

public interface Game {
    void init(EngineContext ctx);
    void update(double dt);
    void render(Renderer r);
    void shutdown();
}

