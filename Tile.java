
public class Tile {

	public String currentDisplay;
	public String hiddenDisplay;
	public boolean hasItem;
	public boolean hasGenerator;
	public boolean hasGeneratorPiece;
	public boolean hasMonster;
	public boolean hasPlayer;
	public boolean hasHidingSpot;
	public boolean hasBeenVisited;
	
	public Tile(boolean hasGen) {
		this.setHasGenerator(hasGen);
		this.setHasItem(false);
		this.setHasGeneratorPiece(false);
		this.setHasMonster(false);
		this.setHasPlayer(false);
		this.setHasHidingSpot(false);
		this.setHasBeenVisited(true);
		this.setCurrentDisplay("GP");
		this.setHiddenDisplay("G");
	}
	
	public Tile() {
		this.setHasGenerator(false);
		this.setHasItem(false);
		this.setHasGeneratorPiece(false);
		this.setHasMonster(false);
		this.setHasPlayer(false);
		this.setHasHidingSpot(false);
		this.setHasBeenVisited(false);
		this.setCurrentDisplay("O");
		this.setHiddenDisplay("O");
	}
	
	public Tile(String M) {
		this.setHasGenerator(false);
		this.setHasItem(false);
		this.setHasGeneratorPiece(false);
		this.setHasMonster(false);
		this.setHasPlayer(false);
		this.setHasHidingSpot(false);
		this.setHasBeenVisited(false);
		this.setCurrentDisplay("O");
		this.setHiddenDisplay(M);
	}

	/**
	 * @return the hasBeenVisited
	 */
	public boolean isHasBeenVisited() {
		return hasBeenVisited;
	}

	/**
	 * @param hasBeenVisited the hasBeenVisited to set
	 */
	public void setHasBeenVisited(boolean hasBeenVisited) {
		this.hasBeenVisited = hasBeenVisited;
		if (hasBeenVisited == true) {
			this.setCurrentDisplay(hiddenDisplay);
		}
	}

	/**
	 * @return the hasItem
	 */
	public boolean isHasItem() {
		return hasItem;
	}

	/**
	 * @return the currentDisplay
	 */
	public String getCurrentDisplay() {
		return currentDisplay;
	}

	/**
	 * @param currentDisplay the currentDisplay to set
	 */
	public void setCurrentDisplay(String currentDisplay) {
		this.currentDisplay = currentDisplay;
	}

	/**
	 * @return the hiddenDisplay
	 */
	public String getHiddenDisplay() {
		return hiddenDisplay;
	}

	/**
	 * @param hiddenDisplay the hiddenDisplay to set
	 */
	public void setHiddenDisplay(String hiddenDisplay) {
		this.hiddenDisplay = hiddenDisplay;
	}

	/**
	 * @param hasItem the hasItem to set
	 */
	public void setHasItem(boolean hasItem) {
		this.hasItem = hasItem;
	}

	/**
	 * @return the hasGenerator
	 */
	public boolean isHasGenerator() {
		return hasGenerator;
	}

	/**
	 * @param hasGenerator the hasGenerator to set
	 */
	public void setHasGenerator(boolean hasGenerator) {
		this.hasGenerator = hasGenerator;
	}

	/**
	 * @return the hasGeneratorPiece
	 */
	public boolean isHasGeneratorPiece() {
		return hasGeneratorPiece;
	}

	/**
	 * @param hasGeneratorPiece the hasGeneratorPiece to set
	 */
	public void setHasGeneratorPiece(boolean hasGeneratorPiece) {
		this.hasGeneratorPiece = hasGeneratorPiece;
	}

	/**
	 * @return the hasMonster
	 */
	public boolean isHasMonster() {
		return hasMonster;
	}

	/**
	 * @param hasMonster the hasMonster to set
	 */
	public void setHasMonster(boolean hasMonster) {
		this.hasMonster = hasMonster;
	}

	/**
	 * @return the hasPlayer
	 */
	public boolean isHasPlayer() {
		return hasPlayer;
	}

	/**
	 * @param hasPlayer the hasPlayer to set
	 */
	public void setHasPlayer(boolean hasPlayer) {
		this.hasPlayer = hasPlayer;
	}

	/**
	 * @return the hasHidingSpot
	 */
	public boolean isHasHidingSpot() {
		return hasHidingSpot;
	}

	/**
	 * @param hasHidingSpot the hasHidingSpot to set
	 */
	public void setHasHidingSpot(boolean hasHidingSpot) {
		this.hasHidingSpot = hasHidingSpot;
	}

}
