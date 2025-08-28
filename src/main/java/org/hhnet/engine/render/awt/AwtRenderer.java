package org.hhnet.engine.render.awt;

import org.hhnet.engine.core.*;
import org.hhnet.engine.core.Renderer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;

public final class AwtRenderer extends Canvas implements Renderer, EngineContext {
    private final JFrame frame;
    private final AwtInput input;
    private final EventBus bus = new EventBus();

    public AwtRenderer(String title, int w, int h) {
        setSize(w, h);
        frame = new JFrame(title);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.add(this);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        createBufferStrategy(2);
        input = new AwtInput(this);
    }

    public Renderer renderer() {
        return this;
    }

    public Input input() {
        return input;
    }

    public EventBus events() {
        return bus;
    }

    public void requestExit() {
        frame.dispatchEvent(new WindowEvent(frame, WindowEvent.WINDOW_CLOSING));
    }

    public int getWidth() {
        return super.getWidth();
    }

    public int getHeight() {
        return super.getHeight();
    }

    public void clear(int argb) {
        draw(g -> {
            g.setColor(new Color(argb, true));
            g.fillRect(0, 0, getWidth(), getHeight());
        });
    }

    public void fillRect(int x, int y, int w, int h, int argb) {
        draw(g -> {
            g.setColor(new Color(argb, true));
            g.fillRect(x, y, w, h);
        });
    }

    public void drawImage(ImageHandler img, int x, int y) { /* could store a map<handle,BufferedImage> in real impl */ }

    public void drawText(String t, int x, int y, int argb) {
        draw(g -> {
            g.setColor(new Color(argb, true));
            g.drawString(t, x, y);
        });
    }

    private void draw(java.util.function.Consumer<Graphics2D> painter) {
        BufferStrategy bs = getBufferStrategy();
        Graphics2D g = (Graphics2D) bs.getDrawGraphics();
        painter.accept(g);
        g.dispose();
    }

    public void present() {
        getBufferStrategy().show();
        Toolkit.getDefaultToolkit().sync();
    }
}