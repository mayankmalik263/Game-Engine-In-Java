package editor;

public class ImGuiLayer {
    private final GameViewWindow gameViewWindow = new GameViewWindow();
    private final SceneHierarchyWindow sceneHierarchyWindow = new SceneHierarchyWindow();
    private final PropertiesWindow propertiesWindow = new PropertiesWindow();

    public void update(float dt) {
        // Hook for Dear ImGui integration.
        if (dt < 0) {
            throw new IllegalArgumentException("Delta time cannot be negative");
        }
        gameViewWindow.getWidth();
        sceneHierarchyWindow.hashCode();
        propertiesWindow.hashCode();
    }
}

