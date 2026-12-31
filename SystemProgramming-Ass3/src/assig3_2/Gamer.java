// Submitted by:
// Name: <NAME 1>, ID: <ID 1>
// Name: <NAME 2>, ID: <ID 2>

package assig3_2;

// A player thread that flips the coin again and again until the game is over.
public class Gamer extends Thread {

	private int goodFlipsCounter = 0;
	private final GamePlay game;

	public Gamer(GamePlay game) {
		this.game = game;
	}

	@Override
	public void run() {
		play();
	}

	public void play() {
		try {
			while (!isInterrupted() && game.getNumOfRounds() < GamePlay.MAX_ROUNDS) {
				if (game.flipCoin()) {
					goodFlipsCounter++;
				}
				Thread.sleep(1000);
			}
		} catch (InterruptedException e) {
			// interrupted while waiting or sleeping: restore the flag and stop playing
			interrupt();
		}
	}

	// should be read after the player thread has finished (after join)
	public int getScore() {
		return goodFlipsCounter;
	}
}
