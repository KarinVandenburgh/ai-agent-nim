package karin;

import java.util.Arrays;

public class Trainer {

 // TWO AGENTS WILL PLAY GAMES AGAINST EACH OTHER

 public static void train(AIAgent ai1, AIAgent ai2, int games) {

 // LOOP THROUGH ALL GAMES

 for (int g = 0; g < games; g++) {

 // TASK 1: CREATE A FRESH GAME WITH AN INITIAL STATE: [1, 3, 5, 7]

 State state = new State();

 // TASK 2: TRACK WHOSE TURN IT IS. AI1'S TURN = TRUE, AI2'S TURN = FALSE

 boolean player1Turn = true;

 // TASK 2: TRACK PREVIOUS TURNS. STORE EACH PLAYER'S LAST STATE AND LAST MOVE

 // FOR EVERY WIN: REWARD THE WINNER. PUNISH THE OPPONENT'S PREVIOUS MOVE

 State previousStateP1 = null;

 State previousStateP2 = null;

 Action previousActionP1 = null;

 Action previousActionP2 = null;

 // GAME LOOP

 while (true) {

 // SUBTASK A: WHO'S TURN IS IT. IDENTIFY THE OPPONENT.

 AIAgent currentAI = player1Turn ? ai1 : ai2;

 AIAgent otherAI = player1Turn ? ai2 : ai1;

 // SUBTASK B: COPY THE CURRENT STATE BECAUSE THE STATE WILL CHANGE AFTER A MOVE

 // Q-LEARNING NEEDS (1)THE STATE BEFORE THE ACTION, (2) AN ACTION, (3)REWARD,

 // AND (3)NEXT STATE.

 State oldState = copyState(state);

 // SUBTASK C: THE AI AGENT SELECTS A MOVE USING EXPLORATION (RANDOM) OR

 // EXPLOTATION (BEST Q-VALUE

 Action action = currentAI.chooseAction(state);

 state.actOnState(action); // APPLY THE ACTION BY UPDATING THE STATE

 // SUBTASK D: CHECK IF THERE IS A WINNING STATE (GAME OVER)

 // SCENARIO 1: A WINNING STATE

 if (state.isWinState()) {

 // CURRENT PLAYER WHO TOOK THE LAST PEG WINS. GIVE HIM A REWARD!

 currentAI.rewardWin(oldState, action, copyState(state));

 // PUNISH THE LOSER: FINAL STATE IS NOT PUNISHED. THE MOVE THAT LED TO LOSS IS

 // PUNISHED.

 // IF PLAYER1 WON, PLAYER 2 LOST. PUNISH PLAYER 2'S LAST MOVE

 if (player1Turn)

 otherAI.punishLoss(previousStateP2, previousActionP2, copyState(state));

 // ELSE IF PLAYER 2 WON, THEN PLAYER 1 LOST. PUNISH PLAYER 1'S LAST MOVE

 else

 otherAI.punishLoss(previousStateP1, previousActionP1, copyState(state));

 // END OF THIS GAME

 break;

 }

 // SCENARIO 2: NEUTRAL STATE, GAME HAS NOT TERMINATED. REWARD A ZERO AND

 // CONTINUE.

 else {

 currentAI.rewardNeutral(oldState, action, copyState(state));

 }

 // SUBTASK E: STORE THE CURRENT MOVE AS PREVIOUS MOVE TO ENABLE LATER PUNISHMENT

 if (player1Turn) { // SAVE PLAYER 1'S MOVE

 previousStateP1 = oldState;

 previousActionP1 = action;

 } else { // SAVE PLAYER 2'S MOVE

 previousStateP2 = oldState;

 previousActionP2 = action;

 }

 // SUBTASK F: SWITCH TURNS;

 player1Turn = !player1Turn;

 }

 }

 // TASK 3: END OF TRAINING. TURN OFF RANDOMNESS. AGENT NOW PLAYS FULLY GREEDY (OPTIMALLY)

 ai1.explorationRate = 0.0;

 ai2.explorationRate = 0.0;

 System.out.println("Training complete.");

 }

 // CLONES THE GAME STATE - CHANGES WON'T AFFECT THE ORIGINAL.

 private static State copyState(State s) {

 State newState = new State();

 newState.piles = Arrays.copyOf(s.piles, s.piles.length);

 return newState;

 }

}
