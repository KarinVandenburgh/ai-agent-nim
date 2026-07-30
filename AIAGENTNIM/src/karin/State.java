package karin;

public class State {
	public int[] piles;
	
	public State() {
		piles = new int[] {1, 3, 5, 7};
	}
	
	public int getNumPiles() {
		return piles.length;
	}
	
	public int getPegsInPile(int pileId) {
		return piles[pileId];
	}
	
	public void actOnState(Action action) {
		piles[action.pileId] = piles[action.pileId] - action.count;
	}
	
	public boolean isWinState() {
		for (int i = 0; i < piles.length; i++) {
			if (piles[i] != 0) {
				return false;
			}
		}
		return true;
	}
	
	public String toString() {
		String output = "";
		for (int i = 0; i < piles.length; i++) {
			output += "Pile " + i + ": " + piles[i] + "\n";
		}
		return output;
	}
}