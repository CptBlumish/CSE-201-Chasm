import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Map implements GridView {

	public Tile[][] layout;
	
	// makes a map for the game to occur on, map is a different size depending on difficulty
	public Map(int diff) {
		if (diff == 1) {
			ArrayList<Tile> t = makeEasyMap();
			ArrayList<Tile> tmap = randomize(t);
			int rows = 5;
			int columns = 5;
			Tile[][] layout = new Tile[rows][columns];
			int cur = 0;
			for (int i = 0; i < rows; i++) {
				for (int j = 0; j < columns; j++) {
					layout[i][j] = tmap.get(cur++);
				}
			}
			this.setLayout(layout);
		} else if (diff == 2) {
			ArrayList<Tile> t = makeNormalMap();
			ArrayList<Tile> tmap = randomize(t);
			int rows = 6;
			int columns = 6;
			Tile[][] layout = new Tile[rows][columns];
			int cur = 0;
			for (int i = 0; i < rows; i++) {
				for (int j = 0; j < columns; j++) {
					layout[i][j] = tmap.get(cur++);
				}
			}
			this.setLayout(layout);
		} else if (diff == 3) {
			ArrayList<Tile> t = makeHardMap();
			ArrayList<Tile> tmap = randomize(t);
			int rows = 7;
			int columns = 7;
			Tile[][] layout = new Tile[rows][columns];
			int cur = 0;
			for (int i = 0; i < rows; i++) {
				for (int j = 0; j < columns; j++) {
					layout[i][j] = tmap.get(cur++);
				}
			}
			this.setLayout(layout); 
		}
	}

	/**
	 * @return the layout
	 */
	public Tile[][] getLayout() {
		return layout;
	}

	/**
	 * @param layout the layout to set
	 */
	public void setLayout(Tile[][] layout) {
		this.layout = layout;
	}

	// writes out the map in a viewable format
	public void displayMap() {
		for (int i = 0; i < this.getLayout().length; i++) {
            for (int j = 0; j < this.getLayout()[i].length; j++) {
                System.out.print(this.getLayout()[i][j].getCurrentDisplay() + " ");
            	}
            System.out.println();
            }
        System.out.println();
	}
	
	// makes an easy difficulty map, 5 x 5
	public ArrayList<Tile> makeEasyMap() {
		Tile startTile = new Tile(true);
		ArrayList<Tile> tileHold = new ArrayList<Tile>();
		tileHold.add(startTile);
		for (int i = 0; i < 12; i++) {
			tileHold.add(new Tile());
		}
		for (int i = 0; i < 3; i++) {
			tileHold.add(new Tile("H"));
		}
		for (int i = 0; i < 3; i++) {
			tileHold.add(new Tile("I"));
		}
		for (int i = 0; i < 5; i++) {
			tileHold.add(new Tile("X"));
		}
		Tile monsterTile = new Tile("M");
		tileHold.add(monsterTile);
		return tileHold;
	}
	
	// makes a normal difficulty map, 6 x 6
	public ArrayList<Tile> makeNormalMap() {
		Tile startTile = new Tile(true);
		ArrayList<Tile> tileHold = new ArrayList<Tile>();
		tileHold.add(startTile);
		for (int i = 0; i < 17; i++) {
			tileHold.add(new Tile());
		}
		for (int i = 0; i < 6; i ++) {
			tileHold.add(new Tile("H"));
		}
		for (int i = 0; i < 6; i++) {
			tileHold.add(new Tile("I"));
		}
		for (int i = 0; i < 5; i++) {
			tileHold.add(new Tile("X"));
		}
		Tile monsterTile = new Tile("M");
		tileHold.add(monsterTile);
		return tileHold;
	}
	
	// Makes a hard difficulty map, 7 x 7
	public ArrayList<Tile> makeHardMap() {
		Tile startTile = new Tile(true);
		ArrayList<Tile> tileHold = new ArrayList<Tile>();
		tileHold.add(startTile);
		for (int i = 0; i < 26; i++) {
			tileHold.add(new Tile());
		}
		for (int i = 0; i < 8; i++) {
			tileHold.add(new Tile("H"));
		}
		for (int i = 0; i < 8; i++) {
			tileHold.add(new Tile("I"));
		}
		for (int i = 0; i < 5; i++) {
			tileHold.add(new Tile("X"));
		}
		Tile monsterTile = new Tile("M");
		tileHold.add(monsterTile);
		return tileHold;
	}
	
	public ArrayList<Tile> randomize(ArrayList<Tile> t) {
		ArrayList<Tile> randomized = t;
		Random r = new Random();
		for (int i = randomized.size() - 1; i > 0; i--) {
			int swapIndex = r.nextInt(i + 1);
			Collections.swap(randomized, i, swapIndex);
		}
		return randomized;
	}
	@Override
	public int getWidth() {
		return layout[0].length;
	}

	@Override
	public int getHeight() {
		return layout.length;
	}

	@Override
	public boolean isWalkable(int x, int y) {
		return x >= 0 && x < getWidth() && y >= 0 && y < getHeight();
	}

}