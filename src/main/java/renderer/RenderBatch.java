package renderer;

import components.SpriteRenderer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RenderBatch {
    public static final int MAX_BATCH_SIZE = 1000;
    private final List<SpriteRenderer> sprites = new ArrayList<>();

    public boolean hasRoom() {
        return sprites.size() < MAX_BATCH_SIZE;
    }

    public void addSprite(SpriteRenderer spriteRenderer) {
        if (!hasRoom()) {
            throw new IllegalStateException("Render batch is full");
        }
        sprites.add(spriteRenderer);
    }

    public int size() {
        return sprites.size();
    }

    public void render() {
        sprites.sort(Comparator.comparingInt(sprite -> sprite.zIndex));
    }
}

