package raindrops;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import raindrops.squares.AreaSquare;

public class Game {
	private List<Player> players;
	private GameBoard board;
	private Dice dice;
	private int currentPlayerIndex;

	private Scanner scanner;

	public Game(List<Player> players, GameBoard board, Dice dice) {
		this.players = players;
		this.board = board;
		this.dice = dice;
		this.currentPlayerIndex = 0;
		this.scanner = new Scanner(System.in);
	}

	// TODO: start() - main game loop
	public void start() {
		while (!isGameOver()) {
			Player currentPlayer = getCurrentPlayer();

			if (!currentPlayer.isActive()) {
				nextPlayer();
				continue;
			}

			// ask if player wants to roll or quit
			System.out.println("\n" + currentPlayer.getName() + ", would you like to roll? [Y/N]: ");
			String input = "";
			while (!input.equals("Y") && !input.equals("N")) {
				input = scanner.nextLine().trim().toUpperCase();
				if (!input.equals("Y") && !input.equals("N")) {
					System.out.println("Invalid input. Please enter Y or N.");
				}
			}

			if (input.equals("N")) {
				System.out.println("Are you sure you want to abandon the game? [Y/N]: ");
				String confirm = "";
				while (!confirm.equals("Y") && !confirm.equals("N")) {
					confirm = scanner.nextLine().trim().toUpperCase();
					if (!confirm.equals("Y") && !confirm.equals("N")) {
						System.out.println("Invalid input. Please enter Y or N.");
					}
				}
				if (confirm.equals("Y")) {
					System.out.println(currentPlayer.getName() + " has abandoned the game.");
					currentPlayer.setActive(false);
					currentPlayer.setQuit(true);
					if (isGameOver()) {
						endGame();
						return;
					}
					nextPlayer();
					continue;
				} else {
					// player changed their mind, continue their turn
					System.out.println("Okay, let's continue!");
					// fall through to playTurn()
				}
			}

			playTurn();

			// offer development after turn
			offerDevelopment(currentPlayer);

			if (isGameOver()) {
				endGame();
				return;
			}

			nextPlayer();
		}

		endGame();
	}

	public static List<Player> registerPlayers(Scanner scanner) {
		List<Player> players = new ArrayList<>();
		int numPlayers = 0;

		System.out.println("=".repeat(50));
		System.out.println("Welcome to Raindrops!");
		System.out.println("=".repeat(50));

		// get number of players
		while (numPlayers < 2 || numPlayers > 4) {
			System.out.print("How many players? (2-4): ");
			try {
				numPlayers = Integer.parseInt(scanner.nextLine().trim());
				if (numPlayers < 2 || numPlayers > 4) {
					System.out.println("Please enter a number between 2 and 4.");
				}
			} catch (NumberFormatException e) {
				System.out.println("Invalid input. Please enter a number.");
			}
		}

		// register each player
		for (int i = 1; i <= numPlayers; i++) {
			String name = "";
			boolean validName = false;

			while (!validName) {
				System.out.print("Enter name for Player " + i + ": ");
				name = scanner.nextLine().trim();

				if (name.isEmpty()) {
					System.out.println("Name cannot be empty. Please try again.");
				} else if (isNameTaken(players, name)) {
					System.out.println("That name is already taken. Please choose a different name.");
				} else {
					validName = true;
				}
			}

			players.add(new Player(name));
			System.out.println("Player " + i + ": " + name + " registered with 200 Raindrops.");
		}

		System.out.println("--------------------------------------------");
		System.out.println("All players registered. Let the game begin!");
		System.out.println("--------------------------------------------");
		return players;
	}

	/**
	 * Executes a single turn for the current active player. Handles: rolling dice,
	 * moving, landing on square, and checking for bankruptcy.
	 */
	public void playTurn() {
		Player currentPlayer = getCurrentPlayer();

		if (!currentPlayer.isActive()) {
			System.out.println(currentPlayer.getName() + " is bankrupt and out of the game.");
			nextPlayer();
			return;
		}

		System.out.println("\n" + "=".repeat(50));
		System.out.println(currentPlayer.getName() + "'s turn. Raindrops: " + currentPlayer.getRaindrops());
		System.out.println("=".repeat(50));

		// Roll dice
		dice.roll();
		System.out.println(dice.getRollSummary());

		// Move player
		currentPlayer.move(dice.getTotal(), GameBoard.BOARD_SIZE);
		System.out.println(currentPlayer.getName() + " moves to position " + currentPlayer.getPosition());

		// Land on square
		board.getSquare(currentPlayer.getPosition()).onLand(currentPlayer, this);

		// Check for bankruptcy
		if (currentPlayer.isBankrupt()) {
			System.out.println("--------------------------------------------");
			System.out.println(currentPlayer.getName() + " has gone bankrupt and is eliminated!");
			System.out.println("--------------------------------------------");
			currentPlayer.setActive(false);
		}
	}

