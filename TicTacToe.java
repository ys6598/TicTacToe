import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    public static char[][] initializeBoard() {
        char[][] board = new char[3][3];
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
        return board;
    }

    public static void printBoard(char[][] board) {
        System.out.println("-------------");
        for (int row = 0; row < 3; row++) {
            System.out.print("| ");
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    public static void printSlotGuide() {
        System.out.println("Slot Reference:");
        System.out.println("-------------");
        int slot = 1;
        for (int row = 0; row < 3; row++) {
            System.out.print("| ");
            for (int col = 0; col < 3; col++) {
                System.out.print(slot + " | ");
                slot++;
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    public static char[] performToss() {
        Random random    = new Random();
        int tossResult   = random.nextInt(2);
        char[] gameState = new char[3];

        if (tossResult == 0) {
            gameState[0] = '1'; gameState[1] = 'X'; gameState[2] = 'O';
            System.out.println("Toss Result: Player 1 goes first!");
        } else {
            gameState[0] = '2'; gameState[1] = 'O'; gameState[2] = 'X';
            System.out.println("Toss Result: Player 2 goes first!");
        }

        System.out.println("Player 1 Symbol: " + gameState[1]);
        System.out.println("Player 2 Symbol: " + gameState[2]);
        return gameState;
    }

    public static int getUserSlot(Scanner input, int currentPlayer) {
        System.out.print("Player " + currentPlayer + " - Enter slot (1-9): ");
        return input.nextInt();
    }

    public static int[] slotToIndex(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    public static boolean isValidMove(char[][] board, int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Invalid move! Row and column must be between 0 and 2.");
            return false;
        }

        if (board[row][col] != '-') {
            System.out.println("Invalid move! Cell is already occupied.");
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char[][] board = initializeBoard();
        System.out.println("Welcome to Tic-Tac-Toe!");
        System.out.println();
        printSlotGuide();
        System.out.println();
        printBoard(board);
        System.out.println();

        char[] gameState  = performToss();
        int currentPlayer = Character.getNumericValue(gameState[0]);
        System.out.println();

        int slot = getUserSlot(input, currentPlayer);

        int[] index = slotToIndex(slot);
        int row     = index[0];
        int col     = index[1];
        System.out.println("Slot " + slot + " maps to → Row: " + row + ", Column: " + col);

        boolean valid = isValidMove(board, row, col);
        if (valid) {
            System.out.println("Move is valid! Slot " + slot + " is available.");
        } else {
            System.out.println("Please choose a different slot.");
        }

        input.close();
    }
}