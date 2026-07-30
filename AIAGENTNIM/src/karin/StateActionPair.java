package karin;



import java.util.Arrays;

public class StateActionPair {
// a class to represent a state-action pair for use in the Q-table
//State
public int[] piles;
//Action
public int pileID;
public int count;
public StateActionPair(State s, Action a) {
// Deconstruct the State and Action
this.piles = Arrays.copyOf(s.piles, s.piles.length);
this.pileID = a.pileId; // use the correct field name from Action (pileId)
this.count = a.count;
}
@Override
public boolean equals(Object o) {
if(!(o instanceof StateActionPair)) {
return false;
}
StateActionPair other = (StateActionPair) o;
return Arrays.equals(piles, other.piles) && pileID == other.pileID && count == other.count;
}
@Override
public int hashCode() {
int result = Arrays.hashCode(piles);
result = 31 * result + Integer.hashCode(pileID);
result = 31 * result + Integer.hashCode(count);
return result;
}
}