package jade;

public class KeyListener {
    private static final KeyListener INSTANCE = new KeyListener();
    private final boolean[] keyPressed = new boolean[512];

    private KeyListener() {
    }

    public static KeyListener get() {
        return INSTANCE;
    }

    public void setKeyPressed(int keyCode, boolean pressed) {
        if (keyCode >= 0 && keyCode < keyPressed.length) {
            keyPressed[keyCode] = pressed;
        }
    }

    public boolean isKeyPressed(int keyCode) {
        return keyCode >= 0 && keyCode < keyPressed.length && keyPressed[keyCode];
    }
}

