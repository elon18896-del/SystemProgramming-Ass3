// Submitted by:
// Name: <NAME 1>, ID: <ID 1>
// Name: <NAME 2>, ID: <ID 2>

package assig3_3;

// Feeds tomatoes into the slicer machine until it is interrupted.
public class TomatoesThread extends Thread {

	private final SlicerMachine machine;

	public TomatoesThread(SlicerMachine machine) {
		this.machine = machine;
	}

	@Override
	public void run() {
		try {
			while (!isInterrupted()) {
				machine.addOneTomato();
			}
		} catch (InterruptedException e) {
			// interrupted while waiting for free space: restore the flag and finish
			interrupt();
		}
	}
}
