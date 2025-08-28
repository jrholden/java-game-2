package org.hhnet.engine.demo;

import org.hhnet.engine.core.*;
import org.hhnet.engine.render.awt.AwtRenderer;

public final class Main {

    public static void main(String[] args){
        var awt = new AwtRenderer("Demo", 800, 600);
        var scenes = new SceneManager(awt);
        scenes.push(new PlayScene());
        var loop = new GameLoop(
                () -> {
                    System.out.println("OnSTART");
                },                                    // onStart
                new GameLoop.Updater(){                      // updater
                    public void tick(double dt){ scenes.update(dt); }
                    public void draw(Renderer r){ scenes.render(r); }
                },
                () -> {
                    System.out.println("OnEND");
                },                                    // onStop
                awt.renderer()
        );
        loop.run(60.0);
    }
}
