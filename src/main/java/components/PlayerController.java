package components;

import jade.Component;
import jade.KeyListener;
import physics2d.components.RigidBody2D;

public class PlayerController extends Component {
    public float walkSpeed = 4.0f;
    public float jumpImpulse = 7.5f;

    @Override
    public void update(float dt) {
        RigidBody2D body = gameObject.getComponent(RigidBody2D.class);
        if (body == null) {
            return;
        }

        float movement = 0.0f;
        if (KeyListener.get().isKeyPressed(65)) { // A
            movement -= walkSpeed;
        }
        if (KeyListener.get().isKeyPressed(68)) { // D
            movement += walkSpeed;
        }

        body.velocity.x = movement;
        if (KeyListener.get().isKeyPressed(32)) { // Space
            body.velocity.y = jumpImpulse;
        }
    }
}

