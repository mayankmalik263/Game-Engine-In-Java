package jade;

import org.joml.Matrix4f;
import org.joml.Vector2f;
import util.Settings;

public class Camera {
    private final Matrix4f projectionMatrix = new Matrix4f();
    private final Matrix4f viewMatrix = new Matrix4f();
    public final Vector2f position = new Vector2f();

    public Camera() {
        adjustProjection();
    }

    public void adjustProjection() {
        projectionMatrix.identity().ortho(
                0.0f,
                Settings.WINDOW_WIDTH,
                0.0f,
                Settings.WINDOW_HEIGHT,
                0.0f,
                100.0f
        );
    }

    public Matrix4f getProjectionMatrix() {
        return new Matrix4f(projectionMatrix);
    }

    public Matrix4f getViewMatrix() {
        return viewMatrix.identity().translate(-position.x, -position.y, 0.0f);
    }
}

