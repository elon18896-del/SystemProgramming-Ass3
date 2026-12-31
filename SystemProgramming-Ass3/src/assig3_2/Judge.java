// Submitted by:
// Name: <NAME 1>, ID: <ID 1>
// Name: <NAME 2>, ID: <ID 2>

package assig3_2;

// The judge decides when the players may flip the coin.
public class Judge extends Thread {

	private final GamePlay game;

	public Judge(GamePlay game) {
		this.game = game;
	}

	@Override
	public void run() {
		try {
			while (!isInterrupted()) {
				game.makeCoinAvail(false);
				Thread.sleep(1000);
				game.makeCoinAvail(true);
				Thread.sleep(500);
			}
		} catch (InterruptedException e) {
			// interrupted while sleeping: restore the flag and finish
			interrupt();
		}
	}
}
