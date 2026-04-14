package raindrops;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DiceTest {

	private Dice dice;

	@BeforeEach
	void setUp() {
		dice = new Dice();
	}

	@Test
	void testRollProducesValidDieValues() {
		dice.roll();
		assertTrue(dice.getLastRoll1() >= 1 && dice.getLastRoll1() <= 6);
		assertTrue(dice.getLastRoll2() >= 1 && dice.getLastRoll2() <= 6);
	}

	@Test
	void testGetLastRoll1() {
		dice.roll();
		int roll1 = dice.getLastRoll1();
		assertEquals(roll1, dice.getLastRoll1());
	}

	@Test
	void testGetLastRoll2() {
		dice.roll();
		int roll2 = dice.getLastRoll2();
		assertEquals(roll2, dice.getLastRoll2());
	}

	@Test
	void testGetTotalReturnsSum() {
		dice.roll();
		int roll1 = dice.getLastRoll1();
		int roll2 = dice.getLastRoll2();
		assertEquals(roll1 + roll2, dice.getTotal());
	}

	@Test
	void testGetTotalWithinRange() {
		for (int i = 0; i < 50; i++) {
			dice.roll();
			int total = dice.getTotal();
			assertTrue(total >= 2 && total <= 12);
		}
	}

	@Test
	void testGetRollSummaryFormat() {
		dice.roll();
		String summary = dice.getRollSummary();
		assertTrue(summary.contains("You rolled a"));
		assertTrue(summary.contains("and a"));
		assertTrue(summary.contains("Total:"));
	}

	@Test
	void testGetRollSummaryContent() {
		dice.roll();
		int roll1 = dice.getLastRoll1();
		int roll2 = dice.getLastRoll2();
		int total = dice.getTotal();
		
		String expected = "You rolled a " + roll1 + " and a " + roll2 + 
			" (Total: " + total + ")";
		assertEquals(expected, dice.getRollSummary());
	}

	@Test
	void testMultipleRolls() {
		dice.roll();
		int firstRoll1 = dice.getLastRoll1();
		
		dice.roll();
		int secondRoll1 = dice.getLastRoll1();
		
		assertTrue(secondRoll1 >= 1 && secondRoll1 <= 6);
	}

	@Test
	void testDiceNeverProducesZero() {
		for (int i = 0; i < 50; i++) {
			dice.roll();
			assertNotEquals(0, dice.getLastRoll1());
			assertNotEquals(0, dice.getLastRoll2());
		}
	}

	@Test
	void testDiceNeverExceedsSix() {
		for (int i = 0; i < 50; i++) {
			dice.roll();
			assertTrue(dice.getLastRoll1() <= 6);
			assertTrue(dice.getLastRoll2() <= 6);
		}
	}
}