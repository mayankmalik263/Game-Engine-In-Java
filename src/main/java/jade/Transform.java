package jade;

import org.joml.Vector2f;

public class Transform {
    public final Vector2f position = new Vector2f();
    public final Vector2f scale = new Vector2f(1.0f, 1.0f);
    public float rotation = 0.0f;

    public Transform copy() {
        Transform copy = new Transform();
        copy.position.set(this.position);
        copy.scale.set(this.scale);
        copy.rotation = this.rotation;
        return copy;
    }
}

