package editor;

import imgui.ImGui;
import imgui.ImGuiIO;
import imgui.flag.ImGuiConfigFlags;
import imgui.flag.ImGuiDockNodeFlags;
import imgui.flag.ImGuiStyleVar;
import imgui.flag.ImGuiWindowFlags;
import imgui.gl3.ImGuiImplGl3;
import imgui.glfw.ImGuiImplGlfw;
import jade.GameObject;
import jade.scenes.Scene;

public class ImGuiLayer {
    private final ImGuiImplGlfw imGuiGlfw = new ImGuiImplGlfw();
    private final ImGuiImplGl3 imGuiGl3 = new ImGuiImplGl3();

    private final GameViewWindow gameViewWindow = new GameViewWindow();
    private final SceneHierarchyWindow sceneHierarchyWindow = new SceneHierarchyWindow();
    private final PropertiesWindow propertiesWindow = new PropertiesWindow();

    public void init(long glfwWindow) {
        ImGui.createContext();

        final ImGuiIO io = ImGui.getIO();
        io.addConfigFlags(ImGuiConfigFlags.DockingEnable);

        ImGui.styleColorsDark();

        imGuiGlfw.init(glfwWindow, true);
        imGuiGl3.init("#version 330 core");
    }

    public void update(float dt, Scene currentScene, int gameViewTextureId) {
        imGuiGlfw.newFrame();
        ImGui.newFrame();

        // Create the full-screen dockspace
        ImGui.dockSpaceOverViewport(ImGui.getMainViewport(), ImGuiDockNodeFlags.None);

        // === Menu Bar ===
        if (ImGui.beginMainMenuBar()) {
            if (ImGui.beginMenu("File")) {
                if (ImGui.menuItem("Save Scene")) {
                    currentScene.saveToFile("level.json");
                }
                if (ImGui.menuItem("Load Scene")) {
                    currentScene.loadFromFile("level.json");
                }
                ImGui.separator();
                if (ImGui.menuItem("Exit")) {
                    System.exit(0);
                }
                ImGui.endMenu();
            }
            if (ImGui.beginMenu("GameObject")) {
                if (ImGui.menuItem("Create Empty")) {
                    currentScene.addGameObjectToScene(
                            new GameObject("GameObject_" + currentScene.getGameObjects().size())
                    );
                }
                ImGui.endMenu();
            }
            ImGui.endMainMenuBar();
        }

        // === Game Viewport ===
        gameViewWindow.imgui(gameViewTextureId);

        // === Scene Hierarchy ===
        GameObject selected = sceneHierarchyWindow.imgui(currentScene);

        // === Properties / Inspector ===
        propertiesWindow.imgui(selected);

        // === Engine Info ===
        ImGui.begin("Engine Info");
        ImGui.text("Jade 2D Engine v1.0");
        ImGui.separator();
        ImGui.text(String.format("FPS: %d", (int)(1.0f / dt)));
        ImGui.text(String.format("Frame Time: %.2f ms", dt * 1000.0f));
        ImGui.text(String.format("GameObjects: %d", currentScene.getGameObjects().size()));
        ImGui.end();

        ImGui.render();
        imGuiGl3.renderDrawData(ImGui.getDrawData());
    }

    public void destroy() {
        imGuiGl3.dispose();
        imGuiGlfw.dispose();
        ImGui.destroyContext();
    }
}
