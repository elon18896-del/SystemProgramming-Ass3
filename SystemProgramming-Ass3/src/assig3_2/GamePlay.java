// Submitted by:
// Name: <NAME 1>, ID: <ID 1>
// Name: <NAME 2>, ID: <ID 2>

package assig3_2;

import java.util.Random;

// Represents the game itself: the single coin and the number of flips made so far.
public class GamePlay {

	public static final int MAX_ROUNDS = 10;

	private boolean _coin_available = true;
	private int _rounds_counter = 0;
	private final Random random = new Random();

	// make the coin available / unavailable; when it becomes available, notify the waiting threads
	public synchronized void makeCoinAvail(boolean val) {
		_coin_available = val;
		if (val) {
			notifyAll();
		}
	}

	// flip the coin; waits (guarded suspension) until the coin is available.
	// returns true for heads (1), false for tails (0)
	public synchronized boolean flipCoin() throws InterruptedException {
		String name = Thread.currentThread().getName();

		while (!_coin_available) {
			System.out.println(name + " is waiting for coin");
			wait();
		}

		// the last flip may have been made by the other player while this thread was waiting
		if (_rounds_counter >= MAX_ROUNDS) {
			return false;
		}

		System.out.println(name + " is flipping coin");
		makeCoinAvail(false);
		_rounds_counter++;
		int result = random.nextInt(2);
		makeCoinAvail(true);
		return result == 1;
	}

	public synchronized int getNumOfRounds() {
		return _rounds_counter;
	}
}
