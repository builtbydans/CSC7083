package raindrops.squares;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import raindrops.Player;

class NullSquareTest {

	@Test
	void testGetName() {
	    NullSquare square = new NullSquare("The Dry Desert");
	    assertEquals("The Dry Desert", square.getName());
	}

	@Test
	void testToString() {
	    NullSquare square = new NullSquare("The Dry Desert");
	    assertEquals("The Dry Desert", square.toString());
	}

	@Test
	void testOnLandDoesNotChangePlayerBalance() {
	    NullSquare square = new NullSquare("The Dry Desert");
	    Player player = new Player("Steve");
	    int balanceBefore = player.getRaindrops();
	    square.onLand(player, null);
	    assertEquals(balanceBefore, player.getRaindrops());
	}

}
