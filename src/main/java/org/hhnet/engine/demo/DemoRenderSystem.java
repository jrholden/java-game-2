package org.hhnet.engine.demo;

import org.hhnet.engine.core.Renderer;
import org.hhnet.engine.ecs.SpriteRect;
import org.hhnet.engine.ecs.Transform;
import org.hhnet.engine.ecs.World;

public final class DemoRenderSystem {
    public void render(Renderer r, World w) {
        var sprites = w.view(SpriteRect.class);
        var transforms = w.view(Transform.class);
        // Clear once per frame outside this loop in the scene
        for (var entry : sprites.entrySet()) {
            int id = entry.getKey();
            var sprite = entry.getValue();
            var t = transforms.get(id);
            if (t == null) continue;
            r.fillRect(Math.round(t.x), Math.round(t.y), t.w, t.h, sprite.argb);
        }
    }
}