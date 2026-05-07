package physics2d.components;

import jade.Component;
import org.jbox2d.dynamics.Body;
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
    
    // Kept for backward compatibility in PlayerController before migration
    public final Vector2f velocity = new Vector2f();
    public boolean onGround;

    private transient Body rawBody = null;

    public RigidBody2D() {
    }

    public RigidBody2D(BodyType bodyType) {
        this.bodyType = bodyType;
    }

    public void setRawBody(Body body) {
        this.rawBody = body;
    }

    public Body getRawBody() {
        return rawBody;
    }
    
    public void setVelocity(Vector2f velocity) {
        if (rawBody != null) {
            rawBody.setLinearVelocity(new org.jbox2d.common.Vec2(velocity.x, velocity.y));
        }
        this.velocity.set(velocity);
    }
    
    public void addVelocity(Vector2f velocity) {
        if (rawBody != null) {
            org.jbox2d.common.Vec2 vel = rawBody.getLinearVelocity();
            rawBody.setLinearVelocity(new org.jbox2d.common.Vec2(vel.x + velocity.x, vel.y + velocity.y));
        }
        this.velocity.add(velocity);
    }
}
