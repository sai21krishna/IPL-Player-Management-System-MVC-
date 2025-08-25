package view;

import java.util.List;

import model.Player;

public class PlayerView {

    public void displayPlayer(Player player) {
        System.out.println(player);
    }

    public void displayAllPlayers(List<Player> players) {
        for (Player p : players) {
            System.out.println(p);
        }
    }

    public void displayMessage(String msg) {
        System.out.println(msg);
    }
}
