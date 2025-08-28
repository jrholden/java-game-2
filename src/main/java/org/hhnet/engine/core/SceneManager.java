package org.hhnet.engine.core;

import java.util.*;
public final class SceneManager {
    private final Deque<Scene> stack = new ArrayDeque<>();
    private final EngineContext ctx;
    public SceneManager(EngineContext ctx){ this.ctx = ctx; }
    public void push(Scene s){ s.enter(ctx); stack.push(s); }
    public void pop(){ var s = stack.pop(); s.exit(); }
    public void update(double dt){ if(!stack.isEmpty()) stack.peek().update(dt); }
    public void render(Renderer r){ if(!stack.isEmpty()) stack.peek().render(r); }
}