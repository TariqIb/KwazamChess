# ♟ Kwazam Chess

![Language](https://img.shields.io/badge/Language-Java-blue)
![Project](https://img.shields.io/badge/Project-Kwazam_Chess-red)

Kwazam Chess is a GUI-based Java application that reimagines traditional chess with new rules, custom pieces, and dynamic transformations. The game is designed for two human players to compete on a 5×8 chessboard.

The project uses Object-Oriented Programming principles and follows the Model-View-Controller (MVC) design pattern to separate game logic and graphical user interface.

📋 Game Overview
Board: 5 rows × 8 columns

Two Human Players: No AI player.

Pieces and Movements:

Ram: Moves forward one step. Reverses direction when reaching the board edge.

Biz: Moves in an 'L' shape (like a knight in traditional chess). Can skip over other pieces.

Tor: Moves orthogonally any distance. Transforms into Xor after 2 turns.

Xor: Moves diagonally any distance. Transforms back into Tor after 2 turns.

Sau: Moves one step in any direction. Capturing the opponent's Sau wins the game.

Transformations:

Every 2 full turns (one move by each player), all Tors become Xors and vice versa.

🚀 Features
GUI Interface:

Resizable window.

Flipping the board after each player’s turn.

User-friendly menus.

Save and Load game functions with human-readable text files.

Object-Oriented Design:

Use of inheritance, polymorphism, composition, and aggregation.

All game logic is separated into model classes.

GUI and controller classes handle user interactions without touching core logic.

Design Patterns:

Model-View-Controller (MVC): Complete separation between logic and GUI.

Singleton: Ensures a single instance of key classes (e.g., Game Manager).

Template Method: Defines the skeleton for piece movement behavior.

Other Patterns: Additional patterns may be applied where suitable.

🛠️ Technologies Used
Java (JDK 11+)

Java Swing (for GUI)

Custom Data Structures (No external libraries used for internal logic)

📄 User Manual
Launch the game.

Each player takes turns moving a piece.

Click on a piece to select, then click a target square to move.

Pieces transform automatically after every two turns.

Save the game anytime via the menu.

Flip the board automatically after each player’s move for easy play.

Victory Condition: Capture the opponent’s Sau.



![image](https://github.com/user-attachments/assets/02b9b374-d2cd-498f-9cca-7c8aff25ef79)



