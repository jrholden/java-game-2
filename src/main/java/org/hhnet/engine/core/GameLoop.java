package org.hhnet.engine.core;

public final class GameLoop {
    private final Runnable onStart, onStop;
    private final Updater updater;
    private final Renderer renderer;

    public interface Updater {
        void tick(double dt);

        void draw(Renderer r);
    }

    public GameLoop(Runnable onStart, Updater updater, Runnable onStop, Renderer renderer) {
        this.onStart = onStart;
        this.updater = updater;
        this.onStop = onStop;
        this.renderer = renderer;
    }

    public void run(double fps) {
        final double dt = 1.0 / fps;
        onStart.run();
        long prev = System.nanoTime();
        double acc = 0;
        while (!Thread.currentThread().isInterrupted()) {
            long now = System.nanoTime();
            acc += (now - prev) / 1_000_000_000.0;
            prev = now;
            while (acc >= dt) {
                updater.tick(dt);
                acc -= dt;
            }
            updater.draw(renderer);
            renderer.present();
        }
        onStop.run();
    }
}