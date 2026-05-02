package jade.scenes;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import jade.Camera;
import jade.GameObject;
import renderer.Renderer;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

public abstract class Scene {
    protected Camera camera;
    protected Renderer renderer;
    protected final List<GameObject> gameObjects = new ArrayList<>();
    private boolean running;

    public abstract void init();

    public void start() {
        for (GameObject gameObject : gameObjects) {
            gameObject.start();
            renderer.add(gameObject);
        }
        running = true;
    }

    public void addGameObjectToScene(GameObject gameObject) {
        gameObjects.add(gameObject);
        if (running) {
            gameObject.start();
            renderer.add(gameObject);
        }
    }

    public void update(float dt) {
        for (GameObject gameObject : gameObjects) {
            gameObject.update(dt);
        }
        renderer.render();
    }

    public void render(Graphics2D g2d, int viewportHeight) {
        renderer.draw(g2d, camera, viewportHeight);
    }

    public Camera camera() {
        return camera;
    }

    public List<GameObject> getGameObjects() {
        return List.copyOf(gameObjects);
    }

    public String serialize() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.toJson(gameObjects);
    }
}

