package org.hhnet.engine.core;

public interface Scene {
    void enter(EngineContext ctx);

    void update(double dt);

    void render(Renderer r);

    void exit();
}

