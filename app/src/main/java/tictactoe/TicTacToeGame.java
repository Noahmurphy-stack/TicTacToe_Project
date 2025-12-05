package tictactoe;

public class TicTacToeGame {
    private char[][] board = new char[3][3];
    private char currentPlayer = 'X';

    public TicTacToeGame() {
        resetBoard();
    }

    public void resetBoard() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                board[r][c] = ' ';
        currentPlayer = 'X';
    }

    public char getCurrentPlayer() {
        return currentPlayer;
    }

    public boolean makeMove(int r, int c) {
        if (board[r][c] != ' ') return false;
        board[r][c] = currentPlayer;
        return true;
    }

    public void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    public char checkWinner() {
        // rows
        for (int r = 0; r < 3; r++)
            if (board[r][0] != ' ' && 
                board[r][0] == board[r][1] && 
                board[r][1] == board[r][2])
                return board[r][0];

        // cols
        for (int c = 0; c < 3; c++)
            if (board[0][c] != ' ' &&
                board[0][c] == board[1][c] &&
                board[1][c] == board[2][c])
                return board[0][c];

        // diagonals
        if (board[1][1] != ' ' &&
            ((board[0][0] == board[1][1] && board[1][1] == board[2][2]) ||
             (board[0][2] == board[1][1] && board[1][1] == board[2][0])))
            return board[1][1];

        return ' ';
    }

    public boolean isTie() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (board[r][c] == ' ')
                    return false;
        return true;
    }
}
