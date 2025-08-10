package tictactoe;

import java.util.Scanner;

public class tictactoe {
    
    public static void main(String[] args) {
        // Create a 3x3 board
        char[][] board = new char[3][3];
        
        // Initialize the board with empty spaces
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                board[row][column] = ' ';
            }
        }
        
        // Game variables
        char currentPlayer = 'X'; // Initially starts with X
        boolean gameOver = false; // Game is not over right now
        Scanner scanner = new Scanner(System.in);
        
        // Main game loop
        while (!gameOver) {
            // Print the board
            printBoard(board);
            
            // Get player input
            System.out.print("Player " + currentPlayer + " enter row and column (0-2): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();
            
            // Check if the coordinate is empty
            if (board[row][col] == ' ') {
                // Place the element
                board[row][col] = currentPlayer;
                
                // Check if current player has won
                gameOver = hasWon(board, currentPlayer);
                
                if (gameOver) {
                    System.out.println("Player " + currentPlayer + " has won!");
                } else {
                    // Switch player
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            } else {
                System.out.println("Invalid move! Try again.");
            }
        }
        
        // Print final board
        printBoard(board);
        scanner.close();
    }
    
    // Method to print the board
    public static void printBoard(char[][] board) {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
            System.out.println("---------");
        }
    }
    
    // Method to check if a player has won
    public static boolean hasWon(char[][] board, char player) {
        // Check rows
        for (int row = 0; row < board.length; row++) {
            if (board[row][0] == player && 
                board[row][1] == player && 
                board[row][2] == player) {
                return true;
            }
        }
        
        // Check columns
        for (int col = 0; col < board[0].length; col++) {
            if (board[0][col] == player && 
                board[1][col] == player && 
                board[2][col] == player) {
                return true;
            }
        }
        
        // Check diagonals
        if (board[0][0] == player && 
            board[1][1] == player && 
            board[2][2] == player) {
            return true;
        }
        
        if (board[0][2] == player && 
            board[1][1] == player && 
            board[2][0] == player) {
            return true;
        }
        
        return false;
    }
}