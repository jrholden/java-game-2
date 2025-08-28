package org.hhnet.engine.demo;

import org.hhnet.engine.core.*;
import org.hhnet.engine.ecs.*;

import java.util.ArrayList;

public final class PlayScene implements Scene {
    private EngineContext ctx;
    private Controls controls;
    private final World world = new World();

    private final MovementSystem movement = new MovementSystem();
    private final DemoRenderSystem rectRender = new DemoRenderSystem();

    // example entity
    private ArrayList<Entity> boxes = new ArrayList<Entity>();

    private int x = 40, y = 40;
    private int w = 40, h = 40;
    private int speed = 160;

    public void enter(EngineContext ctx) {
        this.ctx = ctx;
        this.controls = new Controls(ctx.input());

        for(int i = 0; i < 10; i++) {
            boxes.add(world.create());
        }

        for(Entity box : boxes) {
            int x = (int) (Math.random() * w), y = (int) (Math.random() * h);
            int vx = (int) (Math.random() * speed), vy = (int) (Math.random() * speed);
            world.add(box, new Transform(x, y, 50, 50));
            world.add(box, new Velocity(vx, vy));         // px/sec
            world.add(box, new SpriteRect(0xFF89B4FA));    // blue
        }
    }

    public void update(double dt) {

        for(Entity box : boxes) {
            // simple bounce using renderer size (read via ctx)
            var t = world.get(box, Transform.class);
            var v = world.get(box, Velocity.class);
            int w = ctx.renderer().getWidth();
            int h = ctx.renderer().getHeight();

            movement.update(dt, world);
            if (t != null && v != null) {
                if (t.x < 0 || t.x + t.w > w) v.vx = -v.vx;
                if (t.y < 0 || t.y + t.h > h) v.vy = -v.vy;
            }
        }

        if (ctx.input().isKeyPressed(java.awt.event.KeyEvent.VK_ESCAPE))
            ctx.requestExit();
    }

    public void render(Renderer r) {
        r.clear(0xFF1E1E2E);
        rectRender.render(r, world);
        r.drawText("ESC to quit", 10, 20, 0xFFECEFF4);
    }

    public void exit() {
        world.clear();
    }
}
