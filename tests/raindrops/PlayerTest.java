package raindrops;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import raindrops.squares.AreaSquare;

class PlayerTest {

	private Player player;
	private Field field;
	private AreaSquare area;

	@BeforeEach
	void setUp() {
		player = new Player("Alice");
		field = new Field("Mountain Springs");
		area = new AreaSquare("Alpine Lake", 40, new int[]{4, 8, 16, 28, 40}, field);
		field.addArea(area);
	}

	@Test
	void testPlayerInitialization() {
		assertEquals("Alice", player.getName());
		assertEquals(200, player.getRaindrops());
		assertEquals(0, player.getPosition());
		assertTrue(player.isActive());
	}

	@Test
	void testAddRaindrops() {
		player.addRaindrops(50);
		assertEquals(250, player.getRaindrops());
	}

	@Test
	void testDeductRaindrops() {
		player.deductRaindrops(50);
		assertEquals(150, player.getRaindrops());
	}

	@Test
	void testDeductRaindropsDeactivatesPlayer() {
		player.deductRaindrops(200);
		assertFalse(player.isActive());
	}

	@Test
	void testCanAfford() {
		assertTrue(player.canAfford(100));
		assertTrue(player.canAfford(200));
		assertFalse(player.canAfford(250));
	}

	@Test
	void testIsBankrupt() {
		assertFalse(player.isBankrupt());
		player.deductRaindrops(200);
		assertTrue(player.isBankrupt());
	}

	@Test
	void testMove() {
		player.move(5, 40);
		assertEquals(5, player.getPosition());
		player.move(10, 40);
		assertEquals(15, player.getPosition());
	}

	@Test
	void testMoveWithWrapping() {
		player.move(35, 40);
		player.move(10, 40);
		assertEquals(5, player.getPosition());
	}

	@Test
	void testAddOwnedSquare() {
		player.addOwnedSquare(area);
		assertEquals(1, player.getOwnedSquares().size());
		assertTrue(player.getOwnedSquares().contains(area));
	}

	@Test
	void testSetQuit() {
		assertFalse(player.hasQuit());
		player.setQuit(true);
		assertTrue(player.hasQuit());
	}

	@Test
	void testSetActive() {
		assertTrue(player.isActive());
		player.setActive(false);
		assertFalse(player.isActive());
	}

	@Test
	void testMovePassingStartGivesBoundRaindrops() {
		player.move(35, 40);
		int raindropsBefore = player.getRaindrops();
		player.move(10, 40);
		assertEquals(raindropsBefore + 20, player.getRaindrops());
	}

	@Test
	void testOwnsField() {
		assertFalse(player.ownsField(field));
		area.purchase(player);
		assertTrue(player.ownsField(field));
	}
}