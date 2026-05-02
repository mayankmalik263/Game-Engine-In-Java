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
        addGameObjectToScene(Prefabs.generateMario());
        addGameObjectToScene(Prefabs.generateTurtle(6, 2));
        addGameObjectToScene(Prefabs.generateBlock(0, 0));
        addGameObjectToScene(Prefabs.generateBlock(1, 0));
        addGameObjectToScene(Prefabs.generateBlock(2, 0));
        registerRigidBodies();
    }

    private void registerRigidBodies() {
        for (GameObject gameObject : gameObjects) {
            RigidBody2D rigidBody2D = gameObject.getComponent(RigidBody2D.class);
            if (rigidBody2D != null) {
                physics2D.addRigidBody(rigidBody2D);
            }
        }
    }

    @Override
    public void update(float dt) {
        physics2D.update(dt);
        super.update(dt);
    }
}

