// Submitted by:
// Name: <NAME 1>, ID: <ID 1>
// Name: <NAME 2>, ID: <ID 2>

package assig3_3;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("Please Type How Many Salads To Prepare:");
		Scanner scan = new Scanner(System.in);
		final int numOfSaladsToPrepare = scan.nextInt();
		System.out.println("Preparing " + numOfSaladsToPrepare + " Salads...");

		SlicerMachine machine = new SlicerMachine();
		SlicerThread slicer = new SlicerThread(machine, numOfSaladsToPrepare);
		Thread[] feeders = {
				new CucumbersThread(machine),
				new TomatoesThread(machine),
				new OnionThread(machine)
		};

		slicer.start();
		for (Thread feeder : feeders) {
			feeder.start();
		}

		// the slicer stops after N salads; only then stop the feeding threads
		slicer.join();
		for (Thread feeder : feeders) {
			feeder.interrupt();
		}
		for (Thread feeder : feeders) {
			feeder.join();
		}

		System.out.println("Done");
		scan.close();
	}
}
