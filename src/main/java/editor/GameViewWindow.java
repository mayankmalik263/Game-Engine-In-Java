package editor;

import imgui.ImGui;
import imgui.ImVec2;
import imgui.flag.ImGuiWindowFlags;

public class GameViewWindow {
    private float aspectRatio = 16.0f / 9.0f;

    public void imgui(int textureId) {
        ImGui.begin("Game Viewport", ImGuiWindowFlags.NoScrollbar | ImGuiWindowFlags.NoScrollWithMouse);

        ImVec2 windowSize = ImGui.getContentRegionAvail();
        float windowWidth = windowSize.x;
        float windowHeight = windowSize.y;

        // Calculate the largest size that fits the aspect ratio
        float viewWidth = windowWidth;
        float viewHeight = viewWidth / aspectRatio;
        if (viewHeight > windowHeight) {
            viewHeight = windowHeight;
            viewWidth = viewHeight * aspectRatio;
        }

        // Center the viewport image in the window
        float cursorX = (windowWidth - viewWidth) * 0.5f;
        float cursorY = (windowHeight - viewHeight) * 0.5f;
        ImGui.setCursorPos(ImGui.getCursorPosX() + cursorX, ImGui.getCursorPosY() + cursorY);

        // Render the framebuffer texture. UV is flipped vertically (0,1 -> 1,0)
        ImGui.image(textureId, viewWidth, viewHeight, 0, 1, 1, 0);

        ImGui.end();
    }

    public int getWidth() {
        return 1920;
    }

    public int getHeight() {
        return 1080;
    }
}
