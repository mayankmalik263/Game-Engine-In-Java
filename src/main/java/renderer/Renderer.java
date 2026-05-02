package renderer;

import components.SpriteRenderer;
import jade.Camera;
import jade.GameObject;
import util.Settings;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Renderer {
    private final List<RenderBatch> batches = new ArrayList<>();
    private final List<GameObject> renderables = new ArrayList<>();

    public void add(GameObject gameObject) {
        SpriteRenderer spriteRenderer = gameObject.getComponent(SpriteRenderer.class);
        if (spriteRenderer == null) {
            return;
        }
        renderables.add(gameObject);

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

    public void draw(Graphics2D g2d, Camera camera, int viewportHeight) {
        List<GameObject> sorted = new ArrayList<>(renderables);
        sorted.sort(Comparator.comparingInt(gameObject -> {
            SpriteRenderer sprite = gameObject.getComponent(SpriteRenderer.class);
            return sprite == null ? 0 : sprite.zIndex;
        }));

        for (GameObject gameObject : sorted) {
            SpriteRenderer spriteRenderer = gameObject.getComponent(SpriteRenderer.class);
            if (spriteRenderer == null) {
                continue;
            }

            g2d.setColor(toColor(spriteRenderer.color.x, spriteRenderer.color.y, spriteRenderer.color.z, spriteRenderer.color.w));
            int drawX = Math.round((gameObject.transform.position.x - camera.position.x) * Settings.PIXELS_PER_UNIT);
            int drawWidth = Math.max(1, Math.round(gameObject.transform.scale.x * Settings.PIXELS_PER_UNIT));
            int drawHeight = Math.max(1, Math.round(gameObject.transform.scale.y * Settings.PIXELS_PER_UNIT));
            int drawY = viewportHeight - Math.round((gameObject.transform.position.y - camera.position.y + gameObject.transform.scale.y) * Settings.PIXELS_PER_UNIT);
            g2d.fillRect(drawX, drawY, drawWidth, drawHeight);
        }
    }

    private Color toColor(float r, float g, float b, float a) {
        return new Color(channel(r), channel(g), channel(b), channel(a));
    }

    private int channel(float color) {
        int value = Math.round(color * 255.0f);
        if (value < 0) {
            return 0;
        }
        return Math.min(value, 255);
    }
}

