package renderer;

public class Shader {
    private final String filepath;
    private boolean compiled;

    public Shader(String filepath) {
        this.filepath = filepath;
    }

    public void compile() {
        this.compiled = true;
    }

    public boolean isCompiled() {
        return compiled;
    }

    public String getFilepath() {
        return filepath;
    }
}

