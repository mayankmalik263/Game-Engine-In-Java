package util;

import components.Spritesheet;
import renderer.Shader;
import renderer.Texture;

import java.util.HashMap;
import java.util.Map;

public final class AssetPool {
    private static final Map<String, Texture> textures = new HashMap<>();
    private static final Map<String, Shader> shaders = new HashMap<>();
    private static final Map<String, Spritesheet> spritesheets = new HashMap<>();

    private AssetPool() {
    }

    public static Texture getTexture(String filepath) {
        return textures.computeIfAbsent(filepath, Texture::new);
    }

    public static Shader getShader(String filepath) {
        return shaders.computeIfAbsent(filepath, path -> {
            Shader shader = new Shader(path);
            shader.compile();
            return shader;
        });
    }

    public static void addSpritesheet(String key, Spritesheet spritesheet) {
        spritesheets.put(key, spritesheet);
    }

    public static Spritesheet getSpritesheet(String key) {
        return spritesheets.get(key);
    }
}

