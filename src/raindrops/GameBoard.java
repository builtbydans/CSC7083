package raindrops;

import java.util.List;

import raindrops.squares.AreaSquare;
import raindrops.squares.NullSquare;
import raindrops.squares.Square;
import raindrops.squares.StartSquare;

import java.util.ArrayList;

public class GameBoard {

	private List<Square> squares;
	private List<Field> fields;
	public static final int BOARD_SIZE = 12;

	public GameBoard() {
		squares = new ArrayList<>();
		fields = new ArrayList<>();
        initialiseFields();
        initialiseBoard();
	}

	public Square getSquare(int position) {
		return squares.get(position);
	}
	
	public List<Square> getAllSquares(){
		return squares;
	}

	public List<Field> getAllFields() {
		return fields;
	}

	public Field getField(String name) {
		for (Field field : fields) {
			if (field.getName().equals(name)) {
				return field;
			}
		}
		return null;
	}

	private void initialiseFields() {
		Field mountainSprings = new Field("Mountain Springs");
		Field riverNetworks = new Field("River Networks");
		Field rainforestCanopy = new Field("Rainforest Canopy");
		Field deepOceans = new Field("Deep Oceans");

		fields.add(mountainSprings);
		fields.add(riverNetworks);
		fields.add(rainforestCanopy);
		fields.add(deepOceans);
	}

	private void initialiseBoard() {
		Field mountainSprings = getField("Mountain Springs");
		Field riverNetworks = getField("River Networks");
		Field rainforestCanopy = getField("Rainforest Canopy");
		Field deepOceans = getField("Deep Oceans");

		// square 0 - startsquare
		squares.add(new StartSquare("The Storm Clouds"));

		// square 1 - rainforest canopy (cheapest field, 2 areas)
		AreaSquare amazonBasin = new AreaSquare("The Amazon Basin", 20, new int[] { 2, 4, 8, 14, 20 }, rainforestCanopy);
		squares.add(amazonBasin);
		rainforestCanopy.addArea(amazonBasin);

		// square 2 - mountain springs (mid cost, 3 areas)
		AreaSquare glacierMelt = new AreaSquare("The Glacier Melt", 40, new int[] { 4, 8, 16, 28, 40 },
				mountainSprings);
		squares.add(glacierMelt);
		mountainSprings.addArea(glacierMelt);

		// square 3 - mountain springs
		AreaSquare rockySpring = new AreaSquare("The Rocky Spring", 40, new int[] { 4, 8, 16, 28, 40 },
				mountainSprings);
		squares.add(rockySpring);
		mountainSprings.addArea(rockySpring);

		// square 4 — nothing happens
		squares.add(new NullSquare("The Dry Desert"));

		// square 5 — mountain springs
		AreaSquare snowBasin = new AreaSquare("The Snow Basin", 40, new int[] { 4, 8, 16, 28, 40 }, mountainSprings);
		squares.add(snowBasin);
		mountainSprings.addArea(snowBasin);

		// square 6 — rainforest canopy
		AreaSquare canopyPools = new AreaSquare("The Canopy Pools", 20, new int[] { 2, 4, 8, 14, 20 },
				rainforestCanopy);
		squares.add(canopyPools);
		rainforestCanopy.addArea(canopyPools);

		// square 7 — river networks (mid cost, 3 areas)
		AreaSquare windingDelta = new AreaSquare("The Winding Delta", 50, new int[] { 6, 12, 22, 36, 50 },
				riverNetworks);
		squares.add(windingDelta);
		riverNetworks.addArea(windingDelta);

		// square 8 — river networks
		AreaSquare deepGorge = new AreaSquare("The Deep Gorge", 50, new int[] { 6, 12, 22, 36, 50 }, riverNetworks);
		squares.add(deepGorge);
		riverNetworks.addArea(deepGorge);

		// square 9 — river networks
		AreaSquare floodPlains = new AreaSquare("The Flood Plains", 50, new int[] { 6, 12, 22, 36, 50 }, riverNetworks);
		squares.add(floodPlains);
		riverNetworks.addArea(floodPlains);

		// square 10 — deep oceans (most expensive field, 2 areas)
		AreaSquare midnightTrench = new AreaSquare("The Midnight Trench", 70, new int[] { 10, 20, 36, 54, 70 },
				deepOceans);
		squares.add(midnightTrench);
		deepOceans.addArea(midnightTrench);

		// square 11 — deep oceans
		AreaSquare coralAtoll = new AreaSquare("The Coral Atoll", 70, new int[] { 10, 20, 36, 54, 70 }, deepOceans);
		squares.add(coralAtoll);
		deepOceans.addArea(coralAtoll);
	}

}