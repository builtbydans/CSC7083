package raindrops.squares;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import raindrops.Game;
import raindrops.Player;

class SquareTest {

    // a concrete implementation of Square just for testing
    // since Square is abstract we can't instantiate it directly
    private Square createTestSquare(String name) {
        return new Square(name) {
            @Override
            public void onLand(Player player, Game game) {
            }
        };
    }

    @Test
    void testGetName() {
        Square square = createTestSquare("The Rocky Spring");
        assertEquals("The Rocky Spring", square.getName());
    }

    @Test
    void testToString() {
        Square square = createTestSquare("The Dry Desert");
        assertEquals("The Dry Desert", square.toString());
    }

    @Test
    void testGetNameWithDifferentNames() {
        Square square1 = createTestSquare("The Storm Clouds");
        Square square2 = createTestSquare("The Glacier Melt");
        assertEquals("The Storm Clouds", square1.getName());
        assertEquals("The Glacier Melt", square2.getName());
        assertNotEquals(square1.getName(), square2.getName());
    }
}