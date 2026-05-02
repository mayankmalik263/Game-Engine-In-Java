package physics2d.components;

import jade.Component;

public class Box2DCollider extends Component {
    public float width = 1.0f;
    public float height = 1.0f;

    public Box2DCollider() {
    }

    public Box2DCollider(float width, float height) {
        this.width = width;
        this.height = height;
    }
}

