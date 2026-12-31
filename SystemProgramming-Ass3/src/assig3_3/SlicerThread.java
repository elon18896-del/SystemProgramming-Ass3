// Submitted by:
// Name: <NAME 1>, ID: <ID 1>
// Name: <NAME 2>, ID: <ID 2>

package assig3_3;

// Slices vegetables until the requested number of salads is ready.
public class SlicerThread extends Thread {

	private final SlicerMachine machine;
	private final int numOfSaladsToPrepare;

	public SlicerThread(SlicerMachine machine, int numOfSaladsToPrepare) {
		this.machine = machine;
		this.numOfSaladsToPrepare = numOfSaladsToPrepare;
	}

	@Override
	public void run() {
		try {
			while (!isInterrupted() && machine.getNumOfPreparedSalads() < numOfSaladsToPrepare) {
				machine.sliceVegetables();
			}
		} catch (InterruptedException e) {
			// interrupted while waiting for vegetables: restore the flag and finish
			interrupt();
		}
	}
}
