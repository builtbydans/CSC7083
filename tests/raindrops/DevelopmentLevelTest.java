package raindrops;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DevelopmentLevelTest {

	@Test
	void testGetDisplayName() {
		assertEquals("Undeveloped", DevelopmentLevel.UNDEVELOPED.getDisplayName());
		assertEquals("Puddle", DevelopmentLevel.PUDDLE.getDisplayName());
		assertEquals("Stream", DevelopmentLevel.STREAM.getDisplayName());
		assertEquals("River", DevelopmentLevel.RIVER.getDisplayName());
		assertEquals("Watershed", DevelopmentLevel.WATERSHED.getDisplayName());
	}

	@Test
	void testNext() {
		assertEquals(DevelopmentLevel.PUDDLE, DevelopmentLevel.UNDEVELOPED.next());
		assertEquals(DevelopmentLevel.STREAM, DevelopmentLevel.PUDDLE.next());
		assertEquals(DevelopmentLevel.RIVER, DevelopmentLevel.STREAM.next());
		assertEquals(DevelopmentLevel.WATERSHED, DevelopmentLevel.RIVER.next());
	}

	@Test
	void testNextAtMaxLevelStaysAtWatershed() {
		assertEquals(DevelopmentLevel.WATERSHED, DevelopmentLevel.WATERSHED.next());
	}

	@Test
	void testIsMaxLevel() {
		assertFalse(DevelopmentLevel.UNDEVELOPED.isMaxLevel());
		assertFalse(DevelopmentLevel.PUDDLE.isMaxLevel());
		assertFalse(DevelopmentLevel.STREAM.isMaxLevel());
		assertFalse(DevelopmentLevel.RIVER.isMaxLevel());
		assertTrue(DevelopmentLevel.WATERSHED.isMaxLevel());
	}
}