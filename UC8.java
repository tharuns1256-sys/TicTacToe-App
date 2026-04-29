public class UC8 {

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    static char[] board = {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};

    public static void main(String[] args) {

        while (!gameOver) {

            if (isHumanTurn) {
                int slot = getUserSlot();
                if (isValidMove(slot)) {
                    placeMove(slot, 'X');
                    if (checkWin('X') || checkDraw()) {
                        gameOver = true;
                    } else {
                        isHumanTurn = false;
                    }
                }
            } else {
                makeComputerMove();
                if (checkWin('O') || checkDraw()) {
                    gameOver = true;
                } else {
                    isHumanTurn = true;
                }
            }

            printBoard();
        }
    }

    static int getUserSlot() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        return scanner.nextInt();
    }

    static boolean isValidMove(int slot) {
        return slot >= 1 && slot <= 9 && board[slot - 1] == ' ';
    }

    static void placeMove(int slot, char symbol) {
        board[slot - 1] = symbol;
    }

    static void makeComputerMove() {
        java.util.Random random = new java.util.Random();
        int slot;
        do {
            slot = random.nextInt(9) + 1;
        } while (!isValidMove(slot));
        placeMove(slot, 'O');
    }

    static boolean checkWin(char symbol) {
        return
            (board[0]==symbol && board[1]==symbol && board[2]==symbol) ||
            (board[3]==symbol && board[4]==symbol && board[5]==symbol) ||
            (board[6]==symbol && board[7]==symbol && board[8]==symbol) ||
            (board[0]==symbol && board[3]==symbol && board[6]==symbol) ||
            (board[1]==symbol && board[4]==symbol && board[7]==symbol) ||
            (board[2]==symbol && board[5]==symbol && board[8]==symbol) ||
            (board[0]==symbol && board[4]==symbol && board[8]==symbol) ||
            (board[2]==symbol && board[4]==symbol && board[6]==symbol);
    }

    static boolean checkDraw() {
        for (char c : board) {
            if (c == ' ') return false;
        }
        return true;
    }

    static void printBoard() {
        for (int i = 0; i < 9; i++) {
            System.out.print(board[i]);
            if ((i + 1) % 3 == 0) System.out.println();
            else System.out.print("|");
        }
    }
}