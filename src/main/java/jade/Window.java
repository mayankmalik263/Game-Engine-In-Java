package jade;

import jade.scenes.LevelEditorScene;
import jade.scenes.LevelScene;
import jade.scenes.Scene;
import editor.ImGuiLayer;
import renderer.Framebuffer;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL;
import util.Settings;
import util.Time;

import static org.lwjgl.glfw.Callbacks.glfwFreeCallbacks;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryUtil.NULL;

public class Window {
    private static final Window INSTANCE = new Window();
    private Scene currentScene;
    private boolean running;
    private long glfwWindow;
    private ImGuiLayer imGuiLayer;
    private Framebuffer framebuffer;
    
    private Window() {}
    
    public static Window get() { return INSTANCE; }
    
    public void run() {
        if (running) return;
        initWindow();
        changeScene(0);
        running = true;
        loop();
        
        imGuiLayer.destroy();
        glfwFreeCallbacks(glfwWindow);
        glfwDestroyWindow(glfwWindow);
        glfwTerminate();
        GLFWErrorCallback cb = glfwSetErrorCallback(null);
        if (cb != null) cb.free();
    }
    
    public static void changeScene(int scene) {
        if (scene == 0) {
            INSTANCE.currentScene = new LevelEditorScene();
        } else {
            INSTANCE.currentScene = new LevelScene();
        }
        INSTANCE.currentScene.init();
        INSTANCE.currentScene.start();
    }
    
    private void initWindow() {
        GLFWErrorCallback.createPrint(System.err).set();
        
        if (!glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }
        
        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        glfwWindowHint(GLFW_MAXIMIZED, GLFW_TRUE);
        
        glfwWindow = glfwCreateWindow(Settings.WINDOW_WIDTH, Settings.WINDOW_HEIGHT, Settings.WINDOW_TITLE, NULL, NULL);
        if (glfwWindow == NULL) {
            throw new RuntimeException("Failed to create the GLFW window");
        }
        
        glfwSetCursorPosCallback(glfwWindow, (window, xpos, ypos) -> {
            MouseListener.get().setPosition((float)xpos, (float)ypos);
        });
        glfwSetMouseButtonCallback(glfwWindow, (window, button, action, mods) -> {
            MouseListener.get().setButtonPressed(button, action == GLFW_PRESS);
        });
        glfwSetScrollCallback(glfwWindow, (window, xOffset, yOffset) -> {
            MouseListener.get().setScroll((float)xOffset, (float)yOffset);
        });
        glfwSetKeyCallback(glfwWindow, (window, key, scancode, action, mods) -> {
            if (key == GLFW_KEY_UNKNOWN) return;
            KeyListener.get().setKeyPressed(key, action != GLFW_RELEASE);
        });
        
        glfwMakeContextCurrent(glfwWindow);
        glfwSwapInterval(1); // v-sync
        glfwShowWindow(glfwWindow);
        GL.createCapabilities();
        
        glEnable(GL_BLEND);
        glBlendFunc(GL_SRC_ALPHA, GL_ONE_MINUS_SRC_ALPHA);

        // Create the framebuffer for off-screen rendering
        framebuffer = new Framebuffer(1920, 1080);

        imGuiLayer = new ImGuiLayer();
        imGuiLayer.init(glfwWindow);
    }
    
    private void loop() {
        float beginTime = (float)glfwGetTime();
        float endTime;
        float dt = -1.0f;
        
        while (!glfwWindowShouldClose(glfwWindow) && running) {
            glfwPollEvents();
            
            if (dt >= 0) {
                // ===== Pass 1: Render the scene into the Framebuffer =====
                framebuffer.bind();
                glClearColor(0.15f, 0.15f, 0.15f, 1.0f);
                glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
                glViewport(0, 0, 1920, 1080);

                currentScene.update(dt);

                framebuffer.unbind();

                // ===== Pass 2: Render ImGui editor with the FBO texture =====
                glClearColor(0.1f, 0.1f, 0.1f, 1.0f);
                glClear(GL_COLOR_BUFFER_BIT);

                imGuiLayer.update(dt, currentScene, framebuffer.getTextureId());
            }
            
            glfwSwapBuffers(glfwWindow);
            
            endTime = (float)glfwGetTime();
            dt = endTime - beginTime;
            beginTime = endTime;
            MouseListener.get().endFrame();
        }
    }
    
    public Scene getCurrentScene() {
        return currentScene;
    }
    
    public void stop() {
        running = false;
    }
}
