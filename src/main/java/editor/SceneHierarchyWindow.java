package editor;

import imgui.ImGui;
import imgui.flag.ImGuiTreeNodeFlags;
import jade.GameObject;
import jade.scenes.Scene;

import java.util.List;

public class SceneHierarchyWindow {
    private GameObject selectedGameObject = null;

    public GameObject imgui(Scene scene) {
        ImGui.begin("Scene Hierarchy");

        List<GameObject> gameObjects = scene.getGameObjects();
        for (int i = 0; i < gameObjects.size(); i++) {
            GameObject go = gameObjects.get(i);

            int flags = ImGuiTreeNodeFlags.Leaf
                    | ImGuiTreeNodeFlags.NoTreePushOnOpen
                    | ImGuiTreeNodeFlags.SpanAvailWidth;

            if (go == selectedGameObject) {
                flags |= ImGuiTreeNodeFlags.Selected;
            }

            ImGui.treeNodeEx(i, flags, go.getName());

            if (ImGui.isItemClicked()) {
                selectedGameObject = go;
            }
        }

        // Click on empty space to deselect
        if (ImGui.isWindowHovered() && ImGui.isMouseClicked(0) && !ImGui.isAnyItemHovered()) {
            selectedGameObject = null;
        }

        ImGui.end();
        return selectedGameObject;
    }

    public GameObject getSelectedGameObject() {
        return selectedGameObject;
    }
}
