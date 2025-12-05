package tictactoe;

public class PlayerStats {
    private String name;
    private int wins;
    private int losses;

    public PlayerStats(String name) {
        this.name = name;
        this.wins = 0;
        this.losses = 0;
    }

    public PlayerStats(String name, int wins, int losses) {
        this.name = name;
        this.wins = wins;
        this.losses = losses;
    }

    public String getName() {
        return name;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public void incrementWins() {
        wins++;
    }

    public void incrementLosses() {
        losses++;
    }
}