	private void offerDevelopment(Player player) {
		for (Field field : board.getAllFields()) {
			if (field.isOwnedByPlayer(player)) {
				System.out.println("You own the full " + field.getName() + " field!");
				System.out.println("Would you like to develop an area? [Y/N]: ");

				String input = "";
				while (!input.equals("Y") && !input.equals("N")) {
					input = scanner.nextLine().trim().toUpperCase();
					if (!input.equals("Y") && !input.equals("N")) {
						System.out.println("Invalid input. Please enter Y or N.");
					}
				}

				if (input.equals("Y")) {
					List<AreaSquare> areas = field.getAreas();
					for (int i = 0; i < areas.size(); i++) {
						AreaSquare area = areas.get(i);
						System.out.println((i + 1) + ". " + area.getName() + " (current: "
								+ area.getDevelopmentLevel().getDisplayName() + ") — cost: " + area.getDevelopmentCost()
								+ " Raindrops");
					}
					System.out.print("Enter choice (1-" + areas.size() + "): ");

					int choice = -1;
					while (choice < 1 || choice > areas.size()) {
						try {
							choice = Integer.parseInt(scanner.nextLine().trim());
							if (choice < 1 || choice > areas.size()) {
								System.out.println(
										"Invalid choice. Please enter a number between 1 and " + areas.size() + ".");
							}
						} catch (NumberFormatException e) {
							System.out.println("Invalid input. Please enter a number.");
						}
					}

					AreaSquare chosen = areas.get(choice - 1);
					if (player.canAfford(chosen.getDevelopmentCost())) {
						player.deductRaindrops(chosen.getDevelopmentCost());
						chosen.develop();
						System.out.println("Raindrops remaining: " + player.getRaindrops());
					} else {
						System.out.println("You cannot afford to develop this area.");
					}
				}
			}
		}
	}

	/**
	 * Moves to the next active player in the game. Wraps around to the first player
	 * if at the end of the list. Skips inactive players.
	 */
	public void nextPlayer() {
		do {
			currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
		} while (!players.get(currentPlayerIndex).isActive() && !isGameOver());
	}

	// check if only one player remains active
	public boolean isGameOver() {
		int activePlayers = 0;
		for (Player player : players) {
			if (player.isActive()) {
				activePlayers++;
			}
		}
		return activePlayers <= 1;
	}

	// return the last active player
	public Player getWinner() {
		for (Player player : players) {
			if (player.isActive()) {
				return player;
			}
		}
		return null;
	}

	// announce winner and final state
	public void endGame() {
		System.out.println("\n" + "=".repeat(50));
		System.out.println("GAME OVER");
		System.out.println("=".repeat(50));

		Player winner = getWinner();
		if (winner != null) {
			System.out.println(
					"Winner: " + winner.getName() + " with " + winner.getRaindrops() + " Raindrops remaining!");
		}

		System.out.println("\nFinal standings:");
		System.out.println("--------------------------------------------");
		for (Player player : players) {
			if (player.isActive()) {
				System.out.println(player.getName() + ": " + player.getRaindrops() + " Raindrops — WINNER");
			} else if (player.hasQuit()) {
				System.out.println(player.getName() + ": " + player.getRaindrops() + " Raindrops — Abandoned game");
			} else {
				System.out.println(player.getName() + ": " + player.getRaindrops() + " Raindrops — Eliminated");
			}
		}
		System.out.println("--------------------------------------------");
		scanner.close();
	}

	public Scanner getScanner() {
		return scanner;
	}

	public Player getCurrentPlayer() {
		return players.get(currentPlayerIndex);
	}

	public GameBoard getBoard() {
		return board;
	}

	public Dice getDice() {
		return dice;
	}

	private static boolean isNameTaken(List<Player> players, String name) {
		for (Player player : players) {
			if (player.getName().equalsIgnoreCase(name)) {
				return true;
			}
		}
		return false;
	}
}
