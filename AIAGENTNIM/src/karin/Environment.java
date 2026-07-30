package karin;
import java.util.ArrayList;
import java.util.Scanner;
public class Environment {
//COMPONENTS OF A GAME - DATA MEMBERS
static boolean humanTurn;
static State state;
    public static void play(AIAgent ai) {
    // TASK 1: CREATE A SCANNER FOR HUMAN INTERACTIVITY
        Scanner scanner = new Scanner(System.in);
        
        // TASK 2: SET THE GAME ELEMENTS FOR A NEW GAME AND LET THE HUMAN FOR FIRST
        state = new State();
        humanTurn = true;
        // TASK 3: LOOP WHILE THERE IS NO WINNER: THERE ARE STILL PEGS IN PILES
        //while (!state.isWinState()) {
        while (true) {
        // GAME TASK 1: DISPLAY THE CURRENT STATE
            System.out.println(state);
            // GAME TASK 2: DISPLAY THE CURRENT PLAYER
            // SCENARIO 1: HUMAN PLAYER'S TURN
            if (humanTurn) {
            System.out.println("Human: Take your turn");
           
            // GET THE ACTION FROM THE HUMAN PLAYER
    Boolean validMove = false;
    while (!validMove) {
    // PROMPT FOR THE ACTION
    System.out.print("  Choose a Pile ID: ");
    int pileID = scanner.nextInt();
    System.out.print("  How many PEGS do you want to remove? ");
    int count = scanner.nextInt();
    Action myAction = new Action(pileID, count);
    // COLLECT ALL THE VALID ACTIONS BASED ON THE PILE ID SELECTED
    ArrayList<Action> allActions = getAvailableActions(pileID);
    // CHECK IF THE ACTION IS VALID BY DOING A LINEAR SEARCH OF VALID ACTIONS
    for (int i = 0; i < allActions.size(); i++) {
    if (myAction.equals(allActions.get(i))) {
    validMove = true;
    state.actOnState(myAction);
    break;
    }
    }
    if (!validMove)
    System.out.println("Invalid move, try again.");
    }
            } 
            // SCENARIO 2: AI AGENT'S TURN
            else {
            System.out.println("AI Agent: Take your turn");
                Action aiMove = ai.chooseAction(state);
                System.out.println("AI chooses: " + aiMove);
                state.actOnState(aiMove);
            }
            //CHECK IF THERE IS A WINNER 
            if (state.isWinState())
            break;
            //SWITCH PLAYER TURN
            humanTurn = !humanTurn;
        }
        
     // TASK 4: IF GAME IS OVER, DISPLAY THE WINNER AND CLOSE THE SCANNER.
      System.out.println("\nGame Over!");
      System.out.println("Winner is: " + ((humanTurn)? "Human Wins" : "AI wins"));
      scanner.close();
    }
    
    
    
    
    static public ArrayList<Action> getAvailableActions(int pileID) {
// TASK 1: INITIALIZES AN EMPTY SET
ArrayList<Action> actions = new ArrayList<>();
int maxPegs = state.getPegsInPile(pileID);
// TASK 2: BUILD AN ARRAYLIST OF ALL POSSIBLE ACTIONS AVAILABLE TO THE PLAYER
for (int c = 1; c <= maxPegs; c++) {
actions.add(new Action(pileID, c));
}
// TASK 3: RETURNS THE COMPLETE SET OF ACTIONS
return actions;
}
}