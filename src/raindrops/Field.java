package raindrops;


import java.util.List;
import java.util.ArrayList;
import raindrops.squares.AreaSquare;

public class Field {
	
	private String name;
	private List<AreaSquare> areas;
	
	public Field(String name) {
		this.name=name;
		this.areas=new ArrayList<>();
	}
	
	public String getName() {
		return name;
	}
	
	public List<AreaSquare> getAreas() {
		return areas;
	}
	
	// called during GameBoard initialisation
	public void addArea(AreaSquare area) {
		areas.add(area);
	}
	
	public boolean isOwnedByPlayer(Player player) {
		for (AreaSquare area : areas) {
			if (area.getOwner() != player) {
				return false;
			}
		}
		return true;
	}
	
	// returns player who owns all areas in the field
	// returns null if field is unowned or split between players
	public Player getOwner() {
		if (areas.isEmpty() ) {
			return null;
		}
		Player potentialOwner = areas.get(0).getOwner();
		if (potentialOwner == null) {
			return null;
		}
		for (AreaSquare area : areas) {
			if (area.getOwner() != potentialOwner) {
				return null;
			}
		}
		return potentialOwner;
		
	}
	
	@Override
	public String toString() {
		return name;
	}
	
}