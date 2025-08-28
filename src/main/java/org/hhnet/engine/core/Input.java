package org.hhnet.engine.core;

public interface Input {
    boolean isKeyDown(int keyCode);
    boolean isKeyPressed(int keyCode);
    boolean isKeyReleased(int keyCode);
    int getMouseX(); int getMouseY();
    boolean isMouseDown(int button);
}
