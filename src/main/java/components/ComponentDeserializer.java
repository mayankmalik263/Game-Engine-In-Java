package components;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import jade.Component;
import physics2d.components.Box2DCollider;
import physics2d.components.CircleCollider;
import physics2d.components.RigidBody2D;

import java.lang.reflect.Type;
import java.util.Map;

public class ComponentDeserializer implements JsonDeserializer<Component> {
    private static final Map<String, Class<? extends Component>> TYPES = Map.of(
            "SpriteRenderer", SpriteRenderer.class,
            "Spritesheet", Spritesheet.class,
            "StateMachine", StateMachine.class,
            "PlayerController", PlayerController.class,
            "TurtleAI", TurtleAI.class,
            "RigidBody2D", RigidBody2D.class,
            "Box2DCollider", Box2DCollider.class,
            "CircleCollider", CircleCollider.class
    );

    @Override
    public Component deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        JsonObject object = json.getAsJsonObject();
        String type = object.get("type").getAsString();
        JsonElement data = object.get("data");
        Class<? extends Component> componentClass = TYPES.get(type);
        if (componentClass == null) {
            throw new JsonParseException("Unknown component type: " + type);
        }
        return context.deserialize(data, componentClass);
    }
}

