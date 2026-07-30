package karin;

public class Action {
	// an action id characterized by pile id and count of pegs to remove
	public int pileId; // which pile to remove from
	public int count; // how many pegs to remove from the pile
	
	//explicit constructor
	public Action(int pileId, int count) {
		this.pileId = pileId;
		this.count = count;
	}
	public boolean equals(Action other) {
		return this.pileId == other.pileId && this.count == other.count;
	}
	public String toString() {
		return "PileId: " + pileId + "  Count: " + count;
	}

}
