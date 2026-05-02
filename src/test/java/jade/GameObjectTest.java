package jade;

import components.SpriteRenderer;
import org.joml.Vector4f;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class GameObjectTest {
    @Test
    void shouldAttachAndReadComponent() {
        GameObject mario = new GameObject("Mario");
        mario.addComponent(new SpriteRenderer(new Vector4f(1, 1, 1, 1), "assets/images/spritesheet.png"));

        SpriteRenderer renderer = mario.getComponent(SpriteRenderer.class);
        Assertions.assertNotNull(renderer);
        Assertions.assertEquals("assets/images/spritesheet.png", renderer.texturePath);
    }
}

