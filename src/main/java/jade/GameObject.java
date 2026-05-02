package jade;

import java.util.ArrayList;
import java.util.List;

public class GameObject {
    private final String name;
    public final Transform transform;
    private final List<Component> components = new ArrayList<>();

    public GameObject(String name) {
        this.name = name;
        this.transform = new Transform();
    }

    public String getName() {
        return name;
    }

    public <T extends Component> T addComponent(T component) {
        component.gameObject = this;
        components.add(component);
        return component;
    }

    public <T extends Component> T getComponent(Class<T> componentClass) {
        for (Component component : components) {
            if (componentClass.isAssignableFrom(component.getClass())) {
                return componentClass.cast(component);
            }
        }
        return null;
    }

    public <T extends Component> void removeComponent(Class<T> componentClass) {
        components.removeIf(component -> componentClass.isAssignableFrom(component.getClass()));
    }

    public void start() {
        for (Component component : components) {
            component.start();
        }
    }

    public void update(float dt) {
        for (Component component : components) {
            component.update(dt);
        }
    }

    public List<Component> getAllComponents() {
        return List.copyOf(components);
    }
}

