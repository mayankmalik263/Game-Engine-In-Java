package renderer;

public class Texture {
    private static int nextId = 1;
    private final int id;
    private final String filepath;

    public Texture(String filepath) {
        this.id = nextId++;
        this.filepath = filepath;
    }

    public int getId() {
        return id;
    }

    public String getFilepath() {
        return filepath;
    }
}

