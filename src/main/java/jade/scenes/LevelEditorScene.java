package jade.scenes;

import editor.ImGuiLayer;
import jade.Camera;
import jade.Prefabs;
import renderer.Renderer;

public class LevelEditorScene extends Scene {
    private final ImGuiLayer imGuiLayer = new ImGuiLayer();

    @Override
    public void init() {
        this.camera = new Camera();
        this.renderer = new Renderer();
        addGameObjectToScene(Prefabs.generateMario());
        addGameObjectToScene(Prefabs.generateBlock(0, 0));
    }

    @Override
    public void update(float dt) {
        super.update(dt);
        imGuiLayer.update(dt);
    }
}

