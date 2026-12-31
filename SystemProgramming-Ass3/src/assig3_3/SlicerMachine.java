// Submitted by:
// Name: <NAME 1>, ID: <ID 1>
// Name: <NAME 2>, ID: <ID 2>

package assig3_3;

// Thread-safe slicer machine (a monitor). All the state is guarded by "this",
// and every operation waits (guarded suspension) until its precondition holds.
public class SlicerMachine {

	private int numOfCucumbers = 0;
	private int numOfTomatoes = 0;
	private int numOfOnions = 0;
	private int numOfPreparedSalads = 0;

	private final int cucumbersNeededForOneSalad = 5;
	private final int tomatoesNeededForOneSalad = 3;
	private final int onionsNeededForOneSalad = 1;

	// add one cucumber into the slicer chamber; waits while there is no room
	synchronized void addOneCucumber() throws InterruptedException {
		while (numOfCucumbers >= cucumbersNeededForOneSalad) {
			wait();
		}
		System.out.println("adding one cucumber to the machine");
		numOfCucumbers++;
		notifyAll();
	}

	// add one onion into the slicer chamber; waits while there is no room
	synchronized void addOneOnion() throws InterruptedException {
		while (numOfOnions >= onionsNeededForOneSalad) {
			wait();
		}
		System.out.println("adding one onion to the machine");
		numOfOnions++;
		notifyAll();
	}

	// add one tomato into the slicer chamber; waits while there is no room
	synchronized void addOneTomato() throws InterruptedException {
		while (numOfTomatoes >= tomatoesNeededForOneSalad) {
			wait();
		}
		System.out.println("adding one tomato to the machine");
		numOfTomatoes++;
		notifyAll();
	}

	// wait until there are enough vegetables in the slicer chamber, then make another salad
	synchronized void sliceVegetables() throws InterruptedException {
		while (numOfOnions < onionsNeededForOneSalad
				|| numOfCucumbers < cucumbersNeededForOneSalad
				|| numOfTomatoes < tomatoesNeededForOneSalad) {
			wait();
		}
		makeNewSalad();
		notifyAll();
	}

	// called only from sliceVegetables, while holding the lock
	private void makeNewSalad() {
		System.out.println("== preparing one more salad ==");
		numOfPreparedSalads++;
		// update stock
		numOfTomatoes = numOfTomatoes - tomatoesNeededForOneSalad;
		numOfCucumbers = numOfCucumbers - cucumbersNeededForOneSalad;
		numOfOnions = numOfOnions - onionsNeededForOneSalad;
	}

	synchronized int getNumOfPreparedSalads() {
		return numOfPreparedSalads;
	}
}
