package components;

import jade.Component;
import jade.KeyListener;
import org.joml.Vector2f;
import physics2d.components.RigidBody2D;

import static org.lwjgl.glfw.GLFW.*;

public class PlayerController extends Component {
    public enum PlayerState {
        Small,
        Big,
        Fire,
        Invincible
    }

    public float walkSpeed = 1.9f;
    public float jumpImpulse = 3.0f;
    public float jumpBoost = 1.0f;
    public float jumpTime = 0.0f;
    
    private PlayerState currentState = PlayerState.Small;
    private transient RigidBody2D rb;
    private transient StateMachine stateMachine;

    @Override
    public void start() {
        this.rb = gameObject.getComponent(RigidBody2D.class);
        this.stateMachine = gameObject.getComponent(StateMachine.class);
    }

    @Override
    public void update(float dt) {
        if (rb == null) return;
        
        Vector2f velocity = new Vector2f(rb.getRawBody().getLinearVelocity().x, rb.getRawBody().getLinearVelocity().y);
        
        float movement = 0.0f;
        if (KeyListener.get().isKeyPressed(GLFW_KEY_A) || KeyListener.get().isKeyPressed(GLFW_KEY_LEFT)) {
            movement = -walkSpeed;
        } else if (KeyListener.get().isKeyPressed(GLFW_KEY_D) || KeyListener.get().isKeyPressed(GLFW_KEY_RIGHT)) {
            movement = walkSpeed;
        }

        // Apply friction
        velocity.x = movement;

        if (KeyListener.get().isKeyPressed(GLFW_KEY_SPACE) && (velocity.y == 0.0f)) {
            velocity.y = jumpImpulse;
            jumpTime = dt;
        } else if (KeyListener.get().isKeyPressed(GLFW_KEY_SPACE) && jumpTime > 0) {
            jumpTime += dt;
            velocity.y += jumpBoost * dt;
            if (jumpTime > 0.35f) { // max jump time
                jumpTime = 0;
            }
        } else {
            jumpTime = 0;
        }

        rb.setVelocity(velocity);
        
        // FSM animations integration mockup
        if (stateMachine != null) {
            if (Math.abs(velocity.x) > 0.1f) {
                stateMachine.setState("Run");
            } else if (velocity.y != 0.0f) {
                stateMachine.setState("Jump");
            } else {
                stateMachine.setState("Idle");
            }
        }
    }
}
