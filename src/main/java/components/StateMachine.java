package components;

import jade.Component;

import java.util.HashMap;
import java.util.Map;

public class StateMachine extends Component {
    private final Map<String, AnimationState> stateMap = new HashMap<>();
    private String currentState;

    public void addState(String name, float frameTime) {
        stateMap.put(name, new AnimationState(name, frameTime));
        if (currentState == null) {
            currentState = name;
        }
    }

    public void setState(String name) {
        if (!stateMap.containsKey(name)) {
            throw new IllegalArgumentException("Unknown animation state: " + name);
        }
        currentState = name;
    }

    public String getCurrentState() {
        return currentState;
    }

    public AnimationState getCurrentAnimationState() {
        return stateMap.get(currentState);
    }

    public record AnimationState(String name, float frameTime) {
    }
}

