package jade.scenes;

import components.SpriteRenderer;
import jade.Camera;
import jade.GameObject;
import org.joml.Vector4f;
import renderer.Renderer;

public class LevelEditorScene extends Scene {

    @Override
    public void init() {
        this.camera = new Camera();
        this.renderer = new Renderer();

        // Seed a few demo GameObjects so the editor isn't empty
        GameObject ground = new GameObject("Ground");
        ground.transform.position.set(5.0f, 0.5f);
        ground.transform.scale.set(10.0f, 1.0f);
        ground.addComponent(new SpriteRenderer(new Vector4f(0.3f, 0.6f, 0.3f, 1.0f), null));
        addGameObjectToScene(ground);

        GameObject box1 = new GameObject("Box_1");
        box1.transform.position.set(3.0f, 2.0f);
        box1.transform.scale.set(1.0f, 1.0f);
        box1.addComponent(new SpriteRenderer(new Vector4f(0.8f, 0.2f, 0.2f, 1.0f), null));
        addGameObjectToScene(box1);

        GameObject box2 = new GameObject("Box_2");
        box2.transform.position.set(6.0f, 3.0f);
        box2.transform.scale.set(1.5f, 1.5f);
        box2.addComponent(new SpriteRenderer(new Vector4f(0.2f, 0.4f, 0.9f, 1.0f), null));
        addGameObjectToScene(box2);

        GameObject platform = new GameObject("Platform");
        platform.transform.position.set(8.0f, 5.0f);
        platform.transform.scale.set(3.0f, 0.5f);
        platform.addComponent(new SpriteRenderer(new Vector4f(0.9f, 0.7f, 0.1f, 1.0f), null));
        addGameObjectToScene(platform);
    }

    @Override
    public void update(float dt) {
        super.update(dt);
    }
}
