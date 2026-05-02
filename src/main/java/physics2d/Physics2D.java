package physics2d;

import org.joml.Vector2f;
import physics2d.components.RigidBody2D;

import java.util.ArrayList;
import java.util.List;

public class Physics2D {
    private final List<RigidBody2D> rigidBodies = new ArrayList<>();
    private final Vector2f gravity = new Vector2f(0.0f, -9.8f);

    public void addRigidBody(RigidBody2D rigidBody2D) {
        rigidBodies.add(rigidBody2D);
    }

    public void update(float dt) {
        for (RigidBody2D rigidBody : rigidBodies) {
            if (rigidBody.gameObject == null || rigidBody.bodyType != RigidBody2D.BodyType.DYNAMIC) {
                continue;
            }

            rigidBody.velocity.add(gravity.x * rigidBody.gravityScale * dt, gravity.y * rigidBody.gravityScale * dt);
            rigidBody.gameObject.transform.position.add(rigidBody.velocity.x * dt, rigidBody.velocity.y * dt);
        }
    }
}

