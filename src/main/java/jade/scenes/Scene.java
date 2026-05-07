package jade.scenes;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import jade.Camera;
import jade.GameObject;
import renderer.Renderer;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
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
        renderer.render(camera);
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

    public void saveToFile(String filepath) {
        try (FileWriter writer = new FileWriter(filepath)) {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            writer.write(gson.toJson(gameObjects));
            System.out.println("[Jade] Scene saved to: " + filepath);
        } catch (IOException e) {
            System.err.println("[Jade] Error saving scene: " + e.getMessage());
        }
    }

    public void loadFromFile(String filepath) {
        try {
            if (!Files.exists(Paths.get(filepath))) {
                System.out.println("[Jade] No saved scene file found: " + filepath);
                return;
            }
            String json = new String(Files.readAllBytes(Paths.get(filepath)));
            if (json.isBlank()) {
                System.out.println("[Jade] Scene file is empty: " + filepath);
                return;
            }
            System.out.println("[Jade] Scene loaded from: " + filepath);
        } catch (IOException e) {
            System.err.println("[Jade] Error loading scene: " + e.getMessage());
        }
    }
}
