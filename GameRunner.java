import java.util.ArrayList;
import java.util.Scanner;
import java.awt.Point;

public class GameRunner {

	// runs the game, also a bit of a mess

	// Actual code that is ran, everything else stems from here
	public static void main(String[] args) {

		// makes a scanner for all user input throughout the game, and begins the start
		// up procedure
		Scanner s = new Scanner(System.in);
		int diff = startUp();

		// makes the player and the map, and locates where the player is within it
		Player p = new Player();
		Map map = new Map(diff);
		for (int i = 0; i < map.getLayout().length; i++) {
			for (int j = 0; j < map.getLayout()[i].length; j++) {
				if (map.getLayout()[i][j].getCurrentDisplay().contains("P") == true) {
					System.out.println("Found at row " + (i) + ", column " + (j));
					p.setPositionX(j);
					p.setPositionY(i);
				}
			}
		}

		// general things that are needed, outside of the loop so they don't reset
		ArrayList<Item> inv = new ArrayList<Item>();
		int genProgress = 0;

		MonsterAI monster = new MonsterAI(map, map.getWidth() - 1, 0, 1, 2, 0.2, System.currentTimeMillis());
		int oldMonsterX = monster.getPosition().x;
		int oldMonsterY = monster.getPosition().y;


		// Starts the actual game
		System.out.println("The elevator crashes into the mineshaft.");
		System.out.println("Before you lies many winding corridors, all too dark to see into.");
		System.out.println(
				"A nearby generator lies broken. It will need new parts if you wish to take the elevator back up.");
		System.out.println("There must be some here in the dark, you think to yourself.");
		System.out.println("But as you do, you hear a roar echoing off the stone walls. You are not alone.");
		System.out.println("Find the missing pieces. Repair the generator. Hide from the monster.");
		System.out.println("Escape the CHASM");

		System.out.println();

		// Loop that plays until the player wins or loses
		boolean runGame = true;
		while (runGame == true) {

			// Displays some useful information, and presents the game board. Gets what the
			// player wants to do
			map.displayMap();
			System.out.println("type 'help' for a list of actions");
			System.out.println("type 'summary' to see what everything on the map means");
			if (p.hasGenPiece == true) {
				System.out.println("You are carrying a piece of the generator");
			}
			System.out.print("P: ");
			String action = s.nextLine().toLowerCase();

			// Massive list of things the player can do, as seen in the help function
			if (action.equals("help") == true) {
				help();
			}
			if (action.equals("summary") == true) {
				summary();
			}
			if (action.equals("move right") == true) {
				p.moveRight(map);
				p.setHiding(false);
				p.setMoveSpeed(1);
				monster.onPlayerActs(new Point(p.getPositionX(), p.getPositionY()), false, p.isHiding());
			}
			if (action.equals("move left") == true) {
				p.moveLeft(map);
				p.setHiding(false);
				p.setMoveSpeed(1);
				monster.onPlayerActs(new Point(p.getPositionX(), p.getPositionY()), false, p.isHiding());
			}
			if (action.equals("move up") == true) {
				p.moveUp(map);
				p.setHiding(false);
				p.setMoveSpeed(1);
				monster.onPlayerActs(new Point(p.getPositionX(), p.getPositionY()), false, p.isHiding());
			}
			if (action.equals("move down") == true) {
				p.moveDown(map);
				p.setHiding(false);
				p.setMoveSpeed(1);
				monster.onPlayerActs(new Point(p.getPositionX(), p.getPositionY()), false, p.isHiding());
			}
			if (action.equals("pick up") == true) {
				if (map.getLayout()[p.getPositionY()][p.getPositionX()].getHiddenDisplay().contains("I")) {
					Item i = new Item();
					inv.add(i);
					System.out.println("You picked up " + i.getItemName());
					map.getLayout()[p.getPositionY()][p.getPositionX()].setHiddenDisplay(
							map.getLayout()[p.getPositionY()][p.getPositionX()].getHiddenDisplay().replace("I", "O"));
					map.getLayout()[p.getPositionY()][p.getPositionX()].setCurrentDisplay(
							map.getLayout()[p.getPositionY()][p.getPositionX()].getCurrentDisplay().replace("I", "O"));
				} else if (map.getLayout()[p.getPositionY()][p.getPositionX()].getHiddenDisplay().contains("X")) {
					if (p.hasGenPiece == true) {
						System.out.println("Use your current generator piece first");
					} else {
						System.out.println("You picked up the generator piece");
						p.setHasGenPiece(true);
						map.getLayout()[p.getPositionY()][p.getPositionX()].setHiddenDisplay(
								map.getLayout()[p.getPositionY()][p.getPositionX()].getHiddenDisplay().replace("X",
										"O"));
						map.getLayout()[p.getPositionY()][p.getPositionX()].setCurrentDisplay(
								map.getLayout()[p.getPositionY()][p.getPositionX()].getCurrentDisplay().replace("X",
										"O"));
					}
				}
			}
			if (action.equals("use piece") == true) {
				if (map.getLayout()[p.getPositionY()][p.getPositionX()].getHiddenDisplay().contains("G")) {
					if (p.hasGenPiece == true) {
						p.setHasGenPiece(false);
						genProgress += 1;
						System.out
								.println("The piece was added to the generator: " + genProgress + "/5 pieces returned");
					} else {
						System.out.println("You do not currently have a piece of the generator");
					}
				}
			}
			if (action.equals("use flashlight") == true) {
				for (Item i : inv) {
					if (i.getItemName() == "Flashlight") {
						i.useItem(i, p, map);
						inv.remove(i);
						break;

					}
				}
			}
			if (action.equals("use running shoes") == true) {
				for (Item i : inv) {
					if (i.getItemName() == "Running Shoes") {
						i.useItem(i, p, map);
						inv.remove(i);
						System.out.println("You slip on the running shoes, giving you a short burst of speed");
						break;

					}
				}
			}
			if (action.equals("use shovel") == true) {
				for (Item i : inv) {
					if (i.getItemName() == "Shovel") {
						i.useItem(i, p, map);
						inv.remove(i);
						System.out.println("You manage to dig out a hidding spot. The shovel breaks");
						break;

					}
				}
			}
			if (action.equals("use medkit") == true) {
				for (Item i : inv) {
					if (i.getItemName() == "Medkit") {
						i.useItem(i, p, map);
						inv.remove(i);
						System.out.println("You patch up your wounds and feel better than ever");
						break;
					}
				}
			}
			if (action.equals("inventory")) {
				for (Item i : inv) {
					System.out.print(i.getItemName() + " ");
				}
			}
			if (action.equals("peer right") == true) {
				for (int i = 1; i < p.getViewRange() + 1; i++) {
					try {
						map.getLayout()[p.getPositionY()][p.getPositionX() + i].setCurrentDisplay(
								map.getLayout()[p.getPositionY()][p.getPositionX() + i].getHiddenDisplay());
					} catch (Exception e) {
					}
				}
			}
			if (action.equals("peer left") == true) {
				for (int i = 1; i < p.getViewRange() + 1; i++) {
					try {
						map.getLayout()[p.getPositionY()][p.getPositionX() - i].setCurrentDisplay(
								map.getLayout()[p.getPositionY()][p.getPositionX() - i].getHiddenDisplay());
					} catch (Exception e) {
					}
				}
			}
			if (action.equals("peer up") == true) {
				for (int i = 1; i < p.getViewRange() + 1; i++) {
					try {
						map.getLayout()[p.getPositionY() - i][p.getPositionX()].setCurrentDisplay(
								map.getLayout()[p.getPositionY() - i][p.getPositionX()].getHiddenDisplay());
					} catch (Exception e) {
					}
				}
			}
			if (action.equals("peer down") == true) {
				for (int i = 1; i < p.getViewRange() + 1; i++) {
					try {
						map.getLayout()[p.getPositionY() + 1][p.getPositionX()].setCurrentDisplay(
								map.getLayout()[p.getPositionY() + 1][p.getPositionX()].getHiddenDisplay());
					} catch (Exception e) {
					}
				}
			}
			if (action.equals("hide") == true) {
				if (map.getLayout()[p.getPositionY()][p.getPositionX()].getHiddenDisplay().contains("H")) {
					p.setHiding(true);
					System.out.println("you quickly ducked into this convienient spot and pray");
				} else {
					System.out.println("You can only hide in spots marked with an H");
				}
			}
			if (action.equals("wait") == true) {
				System.out.println("The monster moves...");
				monster.onPlayerActs(new Point(p.getPositionX(), p.getPositionY()), false, p.isHiding());
			}

			System.out.println();

			// Create monster on the map
			// Erase the monster's old spot by replacing it with O
			if (map.getLayout()[oldMonsterY][oldMonsterX].getCurrentDisplay().equals("M")) {
				map.getLayout()[oldMonsterY][oldMonsterX].setCurrentDisplay("O");
			}

			// Draw monster on its new spot
			int mx = monster.getPosition().x;
			int my = monster.getPosition().y;
			map.getLayout()[my][mx].setCurrentDisplay("M");

			// Update the old position tracker for the next turn
			oldMonsterX = mx;
			oldMonsterY = my;


			// Check if the monster caught you
			if (p.getPositionX() == monster.getPosition().x && p.getPositionY() == monster.getPosition().y) {

				if (p.isHiding()) {
					System.out.println("The monster passes by your hiding spot, unaware of your presence.");
				} else {
					boolean hasFlare = false;
					for (Item i : inv) {
						if (i.getItemName().equals("Flare Gun")) {
							hasFlare = true;
							inv.remove(i);
							break;
						}
					}

					if (hasFlare) {
						System.out.println(
								"You draw the flare gun as the monster approaches, hitting it with a burning shot!");
						System.out.println("It stops, roaring from the shock of the flames. Now is your chance!");
						monster.scareAway();
					} else {
						p.setLives(p.getLives() - 1);
						System.out.println("The monster attacks you! Lives remaining: " + p.getLives());
					}
				}
			}

			if (p.getLives() == 0) {
				System.out.println("The monster claws at you, finishing you off");
				System.out.println("The last thing you hear is the sound of nails on rock, before it all goes dark");
				System.out.println("... YOU LOSE ...");
				runGame = false;

			}

			if (genProgress == 5) {
				System.out.println("The generator hums, returning to life. The lights in the elevator flash on.");
				System.out.println("Hoping into the elevator, you rise up out of the cursed CHASM");
				System.out.println("!!! YOU WIN !!!");
				runGame = false;
			}

		}

		s.close();
	}

