package editor;

import components.SpriteRenderer;
import imgui.ImGui;
import jade.Component;
import jade.GameObject;
import org.joml.Vector2f;
import org.joml.Vector4f;

public class PropertiesWindow {

    public void imgui(GameObject activeGameObject) {
        ImGui.begin("Inspector");

        if (activeGameObject == null) {
            ImGui.textDisabled("No GameObject selected.");
            ImGui.textWrapped("Select a GameObject from the Scene Hierarchy to view and edit its properties.");
            ImGui.end();
            return;
        }

        ImGui.text("Name: " + activeGameObject.getName());
        ImGui.separator();

        // ====== Transform ======
        if (ImGui.collapsingHeader("Transform", imgui.flag.ImGuiTreeNodeFlags.DefaultOpen)) {
            // Position
            float[] posArr = {activeGameObject.transform.position.x, activeGameObject.transform.position.y};
            if (ImGui.dragFloat2("Position", posArr, 0.1f)) {
                activeGameObject.transform.position.set(posArr[0], posArr[1]);
            }

            // Scale
            float[] scaleArr = {activeGameObject.transform.scale.x, activeGameObject.transform.scale.y};
            if (ImGui.dragFloat2("Scale", scaleArr, 0.1f)) {
                activeGameObject.transform.scale.set(scaleArr[0], scaleArr[1]);
            }

            // Rotation
            float[] rotArr = {activeGameObject.transform.rotation};
            if (ImGui.dragFloat("Rotation", rotArr, 1.0f)) {
                activeGameObject.transform.rotation = rotArr[0];
            }
        }

        // ====== Components ======
        for (Component c : activeGameObject.getAllComponents()) {
            String headerName = c.getClass().getSimpleName();
            if (ImGui.collapsingHeader(headerName)) {
                if (c instanceof SpriteRenderer) {
                    SpriteRenderer spr = (SpriteRenderer) c;

                    // Color picker
                    float[] colorArr = {spr.color.x, spr.color.y, spr.color.z, spr.color.w};
                    if (ImGui.colorEdit4("Color", colorArr)) {
                        spr.color.set(colorArr[0], colorArr[1], colorArr[2], colorArr[3]);
                        spr.setDirty();
                    }

                    // Z-Index
                    int[] zArr = {spr.zIndex};
                    if (ImGui.dragInt("Z-Index", zArr)) {
                        spr.zIndex = zArr[0];
                    }

                    if (spr.texturePath != null) {
                        ImGui.text("Texture: " + spr.texturePath);
                    } else {
                        ImGui.textDisabled("Texture: (none)");
                    }
                } else {
                    ImGui.textDisabled("(No custom inspector for " + headerName + ")");
                }
            }
        }

        ImGui.end();
    }
}
