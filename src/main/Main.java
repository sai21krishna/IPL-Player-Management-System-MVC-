package main;

import controller.PlayerController;
import model.Player;
import view.PlayerView;

public class Main {
    public static void main(String[] args) {
        PlayerView view = new PlayerView();
        PlayerController controller = new PlayerController(view);

        // Adding players
        controller.addPlayer(new Player(1, "Virat Kohli", "RCB", "Batsman", 500, 0));
        controller.addPlayer(new Player(2, "Jasprit Bumrah", "MI", "Bowler", 50, 25));
        controller.addPlayer(new Player(3, "MS Dhoni", "CSK", "Wicket-keeper", 300, 2));
        controller.addPlayer(new Player(4, "Hardik Pandya", "GT", "All-rounder", 400, 15));

        // Display all players
        System.out.println("\nAll Players:");
        controller.showAllPlayers();

        // Update stats
        controller.updateStats(1, 70, 0);

        // Show team-wise players
        System.out.println("\nPlayers from CSK:");
        controller.showPlayersByTeam("CSK");

        // Bonus features
        System.out.println("\nTop Scorer:");
        controller.showTopScorer();

        System.out.println("\nTop Wicket-Taker:");
        controller.showTopWicketTaker();
    }
}
