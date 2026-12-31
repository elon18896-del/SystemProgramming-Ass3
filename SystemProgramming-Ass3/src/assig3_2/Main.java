//Alon Shnaiderman 213091473, Elon Sahalo 316143924
package assig3_2;

public class Main {

	public static void main(String[] args) throws InterruptedException {
		GamePlay game = new GamePlay();
		Gamer player1 = new Gamer(game);
		Gamer player2 = new Gamer(game);
		Judge judge = new Judge(game);

		judge.start();
		player1.start();
		player2.start();

		// wait until both players finish, and only then stop the judge
		player1.join();
		player2.join();
		judge.interrupt();
		judge.join();

		if (player1.getScore() > player2.getScore()) {
			System.out.println("player 1 wins");
		} else if (player2.getScore() > player1.getScore()) {
			System.out.println("player 2 wins");
		} else {
			System.out.println("tie");
		}
	}
}
