package JAVA_PROGRAMS;
import java.util.Scanner;

// Class to represent the game board
class Board {
    private char[][] grid;

    public Board() {
        grid = new char[3][3];
        initialize();
    }

    public void initialize() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = '-';
            }
        }
    }

    public void display() {
        System.out.println("\nCurrent Board:");
        for (int i = 0; i < 3; i++) {
            System.out.println(grid[i][0] + " | " + grid[i][1] + " | " + grid[i][2]);
        }
    }

    public boolean placeMark(int row, int col, char mark) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3 && grid[row][col] == '-') {
            grid[row][col] = mark;
            return true;
        }
        return false;
    }

    public boolean checkWin(char mark) {
        // Rows & Columns
        for (int i = 0; i < 3; i++) {
            if ((grid[i][0] == mark && grid[i][1] == mark && grid[i][2] == mark) ||
                (grid[0][i] == mark && grid[1][i] == mark && grid[2][i] == mark)) {
                return true;
            }
        }

        // Diagonals
        if ((grid[0][0] == mark && grid[1][1] == mark && grid[2][2] == mark) ||
            (grid[0][2] == mark && grid[1][1] == mark && grid[2][0] == mark)) {
            return true;
        }

        return false;
    }

    public boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
    }
}

// Class to represent a player
class Player {
    private char mark;

    public Player(char mark) {
        this.mark = mark;
    }

    public char getMark() {
        return mark;
    }
}

// Main game class
class Game {
    private Board board;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private Scanner sc;

    public Game() {
        board = new Board();
        player1 = new Player('X');
        player2 = new Player('O');
        currentPlayer = player1;
        sc = new Scanner(System.in);
    }

    public void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    public void play() {
        while (true) {
            board.display();
            System.out.println("Player " + currentPlayer.getMark() + " turn");

            System.out.print("Enter row (0-2): ");
            int row = sc.nextInt();

            System.out.print("Enter column (0-2): ");
            int col = sc.nextInt();

            if (!board.placeMark(row, col, currentPlayer.getMark())) {
                System.out.println("Invalid move! Try again.");
                continue;
            }

            if (board.checkWin(currentPlayer.getMark())) {
                board.display();
                System.out.println("Player " + currentPlayer.getMark() + " wins!");
                break;
            }

            if (board.isDraw()) {
                board.display();
                System.out.println("It's a draw!");
                break;
            }

            switchPlayer();
        }
        sc.close();
    }
}

// Main class
public class TicTacToe{
    public static void main(String[] args) {
        Game game = new Game();
        game.play();
    }
}