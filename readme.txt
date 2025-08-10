# Java Tic-Tac-Toe Game

A simple command-line Tic-Tac-Toe game implemented in Java using basic programming concepts.

## 📋 Project Overview

This project demonstrates fundamental Java programming concepts through the implementation of the classic Tic-Tac-Toe game. Players take turns placing X's and O's on a 3x3 grid until one player wins or the game ends in a draw.

## 🎯 Learning Objectives

This project covers the following Java concepts:
- **2D Arrays**: Using a 3x3 character array to represent the game board
- **Loops**: For board initialization, game flow, and win condition checking
- **Conditional Statements**: Input validation and game logic
- **Methods**: Modular code organization with separate functions
- **Scanner Class**: Taking user input from the console
- **Boolean Logic**: Game state management and win detection

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line terminal or IDE

### Steps
1. Clone this repository:
   git clone https://github.com/edsnowde/tictactoe-java-game.git
   cd java-tictactoe
   ```

2. Compile the Java file:
   javac TicTacToe.java
   ```

3. Run the program:
   java TicTacToe
   ```

## 🎮 How to Play

1. The game starts with Player X
2. Players are prompted to enter row and column coordinates (0-2)
3. Enter coordinates as two numbers separated by space (e.g., "1 2" for row 1, column 2)
4. Players alternate turns until someone wins or the board is full
5. The game displays the winner and final board state

### Board Coordinate System
```
(0,0) | (0,1) | (0,2)
--------------------- 
(1,0) | (1,1) | (1,2)
--------------------- 
(2,0) | (2,1) | (2,2)
```

## 🏗️ Code Structure

### Main Components

1. **Board Setup**
   - 3x3 character array initialization
   - Empty spaces represented by space character (' ')

2. **Game Loop**
   - Continues until `gameOver` becomes true
   - Handles player input, validation, and turn switching

3. **Core Methods**
   - `printBoard()`: Displays the current board state
   - `hasWon()`: Checks for winning conditions (rows, columns, diagonals)

### Key Variables
- `char[][] board`: 3x3 game board
- `char currentPlayer`: Tracks current player ('X' or 'O')
- `boolean gameOver`: Game state flag
- `Scanner scanner`: Handles user input

## 🏆 Win Conditions

A player wins by getting three of their symbols in a row:
- **Horizontal**: Any complete row
- **Vertical**: Any complete column  
- **Diagonal**: Main diagonal (top-left to bottom-right) or anti-diagonal (top-right to bottom-left)

## 🔧 Possible Enhancements

- Add draw/tie detection
- Implement input validation for out-of-bounds coordinates
- Create a graphical user interface (GUI)
- Add difficulty levels with AI opponent
- Score tracking for multiple games
- Board size customization

## 🐛 Known Issues

- No validation for coordinates outside 0-2 range
- No detection for draw/tie games
- Game doesn't handle invalid input gracefully

## 📚 Educational Value

This project is excellent for beginners learning:
- Array manipulation and 2D array concepts
- Method creation and parameter passing
- Boolean logic and conditional statements
- Loop structures (for and while loops)
- Basic input/output operations
- Game state management



**Happy Coding! 🚀**