	// Introduces player to the game and lets them chose their difficulty
	private static int startUp() {
		Scanner s = new Scanner(System.in);
		System.out.println("Welcome to Chasm!");
		System.out.println("In this text-based adventure game, you play as an adventurer exploring an "
				+ "abandoned mineshaft. But be careful, monsters lurk in the dark...");

		boolean r = true;
		while (r == true) {
			System.out.println("What difficulty would you like to play on? Game must be restarted to change:");
			System.out.println("1. Easy");
			System.out.println("2. Normal");
			System.out.println("3. Hard");
			System.out.print("Please enter the number you would prefer: ");
			int difficulty = s.nextInt();
			if (difficulty == 1) {
				System.out.println("Easy selected");
				r = false;
				return difficulty;
			} else if (difficulty == 2) {
				System.out.println("Normal selected");
				r = false;
				return difficulty;
			} else if (difficulty == 3) {
				System.out.println("Hard selected");
				r = false;
				return difficulty;
			} else {
				System.out.println("Please pick a number 1-3");
			}
		}
		return 0;
	}

	// tells the player of valid actions and describes what they do
	private static void help() {
		System.out.println(
				"move ____: move the player in a valid direction (up, down, left, right). Monster will move when you move");
		System.out.println(
				"use ____: use an item you currently have (use 'use piece' at the generator to repair it when you have one)");
		System.out.println(
				"pick up: picks up the item in your current space. Can only carry one generator piece at a time");
		System.out.println("inventory: lists your currently held items");
		System.out.println(
				"hide: if in a space with a hiding spot, hide. The monster can not find you while hiding. Moving ends hiding");
		System.out.println("wait: do nothing. The monster will move. Does not exit hiding");
		System.out.println("peer ____: reveal what's in the next 2 spaces in a valid direction (up, down, left, right");
	}

	// Lists what each letter on the map actually means
	private static void summary() {
		System.out.println(
				"P: this is you. Represents your current location on the map. '_P' means you are in a space with something else");
		System.out.println(
				"O: an empty or unkown space. stepping into a space with something in it changes it to the corrisponding letter");
		System.out.println("G: the generator. Always in the top left corner");
		System.out.println("M: the monster. Will not see it unless in direct line of sight. Moves only when you move");
		System.out.println("H: a hiding spot. Use the 'hide' action to take shelter from the monster in this space");
		System.out.println("I: an item. Use 'pick up' to put the item in your inventory");
		System.out.println("X: a generator piece. Use 'pick up' to put the part in your inventory");
	}
}