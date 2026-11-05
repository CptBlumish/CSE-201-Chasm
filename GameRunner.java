import java.util.Scanner;

public class GameRunner {

	// runs the game
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int diff = startUp();
		Player p = new Player();
		System.out.println(diff);
		Map map = new Map(diff);
		
		System.out.println("The elevator crashes into the mineshaft.");
		System.out.println("Before you lies many winding corridors, all too dark to see into.");
		System.out.println("A nearby generator lies broken. It will need new parts if you wish to take the elevator back up.");
		System.out.println("There must be some here in the dark, you think to yourself.");
		System.out.println("But as you do, you hear a roar echoing off the stone walls. You are not alone.");
		System.out.println("Find the missing pieces. Repair the generator. Hide from the monster.");
		System.out.println("Escape the CHASM");
		System.out.println("Press enter to continue...");
		
		System.out.println();
		
		boolean runGame = true;
		while (runGame == true) {
			map.displayMap();
			System.out.println("type 'help' for a list of actions");
			System.out.println("type 'summary' to see what everything on the map means");
			System.out.print("P: ");
			String action = s.nextLine().toLowerCase();
			if (action.equals("move left") == true) {
				p.moveLeft(diff, p, map);
			} if (action.equals("move right") == true) {
				p.moveRight(diff, p, map);
			} if (action.equals("move up") == true) {
				p.moveUp(diff, p, map);
			} if (action.equals("move down") == true) {
				p.moveDown(diff, p, map);
			} if (action.equals("help") == true) {
				help();
			} if (action.equals("summary") == true) {
				summary();
			}
			System.out.println();		}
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
			System.out.println(difficulty);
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
		System.out.println("move ____: move the player in a valid direction (up, down, left, right)");
		System.out.println("use ____: use an item you currently have (use a generator piece at the generator to repair it)");
		System.out.println("inventory: lists your currently held items");
		System.out.println("hide: if in a spae with a hiding spot, hide");
		System.out.println("peer ____: reveal what's in the next 2 spaces in a valid direction (up, down, left, right");
	}
	
	// Lists what each letter on the map actually means
	private static void summary() {
		System.out.println("P: this is you. Represents your current location on the map. 'P_' means you are in a space with something else");
		System.out.println("O: an empty or unkown space. stepping intp a space with something in it changes it to the corrisponding letter");
		System.out.println("G: the generator. Always in the top left corner");
		System.out.println("M: the monster. Will not see it unless in direct line of sight. Moves only when you move");
		System.out.println("H: a hiding spot. Use the 'hide' action to take shelter from the monster in this space");
		System.out.println("I: an item. Use 'pick up' to put the item in your inventory");
		System.out.println("X: a generator piece. Use 'pick up' to put the part in your inventory");
	}
}
