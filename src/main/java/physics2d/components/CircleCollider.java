package physics2d.components;

import jade.Component;

public class CircleCollider extends Component {
    public float radius = 0.5f;

    public CircleCollider() {
    }

    public CircleCollider(float radius) {
        this.radius = radius;
    }
}

