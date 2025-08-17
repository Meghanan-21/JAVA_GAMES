package h;
import java.util.Scanner;

public class TicTacToe {
    static char[][] board = {
        {' ', '|', ' ', '|', ' '},
        {'-', '+', '-', '+', '-'},
        {' ', '|', ' ', '|', ' '},
        {'-', '+', '-', '+', '-'},
        {' ', '|', ' ', '|', ' '}
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char currentPlayer = 'X';
        int moves = 0;

        printBoard();

        while (true) {
            System.out.print("Player " + currentPlayer + ", enter your position (1-9): ");
            int pos = sc.nextInt();

            if (pos < 1 || pos > 9) {
                System.out.println("Invalid position! Please enter 1-9.");
                continue;
            }

            if (isValidMove(pos)) {
                placeMove(pos, currentPlayer);
                printBoard();
                moves++;

                if (checkWinner(currentPlayer)) {
                    System.out.println("Player " + currentPlayer + " wins!");
                    break;
                } else if (moves == 9) {
                    System.out.println("It's a draw!");
                    break;
                }

                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            } else {
                System.out.println("Position already taken! Try again.");
            }
        }

        sc.close();
    }

    public static void printBoard() {
        for (char[] row : board) {
            for (char c : row) {
                System.out.print(c);
            }
            System.out.println();
        }
    }

    public static boolean isValidMove(int pos) {
        int[] coords = getCoords(pos);
        return board[coords[0]][coords[1]] == ' ';
    }

    public static void placeMove(int pos, char symbol) {
        int[] coords = getCoords(pos);
        board[coords[0]][coords[1]] = symbol;
    }

    public static int[] getCoords(int pos) {
        switch (pos) {
            case 1: return new int[]{0, 0};
            case 2: return new int[]{0, 2};
            case 3: return new int[]{0, 4};
            case 4: return new int[]{2, 0};
            case 5: return new int[]{2, 2};
            case 6: return new int[]{2, 4};
            case 7: return new int[]{4, 0};
            case 8: return new int[]{4, 2};
            case 9: return new int[]{4, 4};
            default: return new int[]{-1, -1};
        }
    }

    public static boolean checkWinner(char symbol) {
        // Rows
        if ((board[0][0] == symbol && board[0][2] == symbol && board[0][4] == symbol) ||
            (board[2][0] == symbol && board[2][2] == symbol && board[2][4] == symbol) ||
            (board[4][0] == symbol && board[4][2] == symbol && board[4][4] == symbol)) {
            return true;
        }
        // Columns
        if ((board[0][0] == symbol && board[2][0] == symbol && board[4][0] == symbol) ||
            (board[0][2] == symbol && board[2][2] == symbol && board[4][2] == symbol) ||
            (board[0][4] == symbol && board[2][4] == symbol && board[4][4] == symbol)) {
            return true;
        }
        // Diagonals
        if ((board[0][0] == symbol && board[2][2] == symbol && board[4][4] == symbol) ||
            (board[0][4] == symbol && board[2][2] == symbol && board[4][0] == symbol)) {
            return true;
        }
        return false;
    }
}
