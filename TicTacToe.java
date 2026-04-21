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

    public static void main(String[] args) {
        char[][] board = initializeBoard();

        System.out.println("Welcome to Tic-Tac-Toe!");
        System.out.println();
        printBoard(board);
    }
}