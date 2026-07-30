package karin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class AIAgent {
	
	private HashMap<StateActionPair, Double> qTable = new HashMap<>(); // Q-table to store state-action values
	
	//learning parameters
	private double learningRate = 0.1; // alpha
	private double gamma = 0.9; // discount factor
	public double explorationRate = 0.1; // chance of random action exploration
	
	public static final double WIN_REWARD = 1.0;
	public static final double LOSE_PUNISHMENT = -1.0;
	public static final double NEUTRAL_REWARD = 0.0;
	
	//random genreator 
	private Random random = new Random();
	
	public Action chooseAction(State s) {
		//get all possible actions 
		ArrayList<Action> nextActions = getAllActions(s);
		
		//make decsion on move 
		if(random.nextDouble() < explorationRate) {
			//explore: choose random action
			return nextActions.get(random.nextInt(nextActions.size()));
		} 
		//exploit: choose action with highest Q-value
		Action bestAction = nextActions.get(0);
		double bestQ = getQValue(s, bestAction);
		
		for(Action a : nextActions) {
			double qValue = getQValue(s, a);
			if(qValue > bestQ) {
				bestQ = qValue;
				bestAction = a;
			}
		}
		
		return bestAction;
	}
	
	public void update(State currentState, Action action, double reward, State nextState) {
		
		double currentQ = getQValue(currentState, action);
		double maxNextQ = 0.0;
		ArrayList<Action> nextActions = getAllActions(nextState);
		
		//find the best possible q value 
		if(!nextActions.isEmpty()) {
			maxNextQ = getQValue(nextState, nextActions.get(0));
			for(Action nextAction : nextActions) {
				double qValue = getQValue(nextState, nextAction);
				if(qValue > maxNextQ) {
					maxNextQ = qValue;
				}
			}
		}
		
		// Q-learning update rule
		double newQ = currentQ + learningRate * (reward + gamma * maxNextQ - currentQ);
		qTable.put(new StateActionPair(currentState, action), newQ);
	}
	
	private ArrayList<Action> getAllActions(State s) {
		//generate all possible actions based on the current state
		ArrayList<Action> actions = new ArrayList<>();
		for(int pileId = 0; pileId < s.getNumPiles(); pileId++) {
			int numPegs = s.getPegsInPile(pileId);
			for(int count = 1; count <= numPegs; count++) {
				actions.add(new Action(pileId, count));
			}
		}
		return actions;
	}
	
	//reward punishment system
	public void rewardWin(State currentState, Action action, State nextState) {
		update(currentState, action, WIN_REWARD, nextState);
	}
	
	public void punishLoss(State currentState, Action action, State nextState) {
		update(currentState, action, LOSE_PUNISHMENT, nextState);
	}
	
	public void rewardNeutral(State currentState, Action action, State nextState) {
		update(currentState, action, NEUTRAL_REWARD, nextState);
	}
	
	private double getQValue(State s, Action a) {
		StateActionPair key = new StateActionPair(s, a);
		return qTable.getOrDefault(key, 0.0);
	}
	
}
