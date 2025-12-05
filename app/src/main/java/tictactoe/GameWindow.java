package tictactoe;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class GameWindow extends JFrame {

    private JButton[][] buttons = new JButton[3][3];
    private JLabel statusLabel = new JLabel("Turn: X");

    private TicTacToeGame game = new TicTacToeGame();
    private StatsManager statsManager;
    private String playerX;
    private String playerO;
    private File statsFile = new File("stats.txt");

    public GameWindow() {
        super("Tic Tac Toe");

        // Load stats
        statsManager = new StatsManager();
        statsManager.loadStats(statsFile);

        // Ask for nicknames
        askForNames();

        // GUI setup
        setLayout(new BorderLayout());
        JPanel boardPanel = new JPanel(new GridLayout(3, 3));

        // Create board buttons
        Font btnFont = new Font("Arial", Font.BOLD, 40);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                JButton btn = new JButton("");
                btn.setFont(btnFont);
                btn.setFocusPainted(false);

                final int row = r, col = c;
                btn.addActionListener(e -> handleMove(row, col));

                buttons[r][c] = btn;
                boardPanel.add(btn);
            }
        }

        statusLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        add(statusLabel, BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);

        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void askForNames() {
        playerX = JOptionPane.showInputDialog(this, "Enter nickname for Player X:");
        if (playerX == null || playerX.isBlank()) playerX = "PlayerX";

        playerO = JOptionPane.showInputDialog(this, "Enter nickname for Player O:");
        if (playerO == null || playerO.isBlank()) playerO = "PlayerO";
    }

    private void handleMove(int r, int c) {
        if (!game.makeMove(r, c)) return;

        buttons[r][c].setText(String.valueOf(game.getCurrentPlayer()));

        char winner = game.checkWinner();

        if (winner != ' ') {
            handleWin(winner);
            return;
        }

        if (game.isTie()) {
            handleTie();
            return;
        }

        game.switchPlayer();
        statusLabel.setText("Turn: " + game.getCurrentPlayer());
    }

    private void handleWin(char winner) {
        String winnerName = (winner == 'X') ? playerX : playerO;
        String loserName = (winner == 'X') ? playerO : playerX;

        statsManager.recordWin(winnerName);
        statsManager.recordLoss(loserName);
        statsManager.saveStats(statsFile);

        JOptionPane.showMessageDialog(this,
                winnerName + " wins!",
                "Game Over",
                JOptionPane.INFORMATION_MESSAGE);

        askToPlayAgain();
    }

    private void handleTie() {
        JOptionPane.showMessageDialog(this,
                "It's a tie!",
                "Game Over",
                JOptionPane.INFORMATION_MESSAGE);

        askToPlayAgain();
    }

    private void askToPlayAgain() {
        int option = JOptionPane.showConfirmDialog(
                this,
                "Play again?",
                "Tic Tac Toe",
                JOptionPane.YES_NO_OPTION
        );

        if (option == JOptionPane.YES_OPTION) {
            resetGame();
        } else {
            System.exit(0);
        }
    }

    private void resetGame() {
        game.resetBoard();

        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                buttons[r][c].setText("");

        statusLabel.setText("Turn: X");
    }
}
