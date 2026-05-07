package physics2d;

import jade.GameObject;
import org.jbox2d.collision.shapes.PolygonShape;
import org.jbox2d.common.Vec2;
import org.jbox2d.dynamics.*;
import physics2d.components.Box2DCollider;
import physics2d.components.RigidBody2D;

public class Physics2D {
    private Vec2 gravity = new Vec2(0.0f, -10.0f);
    private World world = new World(gravity);

    private float physicsTime = 0.0f;
    private float physicsTimeStep = 1.0f / 60.0f;
    private int velocityIterations = 8;
    private int positionIterations = 3;

    public void addRigidBody(RigidBody2D rb) {
        BodyDef bodyDef = new BodyDef();
        bodyDef.position.set(rb.gameObject.transform.position.x, rb.gameObject.transform.position.y);
        bodyDef.gravityScale = rb.gravityScale;

        if (rb.bodyType == RigidBody2D.BodyType.DYNAMIC) {
            bodyDef.type = BodyType.DYNAMIC;
        } else if (rb.bodyType == RigidBody2D.BodyType.KINEMATIC) {
            bodyDef.type = BodyType.KINEMATIC;
        } else {
            bodyDef.type = BodyType.STATIC;
        }

        Body body = world.createBody(bodyDef);
        body.setUserData(rb.gameObject);
        rb.setRawBody(body);
        
        Box2DCollider boxCollider = rb.gameObject.getComponent(Box2DCollider.class);
        if (boxCollider != null) {
            PolygonShape shape = new PolygonShape();
            shape.setAsBox(boxCollider.width / 2.0f, boxCollider.height / 2.0f);

            FixtureDef fixtureDef = new FixtureDef();
            fixtureDef.shape = shape;
            fixtureDef.density = rb.mass;
            fixtureDef.friction = rb.friction;
            fixtureDef.restitution = rb.restitution;

            body.createFixture(fixtureDef);
        }
    }

    public void update(float dt) {
        physicsTime += dt;
        if (physicsTime >= 0.0f) {
            physicsTime -= physicsTimeStep;
            world.step(physicsTimeStep, velocityIterations, positionIterations);
        }
        
        // Sync body transforms to game objects
        for (Body body = world.getBodyList(); body != null; body = body.getNext()) {
            if (body.getUserData() != null) {
                GameObject go = (GameObject) body.getUserData();
                go.transform.position.set(body.getPosition().x, body.getPosition().y);
            }
        }
    }
}
