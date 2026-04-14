package raindrops.squares;

import raindrops.Game;
import raindrops.Player;

public abstract class Square {
	
	private String name;
	
	public Square(String name) {
		this.name=name;
	}
	
	// getters	
	public String getName() {
		return name;
	}
	
	public abstract void onLand(Player player, Game game);
	
	@Override
	public String toString() {
		return name;
	}
	
}