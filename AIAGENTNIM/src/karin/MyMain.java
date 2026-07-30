package karin;

public class MyMain {

	public static void main(String[] args) {
		AIAgent ai1 = new AIAgent();
		AIAgent ai2 = new AIAgent();
		
		System.out.println("Training agents... 100000 games");
		Trainer.train(ai1, ai2, 100000);
		System.out.println("Training complete!");
		
		//agent vs human
		System.out.println("Human vs AI. You go first! Enter pile number and count to remove (e.g., '0 3' to remove 3 from pile 0)");
		Environment.play(ai1);
	}
}
