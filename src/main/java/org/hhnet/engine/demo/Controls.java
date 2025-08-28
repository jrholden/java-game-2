package org.hhnet.engine.demo;

import org.hhnet.engine.core.Input;

import java.awt.event.KeyEvent;
import java.util.Map;

public final class Controls {
    private final Input in;
    private final Map<String, Integer> keys;

    public Controls(Input in) {
        this.in = in;
        this.keys = Map.of("UP", KeyEvent.VK_W, "DOWN", KeyEvent.VK_S, "LEFT", KeyEvent.VK_A, "RIGHT", KeyEvent.VK_D, "SHOOT", KeyEvent.VK_SPACE, "QUIT", KeyEvent.VK_ESCAPE);
    }

    public boolean up() {
        return in.isKeyDown(keys.get("UP"));
    }

    public boolean down() {
        return in.isKeyDown(keys.get("DOWN"));
    }

    public boolean left() {
        return in.isKeyDown(keys.get("LEFT"));
    }

    public boolean right() {
        return in.isKeyDown(keys.get("RIGHT"));
    }

    public boolean shoot() {
        return in.isKeyPressed(keys.get("SHOOT"));
    }

    public boolean quit() {
        return in.isKeyPressed(keys.get("QUIT"));
    }
}