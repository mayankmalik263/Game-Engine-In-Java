package editor;

import jade.GameObject;

import java.util.List;
import java.util.stream.Collectors;

public class SceneHierarchyWindow {
    public List<String> objectNames(List<GameObject> gameObjects) {
        return gameObjects.stream().map(GameObject::getName).collect(Collectors.toList());
    }
}

