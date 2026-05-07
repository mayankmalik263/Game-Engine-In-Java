package jade.scenes;

import jade.Camera;
import jade.GameObject;
import jade.Prefabs;
import physics2d.Physics2D;
import physics2d.components.RigidBody2D;
import renderer.Renderer;

public class LevelScene extends Scene {
    private final Physics2D physics2D = new Physics2D();

    @Override
    public void init() {
        this.camera = new Camera();
        this.renderer = new Renderer();
    }

    @Override
    public void update(float dt) {
        physics2D.update(dt);
        super.update(dt);
    }
}

