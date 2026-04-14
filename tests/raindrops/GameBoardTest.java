package raindrops;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import raindrops.squares.AreaSquare;
import raindrops.squares.NullSquare;
import raindrops.squares.Square;
import raindrops.squares.StartSquare;

class GameBoardTest {

    private GameBoard board;

    @BeforeEach
    void setUp() {
        board = new GameBoard();
    }

    @Test
    void testBoardHasCorrectNumberOfSquares() {
        assertEquals(12, board.getAllSquares().size());
    }

    @Test
    void testBoardSizeConstant() {
        assertEquals(12, GameBoard.BOARD_SIZE);
    }

    @Test
    void testBoardHasCorrectNumberOfFields() {
        assertEquals(4, board.getAllFields().size());
    }

    @Test
    void testSquareZeroIsStartSquare() {
        assertTrue(board.getSquare(0) instanceof StartSquare);
        assertEquals("The Storm Clouds", board.getSquare(0).getName());
    }

    @Test
    void testSquareFourIsNullSquare() {
        assertTrue(board.getSquare(4) instanceof NullSquare);
        assertEquals("The Dry Desert", board.getSquare(4).getName());
    }

    @Test
    void testSquareNamesAreCorrect() {
        assertEquals("The Storm Clouds", board.getSquare(0).getName());
        assertEquals("The Amazon Basin", board.getSquare(1).getName());
        assertEquals("The Glacier Melt", board.getSquare(2).getName());
        assertEquals("The Rocky Spring", board.getSquare(3).getName());
        assertEquals("The Dry Desert", board.getSquare(4).getName());
        assertEquals("The Snow Basin", board.getSquare(5).getName());
        assertEquals("The Canopy Pools", board.getSquare(6).getName());
        assertEquals("The Winding Delta", board.getSquare(7).getName());
        assertEquals("The Deep Gorge", board.getSquare(8).getName());
        assertEquals("The Flood Plains", board.getSquare(9).getName());
        assertEquals("The Midnight Trench", board.getSquare(10).getName());
        assertEquals("The Coral Atoll", board.getSquare(11).getName());
    }

    @Test
    void testGetFieldByName() {
        assertNotNull(board.getField("Mountain Springs"));
        assertNotNull(board.getField("River Networks"));
        assertNotNull(board.getField("Rainforest Canopy"));
        assertNotNull(board.getField("Deep Oceans"));
    }

    @Test
    void testGetFieldReturnsNullForUnknownField() {
        assertNull(board.getField("Unknown Field"));
    }

    @Test
    void testMountainSpringsHasThreeAreas() {
        assertEquals(3, board.getField("Mountain Springs").getAreas().size());
    }

    @Test
    void testRiverNetworksHasThreeAreas() {
        assertEquals(3, board.getField("River Networks").getAreas().size());
    }

    @Test
    void testRainforestCanopyHasTwoAreas() {
        assertEquals(2, board.getField("Rainforest Canopy").getAreas().size());
    }

    @Test
    void testDeepOceansHasTwoAreas() {
        assertEquals(2, board.getField("Deep Oceans").getAreas().size());
    }

    @Test
    void testAllAreaSquaresAreInitiallyUnowned() {
        for (Square square : board.getAllSquares()) {
            if (square instanceof AreaSquare) {
                assertFalse(((AreaSquare) square).isOwned());
            }
        }
    }

    @Test
    void testCheapestFieldIsRainforestCanopy() {
        Field rainforestCanopy = board.getField("Rainforest Canopy");
        for (AreaSquare area : rainforestCanopy.getAreas()) {
            assertEquals(20, area.getPurchaseCost());
        }
    }

    @Test
    void testMostExpensiveFieldIsDeepOceans() {
        Field deepOceans = board.getField("Deep Oceans");
        for (AreaSquare area : deepOceans.getAreas()) {
            assertEquals(70, area.getPurchaseCost());
        }
    }
}