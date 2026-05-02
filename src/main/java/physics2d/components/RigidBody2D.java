package physics2d.components;

import jade.Component;
import org.joml.Vector2f;

public class RigidBody2D extends Component {
    public enum BodyType {
        STATIC,
        DYNAMIC,
        KINEMATIC
    }

    public BodyType bodyType = BodyType.STATIC;
    public float mass = 1.0f;
    public float gravityScale = 1.0f;
    public float friction = 0.2f;
    public float restitution = 0.0f;
    public final Vector2f velocity = new Vector2f();

    public RigidBody2D() {
    }

    public RigidBody2D(BodyType bodyType) {
        this.bodyType = bodyType;
    }
}

