package physics2d;

import org.joml.Vector2f;

public class RaycastInfo {
    public boolean hit;
    public final Vector2f point = new Vector2f();
    public final Vector2f normal = new Vector2f();
    public float distance;
}

