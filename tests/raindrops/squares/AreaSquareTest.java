package raindrops.squares;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import raindrops.DevelopmentLevel;
import raindrops.Field;
import raindrops.Player;

class AreaSquareTest {

	private AreaSquare square;
	private Field field;
	private Player owner;
	private Player visitor;

	@BeforeEach
	void setUp() {
		field = new Field("Alpine Valley");
		square = new AreaSquare("Glacier Lake", 100, new int[]{10, 20, 30, 40, 50}, field);
		owner = new Player("Owner");
		visitor = new Player("Visitor");
	}

	@Test
	void testAreaSquareInitialization() {
		assertEquals("Glacier Lake", square.getName());
		assertEquals(100, square.getPurchaseCost());
		assertFalse(square.isOwned());
		assertNull(square.getOwner());
	}

	@Test
	void testGetField() {
		assertEquals(field, square.getField());
	}

	@Test
	void testPurchase() {
		int raindropsBefore = owner.getRaindrops();
		square.purchase(owner);
		
		assertEquals(owner, square.getOwner());
		assertTrue(square.isOwned());
		assertEquals(raindropsBefore - 100, owner.getRaindrops());
		assertTrue(owner.getOwnedSquares().contains(square));
	}

	@Test
	void testInitialDevelopmentLevel() {
		assertEquals(DevelopmentLevel.UNDEVELOPED, square.getDevelopmentLevel());
	}

	@Test
	void testGetVisitCostUndeveloped() {
		assertEquals(10, square.getVisitCost());
	}

	@Test
	void testDevelopmentCostUndeveloped() {
		assertEquals(10, square.getDevelopmentCost());
	}

	@Test
	void testDevelop() {
		square.purchase(owner);
		owner.deductRaindrops(10);
		square.develop();
		assertEquals(DevelopmentLevel.PUDDLE, square.getDevelopmentLevel());
	}

	@Test
	void testVisitCostIncreaseWithDevelopment() {
		square.purchase(owner);
		assertEquals(10, square.getVisitCost());
		
		owner.deductRaindrops(10);
		square.develop();
		assertEquals(20, square.getVisitCost());
		
		owner.deductRaindrops(20);
		square.develop();
		assertEquals(30, square.getVisitCost());
	}

	@Test
	void testCannotDevelopBeyondMaxLevel() {
		square.purchase(owner);
		
		for (int i = 0; i < 4; i++) {
			owner.deductRaindrops(square.getDevelopmentCost());
			square.develop();
		}
		
		assertEquals(DevelopmentLevel.WATERSHED, square.getDevelopmentLevel());
		assertEquals(0, square.getDevelopmentCost());
	}

	@Test
	void testToString() {
		assertEquals("Glacier Lake", square.toString());
	}

	@Test
	void testDevelopmentProgression() {
		square.purchase(owner);
		owner.addRaindrops(200);
		
		assertEquals(DevelopmentLevel.UNDEVELOPED, square.getDevelopmentLevel());
		
		owner.deductRaindrops(10);
		square.develop();
		assertEquals(DevelopmentLevel.PUDDLE, square.getDevelopmentLevel());
		
		owner.deductRaindrops(20);
		square.develop();
		assertEquals(DevelopmentLevel.STREAM, square.getDevelopmentLevel());
		
		owner.deductRaindrops(30);
		square.develop();
		assertEquals(DevelopmentLevel.RIVER, square.getDevelopmentLevel());
	}

	@Test
	void testMultipleSquaresInSameField() {
		AreaSquare square2 = new AreaSquare("Snow Peak", 80, new int[]{8, 16, 24, 32, 40}, field);
		field.addArea(square2);
		
		owner.addRaindrops(100);
		square.purchase(owner);
		square2.purchase(owner);
		
		assertEquals(2, owner.getOwnedSquares().size());
		assertEquals(owner, square.getOwner());
		assertEquals(owner, square2.getOwner());
	}
}