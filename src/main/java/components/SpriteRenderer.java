package components;

import jade.Component;
import org.joml.Vector4f;

public class SpriteRenderer extends Component {
    public Vector4f color;
    public String texturePath;
    public int zIndex = 0;
    private boolean isDirty = true;

    public SpriteRenderer(Vector4f color, String texturePath) {
        this.color = color;
        this.texturePath = texturePath;
    }

    public boolean isDirty() {
        return isDirty;
    }

    public void setClean() {
        this.isDirty = false;
    }
    
    public void setDirty() {
        this.isDirty = true;
    }
}
