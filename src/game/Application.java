package game;

public class Application {
	public static void main(String[] args) {
		// The game object
		GuessTheWord game = new GuessTheWord();

		// Runs the game loop
		game.start();

		// Closes the scanner
		game.end();
	}

}
