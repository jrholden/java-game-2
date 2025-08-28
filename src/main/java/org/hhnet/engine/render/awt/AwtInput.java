package org.hhnet.engine.render.awt;

import org.hhnet.engine.core.Input;

import java.awt.Canvas;
import java.awt.event.*;
import java.util.BitSet;

final class AwtInput implements Input, KeyListener, MouseListener, MouseMotionListener {
    private final BitSet keys = new BitSet(512), mouse = new BitSet(8);
    private int mx, my;
    private final BitSet pressed = new BitSet(512), released = new BitSet(512);

    AwtInput(Canvas c) {
        c.addKeyListener(this);
        c.addMouseListener(this);
        c.addMouseMotionListener(this);
        c.setFocusable(true);
        c.requestFocus();
    }

    public boolean isKeyDown(int code) {
        return keys.get(code);
    }

    public boolean isKeyPressed(int code) {
        boolean p = pressed.get(code);
        if (p) pressed.clear(code);
        return p;
    }

    public boolean isKeyReleased(int code) {
        boolean r = released.get(code);
        if (r) released.clear(code);
        return r;
    }

    public boolean isMouseDown(int b) {
        return mouse.get(b);
    }

    public int getMouseX() {
        return mx;
    }

    public int getMouseY() {
        return my;
    }

    public void keyPressed(KeyEvent e) {
        int k = e.getKeyCode();
        if (!keys.get(k)) pressed.set(k);
        keys.set(k);
    }

    public void keyReleased(KeyEvent e) {
        int k = e.getKeyCode();
        keys.clear(k);
        released.set(k);
    }

    public void keyTyped(KeyEvent e) {
    }

    public void mousePressed(MouseEvent e) {
        mouse.set(e.getButton());
    }

    public void mouseReleased(MouseEvent e) {
        mouse.clear(e.getButton());
    }

    public void mouseClicked(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {
    }

    public void mouseDragged(MouseEvent e) {
        mx = e.getX();
        my = e.getY();
    }

    public void mouseMoved(MouseEvent e) {
        mx = e.getX();
        my = e.getY();
    }
}