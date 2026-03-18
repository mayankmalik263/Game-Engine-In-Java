# 2D Game Engine in Java

## Project Overview

This is a **2D Game Engine** developed in Java as a course project for the **Object-Oriented Programming (OOPS)** course in Semester 4 at **UPES Dehradun**. The engine demonstrates core object-oriented programming principles and provides a foundational framework for developing 2D games.

The project showcases the practical application of OOPS concepts including **encapsulation**, **inheritance**, **polymorphism**, and **abstraction** through a modular, extensible game engine architecture.

---

## 📋 Project Objectives

- Implement a scalable 2D game engine architecture using Java
- Demonstrate core OOPS principles in a real-world application
- Create a reusable framework for 2D game development
- Implement essential game engine components (rendering, physics, input handling, entities)
- Build modular and maintainable code with clear separation of concerns

---

## 🎮 Features

### Core Engine Components
- **Game Loop**: Manages frame updates, rendering, and input processing
- **Entity Management**: Hierarchical entity system with components
- **Rendering System**: 2D graphics rendering with support for sprites and shapes
- **Physics System**: Basic collision detection and physics simulation
- **Input Handling**: Keyboard and mouse input management
- **Scene Management**: Multiple scene support for complex game environments
- **Animation System**: Sprite animation and transformation handling

### Design Patterns Implemented
- **Model-View-Controller (MVC)**: Separation of game logic and rendering
- **Component-Based Architecture**: Flexible entity composition
- **Observer Pattern**: Event-driven systems
- **Factory Pattern**: Entity and component creation
- **Singleton Pattern**: Centralized resource management

---

## 🛠️ Technology Stack

| Component | Technology |
|-----------|-----------|
| **Language** | Java 8+ |
| **Build Tool** | Maven / Gradle |
| **Graphics** | Java Swing / JavaFX / LWJGL |
| **IDE** | IntelliJ IDEA / Eclipse / VS Code |
| **Version Control** | Git |

---

## 📁 Project Structure

```
Game Engine In Java/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/gameengine/
│   │           ├── core/              # Core engine components
│   │           │   ├── Game.java
│   │           │   ├── GameLoop.java
│   │           │   └── Window.java
│   │           ├── entity/            # Entity system
│   │           │   ├── Entity.java
│   │           │   ├── Component.java
│   │           │   └── Transform.java
│   │           ├── graphics/          # Rendering system
│   │           │   ├── Renderer.java
│   │           │   ├── Sprite.java
│   │           │   └── Camera.java
│   │           ├── physics/           # Physics system
│   │           │   ├── Collider.java
│   │           │   ├── RigidBody.java
│   │           │   └── Physics.java
│   │           ├── input/             # Input handling
│   │           │   ├── InputManager.java
│   │           │   └── KeyListener.java
│   │           ├── scene/             # Scene management
│   │           │   ├── Scene.java
│   │           │   └── SceneManager.java
│   │           └── example/           # Example games/demos
│   │               └── ExampleGame.java
│   └── test/
│       └── java/                      # Unit tests
├── resources/
│   ├── sprites/                       # Game assets
│   ├── sounds/
│   └── config/
├── README.md
├── pom.xml                            # Maven configuration
└── .gitignore
```

---

## 🚀 Getting Started

### Prerequisites

- **Java Development Kit (JDK)** 8 or higher
- **Maven** or **Gradle** (optional, for dependency management)
- **Git** (for version control)

### Installation

1. **Clone the repository**:
   ```bash
   git clone <repository-url>
   cd "Game Engine In Java"
   ```

2. **Build the project** (using Maven):
   ```bash
   mvn clean compile
   ```

3. **Run the engine**:
   ```bash
   mvn exec:java -Dexec.mainClass="com.gameengine.example.ExampleGame"
   ```

### Alternative: Using IDE

1. Open the project in your IDE (IntelliJ IDEA, Eclipse, or VS Code)
2. Configure the project SDK to use JDK 8+
3. Build the project using the IDE's build tools
4. Run the main class to launch the game engine

---

## 📖 Usage Example

### Creating a Simple Game Entity

```java
// Create a game entity
Entity player = new Entity("Player");
player.addComponent(new Transform(100, 100, 50, 50));
player.addComponent(new SpriteRenderer("resources/sprites/player.png"));
player.addComponent(new RigidBody());

// Add to scene
scene.addEntity(player);
```

### Implementing Game Logic

```java
public class PlayerController extends Component {
    private Transform transform;
    private InputManager inputManager;
    
    @Override
    public void update() {
        if (inputManager.isKeyPressed(KeyEvent.VK_LEFT)) {
            transform.position.x -= 5;
        }
        if (inputManager.isKeyPressed(KeyEvent.VK_RIGHT)) {
            transform.position.x += 5;
        }
    }
}
```

---

## 🧬 OOPS Principles Demonstrated

### 1. **Encapsulation**
- Private attributes with public getter/setter methods
- Data hiding and controlled access to object state

### 2. **Inheritance**
- Component base class extended by specific component types
- Scene and Entity hierarchy

### 3. **Polymorphism**
- Method overriding in component update/render methods
- Interface-based design for flexible component types

### 4. **Abstraction**
- Abstract classes (Component, Collider) defining contracts
- Complex subsystems hidden behind simple interfaces

---

## 🧪 Testing

Run unit tests using Maven:

```bash
mvn test
```

Or using your IDE's testing tools.

---

## 💡 Key Classes

| Class | Purpose |
|-------|---------|
| `Game` | Main game class and entry point |
| `Entity` | Base class for game objects |
| `Component` | Base class for entity behaviors |
| `GameLoop` | Manages update and render cycles |
| `Renderer` | Handles all rendering operations |
| `Physics` | Physics simulation and collision detection |
| `InputManager` | Handles keyboard and mouse input |
| `Scene` | Container for entities and game logic |

---

## 📝 Course Information

- **Course**: Object-Oriented Programming (OOPS) in Java
- **Institution**: UPES Dehradun
- **Semester**: 4
- **Academic Year**: 2025-2026

---

## 🤝 Contributing

To contribute to this project:

1. Create a new branch for your feature:
   ```bash
   git checkout -b feature/your-feature-name
   ```

2. Commit your changes:
   ```bash
   git commit -m "Add your meaningful commit message"
   ```

3. Push to the branch:
   ```bash
   git push origin feature/your-feature-name
   ```

4. Create a Pull Request describing your changes

---

## 📚 Resources & References

- [Java Object-Oriented Concepts](https://docs.oracle.com/javase/tutorial/java/concepts/)
- [Design Patterns in Java](https://www.digitalocean.com/community/tutorials/java-design-patterns-example-tutorial)
- [Game Engine Architecture](https://www.gameenginebook.com/)
- [LWJGL Documentation](https://www.lwjgl.org/) (if using OpenGL)
- [JavaFX Graphics Tutorial](https://docs.oracle.com/javase/8/javafx/get-started-tutorial/jfxpub-get_started.htm)

---

## 📄 License

This project is developed as part of the OOPS course at UPES Dehradun and is available for educational purposes.

---

## 👤 Author

**Student Name**: [Your Name]  
**Roll Number**: [Your Roll Number]  
**Email**: [Your Email]  

---

## 📞 Support & Questions

For questions or issues regarding this project, please contact your course instructor or create an issue in the repository.

---

**Last Updated**: March 2026  
**Project Status**: Active Development
