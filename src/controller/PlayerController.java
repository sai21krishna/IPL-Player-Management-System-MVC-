package controller;

import java.util.ArrayList;
import java.util.List;

import model.Player;
import view.PlayerView;

public class PlayerController {
    private List<Player> players;
    private PlayerView view;

    public PlayerController(PlayerView view) {
        this.players = new ArrayList<>();
        this.view = view;
    }

    // Add a player
    public void addPlayer(Player player) {
        players.add(player);
        view.displayMessage("Player added: " + player.getName());
    }

    // Update stats
    public void updateStats(int id, int runs, int wickets) {
        for (Player p : players) {
            if (p.getId() == id) {
                p.setRuns(p.getRuns() + runs);
                p.setWickets(p.getWickets() + wickets);
                view.displayMessage("Stats updated for: " + p.getName());
                return;
            }
        }
        view.displayMessage("Player not found!");
    }

    // Display all players
    public void showAllPlayers() {
        view.displayAllPlayers(players);
    }

    // Search by team
    public void showPlayersByTeam(String team) {
        List<Player> teamPlayers = new ArrayList<>();
        for (Player p : players) {
            if (p.getTeam().equalsIgnoreCase(team)) {
                teamPlayers.add(p);
            }
        }
        if (teamPlayers.isEmpty()) {
            view.displayMessage("No players found for team " + team);
        } else {
            view.displayAllPlayers(teamPlayers);
        }
    }

    // Bonus: Get top scorer
    public void showTopScorer() {
        Player topScorer = null;
        for (Player p : players) {
            if (topScorer == null || p.getRuns() > topScorer.getRuns()) {
                topScorer = p;
            }
        }
        if (topScorer != null)
            view.displayMessage("Top Scorer: " + topScorer.getName() + " (" + topScorer.getRuns() + " runs)");
        else
            view.displayMessage("No players available!");
    }

    // Bonus: Get top wicket-taker
    public void showTopWicketTaker() {
        Player topBowler = null;
        for (Player p : players) {
            if (topBowler == null || p.getWickets() > topBowler.getWickets()) {
                topBowler = p;
            }
        }
        if (topBowler != null)
            view.displayMessage("Top Wicket-Taker: " + topBowler.getName() + " (" + topBowler.getWickets() + " wickets)");
        else
            view.displayMessage("No players available!");
    }
}
