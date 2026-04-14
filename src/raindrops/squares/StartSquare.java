package raindrops.squares;

import raindrops.Game;
import raindrops.Player;

public class StartSquare extends Square {
	
	private static final int RAINDROPS_AWARDED=20;
	
	public StartSquare(String name) {
		super(name);
	}
	
	@Override
	public void onLand(Player player, Game game) {
		player.addRaindrops(RAINDROPS_AWARDED);
		System.out.println("--------------------------------------------");
		System.out.println("You have landed on " + getName() + "!");
	    System.out.println(getName() + " replenishes your supply.");
	    System.out.println("You collect " + RAINDROPS_AWARDED + " Raindrops.");
        System.out.println("Raindrops remaining: " + player.getRaindrops());
        System.out.println("--------------------------------------------");
	}
	
}