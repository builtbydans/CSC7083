package raindrops;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import raindrops.squares.AreaSquare;

class FieldTest {

    private Field field;
    private Player player1;
    private Player player2;
    private AreaSquare area1;
    private AreaSquare area2;
    private AreaSquare area3;

    @BeforeEach
    void setUp() {
        field = new Field("Mountain Springs");
        player1 = new Player("Steve");
        player2 = new Player("Danish");

        area1 = new AreaSquare("The Glacier Melt", 40, new int[]{4, 8, 16, 28, 40}, field);
        area2 = new AreaSquare("The Rocky Spring", 40, new int[]{4, 8, 16, 28, 40}, field);
        area3 = new AreaSquare("The Snow Basin", 40, new int[]{4, 8, 16, 28, 40}, field);

        field.addArea(area1);
        field.addArea(area2);
        field.addArea(area3);
    }

    @Test
    void testGetName() {
        assertEquals("Mountain Springs", field.getName());
    }

    @Test
    void testToString() {
        assertEquals("Mountain Springs", field.toString());
    }

    @Test
    void testGetAreas() {
        assertEquals(3, field.getAreas().size());
    }

    @Test
    void testAddArea() {
        Field newField = new Field("River Networks");
        AreaSquare newArea = new AreaSquare("The Winding Delta", 50, new int[]{6, 12, 22, 36, 50}, newField);
        newField.addArea(newArea);
        assertEquals(1, newField.getAreas().size());
    }

    @Test
    void testGetOwnerWhenEmpty() {
        Field emptyField = new Field("Empty Field");
        assertNull(emptyField.getOwner());
    }

    @Test
    void testGetOwnerWhenUnowned() {
        assertNull(field.getOwner());
    }

    @Test
    void testGetOwnerWhenFullyOwned() {
        area1.purchase(player1);
        area2.purchase(player1);
        area3.purchase(player1);
        assertEquals(player1, field.getOwner());
    }

    @Test
    void testGetOwnerWhenSplitBetweenPlayers() {
        area1.purchase(player1);
        area2.purchase(player2);
        area3.purchase(player1);
        assertNull(field.getOwner());
    }

    @Test
    void testIsOwnedByPlayerWhenFullyOwned() {
        area1.purchase(player1);
        area2.purchase(player1);
        area3.purchase(player1);
        assertTrue(field.isOwnedByPlayer(player1));
    }

    @Test
    void testIsOwnedByPlayerWhenPartiallyOwned() {
        area1.purchase(player1);
        area2.purchase(player1);
        // area3 unowned
        assertFalse(field.isOwnedByPlayer(player1));
    }

    @Test
    void testIsOwnedByPlayerWhenOwnedByDifferentPlayer() {
        area1.purchase(player1);
        area2.purchase(player1);
        area3.purchase(player2);
        assertFalse(field.isOwnedByPlayer(player1));
        assertFalse(field.isOwnedByPlayer(player2));
    }

    @Test
    void testIsOwnedByPlayerWhenUnowned() {
        assertFalse(field.isOwnedByPlayer(player1));
    }
}