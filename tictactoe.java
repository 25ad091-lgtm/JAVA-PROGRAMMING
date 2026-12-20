import java.util.Scanner;
public class tictactoe {
    static char[][] board = {
        {'1','2','3'},
        {'4','5','6'},
        {'7','8','9'}
    };
    static void displayBoard() {
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
    static boolean checkWinner() {
        for(int i = 0; i < 3; i++) {
            if(board[i][0] == board[i][1] &&
               board[i][1] == board[i][2])
                return true;

            if(board[0][i] == board[1][i] &&
               board[1][i] == board[2][i])
                return true;
        }

        if(board[0][0] == board[1][1] &&
           board[1][1] == board[2][2])
            return true;

        if(board[0][2] == board[1][1] &&
           board[1][1] == board[2][0])
            return true;

        return false;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char player = 'X';

        for(int turn = 1; turn <= 9; turn++) {

            displayBoard();

            System.out.println("Player " + player + " enter position:");
            int pos = sc.nextInt();

            int row = (pos - 1) / 3;
            int col = (pos - 1) % 3;

            if(pos < 1 || pos > 9 ||
               board[row][col] == 'X' ||
               board[row][col] == 'O') {
                System.out.println("Invalid position!");
                turn--;
                continue;
            }

            board[row][col] = player;

            if(checkWinner()) {
                displayBoard();
                System.out.println("Player " + player + " wins!");
                break;
            }

            if(player == 'X')
                player = 'O';
            else
                player = 'X';

            if(turn == 9) {
                displayBoard();
                System.out.println("Match Draw!");
            }
        }

        sc.close();
    }
}
    

