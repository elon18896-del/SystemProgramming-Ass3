// Submitted by:
// Name: <NAME 1>, ID: <ID 1>
// Name: <NAME 2>, ID: <ID 2>

package assig3_3;

// Feeds cucumbers into the slicer machine until it is interrupted.
public class CucumbersThread extends Thread {

	private final SlicerMachine machine;

	public CucumbersThread(SlicerMachine machine) {
		this.machine = machine;
	}

	@Override
	public void run() {
		try {
			while (!isInterrupted()) {
				machine.addOneCucumber();
			}
		} catch (InterruptedException e) {
			// interrupted while waiting for free space: restore the flag and finish
			interrupt();
		}
	}
}
