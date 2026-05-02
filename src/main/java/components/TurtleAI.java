package components;

import jade.Component;
import physics2d.components.RigidBody2D;

public class TurtleAI extends Component {
    public float patrolSpeed = 1.5f;
    public float patrolDistance = 2.0f;
    private float direction = 1.0f;
    private float startX;
    private boolean initialized;

    @Override
    public void start() {
        this.startX = gameObject.transform.position.x;
        this.initialized = true;
    }

    @Override
    public void update(float dt) {
        if (!initialized) {
            start();
        }
        RigidBody2D body = gameObject.getComponent(RigidBody2D.class);
        if (body == null) {
            return;
        }

        float delta = gameObject.transform.position.x - startX;
        if (Math.abs(delta) >= patrolDistance) {
            direction *= -1.0f;
        }
        body.velocity.x = patrolSpeed * direction;
    }
}

