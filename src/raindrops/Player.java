package raindrops;
import java.util.ArrayList;
import java.util.List;
import raindrops.squares.AreaSquare;

public class Player {
	private static final int STARTING_RAINDROPS = 200;

	private String name;
	private int position;
	private int raindrops;
	private boolean active;
	private boolean hasQuit=false;
	private List<AreaSquare> ownedSquares;

	public Player(String name) {
		this.name = name;
		this.raindrops = STARTING_RAINDROPS;
		this.position = 0;
		this.active = true;
		this.ownedSquares = new ArrayList<>();
	}

	public String getName() {
		return name;
	}

	public int getPosition() {
		return position;
	}

	public int getRaindrops() {
		return raindrops;
	}

	public boolean isActive() {
		return active;
	}
	
	public void setQuit(boolean quit) {
	    this.hasQuit = quit;
	}

	public void setActive(boolean active) {
		this.active = active;
	}
	
	public boolean hasQuit() {
	    return hasQuit;
	}

	public void move(int steps, int boardSize) {
		int oldPosition = position;
		position = (position + steps) % boardSize;
		if (position < oldPosition && position != 0) {
			System.out.println("--------------------------------------------");
			System.out.println("You passed The Storm Clouds!");
			addRaindrops(20);
			System.out.println("You collect 20 Raindrops.");
			System.out.println("Raindrops remaining: " + raindrops);
			System.out.println("--------------------------------------------");
		}
	}

	public void addRaindrops(int amount) {
		raindrops += amount;
	}

	public void deductRaindrops(int amount) {
		raindrops -= amount;
		if (raindrops <= 0) {
			active = false;
		}
	}

	public void addOwnedSquare(AreaSquare square) {
		ownedSquares.add(square);
	}

	public List<AreaSquare> getOwnedSquares() {
		return ownedSquares;
	}

	public boolean canAfford(int amount) {
		return raindrops >= amount;
	}

	public boolean isBankrupt() {
		return raindrops <= 0;
	}

	public boolean ownsField(Field field) {
		return field.isOwnedByPlayer(this);
	}
}
