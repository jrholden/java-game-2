package org.hhnet.engine.core;

public interface EngineContext {
    Renderer renderer();

    Input input();

    EventBus events();

    void requestExit();
}
