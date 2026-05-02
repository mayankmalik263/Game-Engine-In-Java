package components;

import jade.Component;
import org.joml.Vector4f;

public class SpriteRenderer extends Component {
    public final Vector4f color = new Vector4f(1, 1, 1, 1);
    public String texturePath;
    public int zIndex;

    public SpriteRenderer() {
    }

    public SpriteRenderer(Vector4f color, String texturePath) {
        this.color.set(color);
        this.texturePath = texturePath;
    }
}

