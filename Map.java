
public class Map {

	public String[][] layout;
	
	public Map(int diff) {
		if (diff == 1) {
			String[][] layout = {
					{"P", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O"},
			};
			this.setLayout(layout);
		} else if (diff == 2) {
			String[][] layout = {
					{"P", "O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O", "O"},
			};
			this.setLayout(layout);
		} else if (diff == 3) {
			String[][] layout = {
					{"P", "O", "O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O", "O", "O"},
					{"O", "O", "O", "O", "O", "O", "O"},
			};
			this.setLayout(layout);
		}
	}

	/**
	 * @return the layout
	 */
	public String[][] getLayout() {
		return layout;
	}

	/**
	 * @param layout the layout to set
	 */
	public void setLayout(String[][] layout) {
		this.layout = layout;
	}

	public void displayMap() {
		for (int i = 0; i < this.getLayout().length; i++) {
			for (int j = 0; j < this.getLayout()[i].length; j++) {
				System.out.print(this.getLayout()[i][j] + " ");
			}
			System.out.println();
		}
		
	}
	
}
