package jade;

import org.joml.Vector2f;

public class MouseListener {
    private static final MouseListener INSTANCE = new MouseListener();
    private final boolean[] mouseButtonPressed = new boolean[9];
    private final Vector2f screenPosition = new Vector2f();
    private final Vector2f worldPosition = new Vector2f();
    private float scrollX;
    private float scrollY;

    private MouseListener() {
    }

    public static MouseListener get() {
        return INSTANCE;
    }

    public void setPosition(float x, float y) {
        screenPosition.set(x, y);
    }

    public Vector2f getScreenPosition() {
        return new Vector2f(screenPosition);
    }

    public Vector2f getWorldPosition() {
        return new Vector2f(worldPosition);
    }

    public void setWorldPosition(float x, float y) {
        worldPosition.set(x, y);
    }

    public void setButtonPressed(int button, boolean pressed) {
        if (button >= 0 && button < mouseButtonPressed.length) {
            mouseButtonPressed[button] = pressed;
        }
    }

    public boolean isButtonDown(int button) {
        return button >= 0 && button < mouseButtonPressed.length && mouseButtonPressed[button];
    }

    public void setScroll(float xOffset, float yOffset) {
        this.scrollX = xOffset;
        this.scrollY = yOffset;
    }

    public float getScrollX() {
        return scrollX;
    }

    public float getScrollY() {
        return scrollY;
    }

    public void endFrame() {
        this.scrollX = 0.0f;
        this.scrollY = 0.0f;
    }
}

