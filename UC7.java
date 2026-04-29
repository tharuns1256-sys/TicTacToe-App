import java.util.Random;

public class UC7 {
    static char[] board = {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};

    public static void main(String[] args) {
        makeComputerMove();
        printBoard();
    }

    static void makeComputerMove() {
        Random random = new Random();
        int slot;
        do {
            slot = random.nextInt(9) + 1;
        } while (!isValidMove(slot));
        placeMove(slot, 'O');
    }

    static boolean isValidMove(int slot) {
        return board[slot - 1] == ' ';
    }

    static void placeMove(int slot, char symbol) {
        board[slot - 1] = symbol;
    }

    static void printBoard() {
        for (int i = 0; i < 9; i++) {
            System.out.print(board[i]);
            if ((i + 1) % 3 == 0) System.out.println();
            else System.out.print("|");
        }
    }
}