package raindrops;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        List<Player> players = Game.registerPlayers(scanner);
        
        GameBoard board = new GameBoard();
        Dice dice = new Dice();
        
        Game game = new Game(players, board, dice);
        game.start();
    }
}