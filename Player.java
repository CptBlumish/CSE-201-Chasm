public class Player {

	public int lives;
	public int moveSpeed;
	public int viewRange;
	public int positionX;
	public int positionY;
	public boolean isHiding;
	public boolean hasGenPiece;
	
	// creates a player object, allowing for manipulation of it's values
	public Player() {
		this.setLives(3);
		this.setMoveSpeed(1);
		this.setViewRange(1);
		this.setPositionX(0);
		this.setPositionY(0);
		this.setHasGenPiece(false);
		this.setHiding(false);
	}


	/**
	 * @return the isHiding
	 */
	public boolean isHiding() {
		return isHiding;
	}


	/**
	 * @param isHiding the isHiding to set
	 */
	public void setHiding(boolean isHiding) {
		this.isHiding = isHiding;
	}


	/**
	 * @return the hasGenPiece
	 */
	public boolean isHasGenPiece() {
		return hasGenPiece;
	}


	/**
	 * @param hasGenPiece the hasGenPiece to set
	 */
	public void setHasGenPiece(boolean hasGenPiece) {
		this.hasGenPiece = hasGenPiece;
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
	
	public void moveRight(Map m) {
		if (this.getPositionX() == m.getLayout().length - 1) {
			System.out.println("You are against the right wall.");
		} else {
			m.getLayout()[this.getPositionY()][this.getPositionX()].setCurrentDisplay(
					m.getLayout()[this.getPositionY()][this.getPositionX()].getHiddenDisplay());
			
			m.getLayout()[this.getPositionY()][this.getPositionX() + 1].setCurrentDisplay(
					m.getLayout()[this.getPositionY()][this.getPositionX() + 1].getHiddenDisplay() + "P");
			
			this.setPositionX(this.getPositionX() + 1);
		}
	}
	
	public void moveLeft(Map m) {
		if (this.getPositionX() == 0) {
			System.out.println("You are against the left wall.");
		} else {
			m.getLayout()[this.getPositionY()][this.getPositionX()].setCurrentDisplay(
					m.getLayout()[this.getPositionY()][this.getPositionX()].getHiddenDisplay());
			
			m.getLayout()[this.getPositionY()][this.getPositionX() - 1].setCurrentDisplay(
					m.getLayout()[this.getPositionY()][this.getPositionX() - 1].getHiddenDisplay() + "P");
			
			this.setPositionX(this.getPositionX() - 1);
		}
	}
	
	public void moveUp(Map m) {
		if (this.getPositionY() == 0) {
			System.out.println("You are against the top wall.");
		} else {
			m.getLayout()[this.getPositionY()][this.getPositionX()].setCurrentDisplay(
					m.getLayout()[this.getPositionY()][this.getPositionX()].getHiddenDisplay());
			
			m.getLayout()[this.getPositionY() - 1][this.getPositionX()].setCurrentDisplay(
					m.getLayout()[this.getPositionY() - 1][this.getPositionX()].getHiddenDisplay() + "P");
			
			this.setPositionY(this.getPositionY() - 1);
		}
	}
	
	public void moveDown(Map m) {
		if (this.getPositionY() == m.getLayout().length - 1) {
			System.out.println("You are against the bottom wall.");
		} else {
			m.getLayout()[this.getPositionY()][this.getPositionX()].setCurrentDisplay(
					m.getLayout()[this.getPositionY()][this.getPositionX()].getHiddenDisplay());
			
			m.getLayout()[this.getPositionY() + 1][this.getPositionX()].setCurrentDisplay(
					m.getLayout()[this.getPositionY() + 1][this.getPositionX()].getHiddenDisplay() + "P");
			
			this.setPositionY(this.getPositionY() + 1);
		}
	}
}
