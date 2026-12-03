# Snake Game | Java

## 1. Project Overview

The **Snake Game** is a graphical, single-player game developed using Java Swing. The player controls a snake using keyboard arrow keys, collects food items, and increases the snake's length while earning points.

The game continuously updates the snake's movement and monitors collision conditions. The game ends when the snake collides with the boundaries of the game window or its own body.

This project was developed as part of the **Virtual Works Internship – Task 5**.

## 2. Key Features

- **Real-Time Movement:** The snake moves continuously across the game window.
- **Keyboard Controls:** Supports arrow keys for directional movement.
- **Food Generation:** Generates food at random positions.
- **Snake Growth:** Increases the snake's length whenever food is collected.
- **Score Tracking:** Updates the score based on collected food items.
- **Collision Detection:** Detects collisions with walls and the snake's own body.
- **Game Over Screen:** Displays the final score when the game ends.
- **Graphical Interface:** Provides an interactive game window using Java Swing.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical user interface |
| Java AWT | Graphics and event handling |
| Timer | Controls continuous game updates |
| KeyListener | Handles keyboard input |
| Arrays | Stores snake body coordinates |
| Random Class | Generates food positions |

## 4. Project Structure

```text
VirtualWorks-Snake-Game/
│
├── SnakeGame.java
└── README.md
```

## 5. System Requirements

- Java Development Kit (JDK)
- Visual Studio Code or any Java-supported IDE
- Windows, Linux, or macOS

## 6. Installation and Execution

**Step 1: Clone the repository**

```bash
git clone <repository-url>
```

**Step 2: Navigate to the project directory**

```bash
cd VirtualWorks-Snake-Game
```

**Step 3: Compile the Java program**

```bash
javac SnakeGame.java
```

**Step 4: Run the application**

```bash
java SnakeGame
```

## 7. Game Controls

| Key | Action |
|---|---|
| Up Arrow (↑) | Move Up |
| Down Arrow (↓) | Move Down |
| Left Arrow (←) | Move Left |
| Right Arrow (→) | Move Right |

## 8. Game Instructions

1. Launch the application to open the game window.
2. Control the snake using the keyboard arrow keys.
3. Collect the food items displayed on the screen.
4. Each food item increases the snake's length and score.
5. Avoid hitting the game boundaries or the snake's own body.
6. The game ends when a collision occurs.
7. The final score is displayed on the Game Over screen.

## 9. Learning Outcomes

This project demonstrates practical implementation of:

- Object-Oriented Programming in Java.
- GUI development using Java Swing.
- Event handling and keyboard input processing.
- Array manipulation and coordinate management.
- Random number generation.
- Timer-based game updates.
- Collision detection and game state management.

## 10. Project Information

| Category | Details |
|---|---|
| Project Name | Snake Game |
| Internship Organization | Virtual Works |
| Internship Task | Task 5 |
| Programming Language | Java |
| Framework / Library | Java Swing and AWT |
| Application Type | Desktop GUI Application |
| Game Mode | Single Player |

## 11. Author

**Durgalakshmi M**  
B.E. Computer Science and Engineering

---

*Developed as part of the Virtual Works Internship Program.*
