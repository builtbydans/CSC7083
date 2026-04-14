package raindrops.squares;

import raindrops.Game;
import raindrops.Player;

public class NullSquare extends Square {
	
	public NullSquare(String name) {
		super(name);
	}
	
	@Override
	public void onLand(Player player, Game game) {
		System.out.println("--------------------------------------------");
        System.out.println("You have landed on " + getName() + ".");
        System.out.println(getName() + " stretches endlessly.");
        System.out.println("Nothing happens here. End of your turn.");
        System.out.println("--------------------------------------------");
	}
	
}