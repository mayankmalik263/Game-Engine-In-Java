package jade;

import components.PlayerController;
import components.SpriteRenderer;
import components.TurtleAI;
import components.GoombaAI;
import org.joml.Vector4f;
import physics2d.components.Box2DCollider;
import physics2d.components.RigidBody2D;

public final class Prefabs {
    private Prefabs() {
    }

    public static GameObject generateMario() {
        GameObject mario = new GameObject("Mario");
        mario.transform.position.set(2.0f, 4.0f);
        mario.transform.scale.set(0.9f, 0.9f);
        mario.addComponent(new SpriteRenderer(new Vector4f(1, 0, 0, 1), "assets/images/spritesheet.png"));
        mario.addComponent(new RigidBody2D(RigidBody2D.BodyType.DYNAMIC));
        mario.addComponent(new Box2DCollider(0.9f, 0.9f));
        mario.addComponent(new PlayerController());
        return mario;
    }

    public static GameObject generateTurtle(float x, float y) {
        GameObject turtle = new GameObject("Turtle");
        turtle.transform.position.set(x, y);
        turtle.transform.scale.set(0.9f, 0.9f);
        turtle.addComponent(new SpriteRenderer(new Vector4f(0, 1, 0, 1), "assets/images/spritesheet.png"));
        turtle.addComponent(new RigidBody2D(RigidBody2D.BodyType.DYNAMIC));
        turtle.addComponent(new Box2DCollider(0.9f, 0.9f));
        turtle.addComponent(new TurtleAI());
        return turtle;
    }

    public static GameObject generateGoomba(float x, float y) {
        GameObject goomba = new GameObject("Goomba");
        goomba.transform.position.set(x, y);
        goomba.transform.scale.set(0.9f, 0.9f);
        goomba.addComponent(new SpriteRenderer(new Vector4f(0.5f, 0.3f, 0.1f, 1), "assets/images/spritesheet.png"));
        goomba.addComponent(new RigidBody2D(RigidBody2D.BodyType.DYNAMIC));
        goomba.addComponent(new Box2DCollider(0.9f, 0.9f));
        goomba.addComponent(new GoombaAI());
        return goomba;
    }

    public static GameObject generateBlock(float x, float y) {
        GameObject block = new GameObject("Block");
        block.transform.position.set(x, y);
        block.addComponent(new SpriteRenderer(new Vector4f(0.7f, 0.4f, 0.2f, 1), null));
        block.addComponent(new RigidBody2D(RigidBody2D.BodyType.STATIC));
        block.addComponent(new Box2DCollider(1.0f, 1.0f));
        return block;
    }
}

