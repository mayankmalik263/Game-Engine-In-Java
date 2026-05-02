package physics2d;

import jade.GameObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import physics2d.components.RigidBody2D;

class Physics2DTest {
    @Test
    void dynamicBodyShouldFallWithGravity() {
        Physics2D physics2D = new Physics2D();
        GameObject object = new GameObject("FallingObject");
        object.transform.position.y = 10.0f;
        RigidBody2D body = object.addComponent(new RigidBody2D(RigidBody2D.BodyType.DYNAMIC));
        physics2D.addRigidBody(body);

        physics2D.update(1.0f);
        Assertions.assertTrue(object.transform.position.y < 10.0f);
    }
}

