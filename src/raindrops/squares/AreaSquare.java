package raindrops.squares;
import raindrops.Field;
import raindrops.Game;
import raindrops.Player;
import raindrops.DevelopmentLevel;
import java.util.Scanner;

public class AreaSquare extends Square {
	private Player owner;
	private int purchaseCost;
	private Field field;
	private DevelopmentLevel devLevel;
	private int[] visitCosts;

	public AreaSquare(String name, int purchaseCost, int[] visitCosts, Field field) {
		super(name);
		this.purchaseCost = purchaseCost;
		this.visitCosts = visitCosts;
		this.field = field;
		this.owner = null;
		this.devLevel = DevelopmentLevel.UNDEVELOPED;
	}

	public Player getOwner() {
		return owner;
	}

	public boolean isOwned() {
		return owner != null;
	}

	public int getPurchaseCost() {
		return purchaseCost;
	}

	public Field getField() {
		return field;
	}

	public DevelopmentLevel getDevelopmentLevel() {
		return devLevel;
	}

	public int getVisitCost() {
		switch (devLevel) {
		case UNDEVELOPED:
			return visitCosts[0];
		case PUDDLE:
			return visitCosts[1];
		case STREAM:
			return visitCosts[2];
		case RIVER:
			return visitCosts[3];
		default:
			return visitCosts[4];
		}
	}

	public int getDevelopmentCost() {
	    if (devLevel == DevelopmentLevel.UNDEVELOPED) {
	        return 10;
	    } else if (devLevel == DevelopmentLevel.PUDDLE) {
	        return 20;
	    } else if (devLevel == DevelopmentLevel.STREAM) {
	        return 30;
	    } else if (devLevel == DevelopmentLevel.RIVER) {
	        return 50;
	    } else {
	        return 0;
	    }
	}

	public void develop() {
		if (devLevel.isMaxLevel()) {
			System.out.println(getName() + " is already at maximum development.");
		} else {
			devLevel = devLevel.next();
			System.out.println(getName() + " has been developed to " + devLevel.getDisplayName() + " level.");
		}
	}

	public void purchase(Player player) {
	    player.deductRaindrops(purchaseCost);
	    player.addOwnedSquare(this);
	    owner = player;
	    System.out.println(player.getName() + " takes charge of " + getName() + ".");
	    System.out.println("New balance: " + player.getRaindrops() + " Raindrops.");
	}

	@Override
	public void onLand(Player player, Game game) {
		System.out.println("--------------------------------------------");
		System.out.println("You have landed on " + getName() + ".");
		System.out.println("Field: " + field.getName() + ".");

		if (owner == null) {
			System.out.println("This area is unowned.");
			System.out.println("Cost to take charge: " + purchaseCost + " Raindrops.");

			if (player.canAfford(purchaseCost)) {
				System.out.println("Would you like to take charge of this area? (y/n)");
				Scanner scanner = game.getScanner();
				
				String response = "";
				while (!response.equals("y") && !response.equals("n")) {
					response = scanner.nextLine().trim().toLowerCase();
					if (!response.equals("y") && !response.equals("n")) {
						System.out.println("Invalid input. Please enter Y or N.");
					}
				}

				if (response.equals("y")) {
					purchase(player);
				} else {
					System.out.println("You decline to take charge.");
				}
			} else {
				System.out.println("You do not have enough raindrops to take charge.");
			}
		} else if (owner == player) {
			System.out.println("You already manage this area.");
			System.out.println("Development level: " + devLevel.getDisplayName() + ".");
			System.out.println("Development cost to next level: " + getDevelopmentCost() + " Raindrops.");

			if (!devLevel.isMaxLevel() && player.canAfford(getDevelopmentCost())) {
				System.out.println("Would you like to develop this area? (y/n)");
				Scanner scanner = game.getScanner();
				
				String response = "";
				while (!response.equals("y") && !response.equals("n")) {
					response = scanner.nextLine().trim().toLowerCase();
					if (!response.equals("y") && !response.equals("n")) {
						System.out.println("Invalid input. Please enter Y or N.");
					}
				}

				if (response.equals("y")) {
					player.deductRaindrops(getDevelopmentCost());
					develop();
					System.out.println("New balance: " + player.getRaindrops() + " Raindrops.");
				} else {
					System.out.println("You decline to develop.");
				}
			}
		} else {
			int visitCost = getVisitCost();
			System.out.println("This area is managed by " + owner.getName() + ".");
			System.out.println("You must give up " + visitCost + " Raindrops.");
			player.deductRaindrops(visitCost);
			owner.addRaindrops(visitCost);
			System.out.println(player.getName() + "'s new balance: " + player.getRaindrops() + " Raindrops.");
			System.out.println(owner.getName() + "'s new balance: " + owner.getRaindrops() + " Raindrops");
		}
		System.out.println("--------------------------------------------");
	}
}
