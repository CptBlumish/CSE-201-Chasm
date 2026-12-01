import java.util.Random;

public class Item {

	public String itemName;
	
	public Item() {
		Random rand = new Random();
		int num = rand.nextInt(5) + 1;
		if (num == 1) {
			this.setItemName("Flashlight");	
		} else if (num == 2) {
			this.setItemName("Running Shoes");	
		} else if (num == 3) {
			this.setItemName("Shovel");	
		} else if (num == 4) {
			this.setItemName("Medkit");	
		} else if (num == 5) {
			this.setItemName("Flare Gun");	
		}
	}

	/**
	 * @return the itemName
	 */
	public String getItemName() {
		return itemName;
	}

	/**
	 * @param itemName the itemName to set
	 */
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	
	public void useItem(Item i, Player p, Map m) {
		if (i.getItemName() == "Flashlight") {
			p.setViewRange(p.getViewRange() + 1);
		} else if (i.getItemName() == "Running Shoes") {
			p.setMoveSpeed(p.getMoveSpeed() + 1);
		} else if (i.getItemName() == "Shovel") {
			m.getLayout()[p.getPositionY()][p.getPositionX()].setHiddenDisplay(
					m.getLayout()[p.getPositionY()][p.getPositionX()].getHiddenDisplay() + "H");
			m.getLayout()[p.getPositionY()][p.getPositionX()].setCurrentDisplay(
					m.getLayout()[p.getPositionY()][p.getPositionX()].getCurrentDisplay() + "H");
		} else if (i.getItemName() == "Medkit") {
			p.setLives(p.getLives() + 1);
		}
	}
}
