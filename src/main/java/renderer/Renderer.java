package renderer;

import components.SpriteRenderer;
import jade.GameObject;

import java.util.ArrayList;
import java.util.List;

public class Renderer {
    private final List<RenderBatch> batches = new ArrayList<>();

    public void add(GameObject gameObject) {
        SpriteRenderer spriteRenderer = gameObject.getComponent(SpriteRenderer.class);
        if (spriteRenderer == null) {
            return;
        }

        for (RenderBatch batch : batches) {
            if (batch.hasRoom()) {
                batch.addSprite(spriteRenderer);
                return;
            }
        }

        RenderBatch newBatch = new RenderBatch();
        newBatch.addSprite(spriteRenderer);
        batches.add(newBatch);
    }

    public void render() {
        for (RenderBatch batch : batches) {
            batch.render();
        }
    }
}

