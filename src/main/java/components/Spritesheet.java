package components;

import jade.Component;

import java.util.ArrayList;
import java.util.List;

public class Spritesheet extends Component {
    public String texturePath;
    public int spriteWidth = 16;
    public int spriteHeight = 16;
    private final List<String> spriteKeys = new ArrayList<>();

    public void addSprite(String key) {
        spriteKeys.add(key);
    }

    public String getSprite(int index) {
        return spriteKeys.get(index);
    }

    public int size() {
        return spriteKeys.size();
    }
}

