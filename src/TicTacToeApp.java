import java.util.Scanner;

public class TicTacToeApp {
    public static void main(String[] args) {
        TicTacToe ticTacToe = new TicTacToe();
        Scanner input = new Scanner(System.in);

        ticTacToe.printBoard();

        while (true) {
            // Player X Turn
            System.out.println("Player X, enter move (row and col 0-3): ");
            int row = input.nextInt();
            int col = input.nextInt();

            while (!ticTacToe.isValidMove(row, col)) {
                System.out.print("Invalid move! Try again: ");
                row = input.nextInt();
                col = input.nextInt();
            }

            ticTacToe.placePiece('X', row, col);
            ticTacToe.printBoard();

            if (ticTacToe.isWin('X')) {
                System.out.println("Player X wins!");
                break;
            }
            if (ticTacToe.isDraw()) {
                System.out.println("It's a draw!");
                break;
            }

            // Player O Turn
            System.out.println("Player O, enter move (row and col 0-3): ");
            row = input.nextInt();
            col = input.nextInt();

            while (!ticTacToe.isValidMove(row, col)) {
                System.out.println("Invalid move! Try again: ");
                row = input.nextInt();
                col = input.nextInt();
            }

            ticTacToe.placePiece('O', row, col);
            ticTacToe.printBoard();

            if (ticTacToe.isWin('O')) {
                System.out.println("Player O wins!");
                break;
            }
            if (ticTacToe.isDraw()) {
                System.out.println("It's a draw!");
                break;
            }
        }
        input.close();
    }
}