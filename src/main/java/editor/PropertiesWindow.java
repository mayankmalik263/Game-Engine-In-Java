package editor;

import jade.Component;
import jade.GameObject;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;

public class PropertiesWindow {
    public Map<String, Object> inspect(GameObject gameObject) {
        Map<String, Object> values = new LinkedHashMap<>();
        for (Component component : gameObject.getAllComponents()) {
            for (Field field : component.getClass().getFields()) {
                try {
                    values.put(component.getClass().getSimpleName() + "." + field.getName(), field.get(component));
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException("Failed to inspect field: " + field.getName(), e);
                }
            }
        }
        return values;
    }
}

