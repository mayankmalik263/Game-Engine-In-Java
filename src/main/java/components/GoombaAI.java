package components;

import jade.Component;
import org.joml.Vector2f;
import physics2d.components.RigidBody2D;

public class GoombaAI extends Component {
    private transient RigidBody2D rb;
    private transient StateMachine stateMachine;
    
    private float walkSpeed = 0.6f;
    private float direction = 1.0f;
    private boolean isDead = false;

    @Override
    public void start() {
        this.rb = gameObject.getComponent(RigidBody2D.class);
        this.stateMachine = gameObject.getComponent(StateMachine.class);
    }

    @Override
    public void update(float dt) {
        if (isDead) return;

        if (rb == null) return;

        Vector2f velocity = new Vector2f(rb.getRawBody().getLinearVelocity().x, rb.getRawBody().getLinearVelocity().y);
        
        // Simple patrol logic
        velocity.x = walkSpeed * direction;
        rb.setVelocity(velocity);
    }

    public void die() {
        if (!isDead) {
            isDead = true;
            if (stateMachine != null) {
                stateMachine.setState("Squashed");
            }
            if (rb != null) {
                rb.setVelocity(new Vector2f(0, 0));
                // Remove collision or body in a real scenario
            }
            // Mark for destroy
        }
    }
    
    public void reverseDirection() {
        direction *= -1;
    }
}
