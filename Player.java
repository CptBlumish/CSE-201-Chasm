
public class Player {

	public int lives;
	public int moveSpeed;
	public int viewRange;
	public int positionX;
	public int positionY;
	
	// creates a player object, allowing for manipulation of it's values
	public Player() {
		this.setLives(3);
		this.setMoveSpeed(1);
		this.setViewRange(2);
		this.setPositionX(0);
		this.setPositionY(0);
	}


	/**
	 * @return the viewRange
	 */
	public int getViewRange() {
		return viewRange;
	}


	/**
	 * @param viewRange the viewRange to set
	 */
	public void setViewRange(int viewRange) {
		this.viewRange = viewRange;
	}


	/**
	 * @return the lives
	 */
	public int getLives() {
		return lives;
	}


	/**
	 * @param lives the lives to set
	 */
	public void setLives(int lives) {
		this.lives = lives;
	}


	/**
	 * @return the moveSpeed
	 */
	public int getMoveSpeed() {
		return moveSpeed;
	}


	/**
	 * @param moveSpeed the moveSpeed to set
	 */
	public void setMoveSpeed(int moveSpeed) {
		this.moveSpeed = moveSpeed;
	}


	/**
	 * @return the positionX
	 */
	public int getPositionX() {
		return positionX;
	}


	/**
	 * @param positionX the positionX to set
	 */
	public void setPositionX(int positionX) {
		this.positionX = positionX;
	}


	/**
	 * @return the positionY
	 */
	public int getPositionY() {
		return positionY;
	}


	/**
	 * @param positionY the positionY to set
	 */
	public void setPositionY(int positionY) {
		this.positionY = positionY;
	}

	// move right on the map, fails if against the right wall
	public void moveRight(int diff, Player p, Map map) {
		if (diff == 1) {
			if (p.getPositionY() == 4) {
				System.out.println("You're against the right wall, you can't move further");
			} else {
				p.setPositionY(p.getPositionY() + 1);
				map.getLayout()[p.getPositionX()][p.getPositionY()] = "P";
				map.getLayout()[p.getPositionX()][p.getPositionY() -1] = "O";
			}
		} else if (diff == 2) {
			if (p.getPositionY() == 5) {
				System.out.println("You're against the right wall, you can't move further");
			} else {
				p.setPositionY(p.getPositionY() + 1);
				map.getLayout()[p.getPositionX()][p.getPositionY()] = "P";
				map.getLayout()[p.getPositionX()][p.getPositionY() -1] = "O";
			}
		} else if (diff == 3) {
			if (p.getPositionY() == 6) {
				System.out.println("You're against the right wall, you can't move further");
			} else {
				p.setPositionY(p.getPositionY() + 1);
				map.getLayout()[p.getPositionX()][p.getPositionY()] = "P";
				map.getLayout()[p.getPositionX()][p.getPositionY() -1] = "O";
			}
		}
	}
	
	// move to the left, fails if against the left wall
	public void moveLeft(int diff, Player p, Map map) {
		if (p.getPositionY() == 0) {
			System.out.println("You're against the left wall, you can't move further");
		} else {
			p.setPositionY(p.getPositionY() - 1);
			map.getLayout()[p.getPositionX()][p.getPositionY()] = "P";
			map.getLayout()[p.getPositionX()][p.getPositionY() + 1] = "O";
		}
	}
	
	// move up, fails if against the top wall
	public void moveUp(int diff, Player p, Map map) {
		if (p.getPositionX() == 0) {
			System.out.println("You're against the top wall, you can't move further");
		} else {
			p.setPositionX(p.getPositionX() - 1);
			map.getLayout()[p.getPositionX()][p.getPositionY()] = "P";
			map.getLayout()[p.getPositionX() + 1][p.getPositionY()] = "O";
		}
	}
	
	// move down, fails if against the bottom wall
	public void moveDown(int diff, Player p, Map map) {
		if (diff == 1) {
			if (p.getPositionX() == 4) {
				System.out.println("You're against the bottom wall, you can't move further");
			} else {
				p.setPositionX(p.getPositionX() + 1);
				System.out.println(p.getPositionX());
				map.getLayout()[p.getPositionX()][p.getPositionY()] = "P";
				map.getLayout()[p.getPositionX() - 1][p.getPositionY()] = "O";
			}
		} else if (diff == 2) {
			if (p.getPositionX() == 5) {
				System.out.println("You're against the right wall, you can't move further");
			} else {
				p.setPositionX(p.getPositionY() + 1);
				map.getLayout()[p.getPositionX()][p.getPositionY()] = "P";
				map.getLayout()[p.getPositionX() - 1][p.getPositionY()] = "O";
			}
		} else if (diff == 3) {
			if (p.getPositionX() == 6) {
				System.out.println("You're against the right wall, you can't move further");
			} else {
				p.setPositionX(p.getPositionY() + 1);
				map.getLayout()[p.getPositionX()][p.getPositionY()] = "P";
				map.getLayout()[p.getPositionX() - 1][p.getPositionY()] = "O";
			}
		}
	}
	
}
