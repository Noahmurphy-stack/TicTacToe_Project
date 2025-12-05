package tictactoe;

import java.io.*;
import java.util.*;

public class StatsManager {
    private Map<String, PlayerStats> statsMap = new HashMap<>();

    public void loadStats(File file) {
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                statsMap.put(p[0], new PlayerStats(p[0],
                        Integer.parseInt(p[1]),
                        Integer.parseInt(p[2])));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void saveStats(File file) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (PlayerStats ps : statsMap.values()) {
                pw.println(ps.getName() + "," + ps.getWins() + "," + ps.getLosses());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public PlayerStats getPlayer(String name) {
        return statsMap.computeIfAbsent(name, PlayerStats::new);
    }

    public void recordWin(String name) {
        getPlayer(name).incrementWins();
    }

    public void recordLoss(String name) {
        getPlayer(name).incrementLosses();
    }
}
