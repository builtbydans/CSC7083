package raindrops.squares;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import raindrops.Player;

class StartSquareTest {

	private StartSquare startSquare;
    private Player player;

    @BeforeEach
    void setUp() {
        startSquare = new StartSquare("The Storm Clouds");
        player = new Player("Steve");
    }

    @Test
    void testGetName() {
        assertEquals("The Storm Clouds", startSquare.getName());
    }

    @Test
    void testToString() {
        assertEquals("The Storm Clouds", startSquare.toString());
    }

    @Test
    void testOnLandAwardsRaindrops() {
        int balanceBefore = player.getRaindrops();
        startSquare.onLand(player, null); // null for game — not needed in StartSquare
        assertEquals(balanceBefore + 20, player.getRaindrops());
    }

    @Test
    void testOnLandAwardsCorrectAmount() {
        startSquare.onLand(player, null);
        assertEquals(220, player.getRaindrops());
    }

    @Test
    void testOnLandMultipleTimes() {
        startSquare.onLand(player, null);
        startSquare.onLand(player, null);
        assertEquals(240, player.getRaindrops());
    }

}