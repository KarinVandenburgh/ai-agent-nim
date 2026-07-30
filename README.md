# Nim Peg Game AI Agent (Java + Q-Learning)

A Java implementation of the classic **Nim peg-removal game**, featuring an AI agent trained via **Q-learning** reinforcement learning to play optimally against a human opponent.

## Game Rules

- The game starts with 4 piles of pegs: `[1, 3, 5, 7]`.
- Players alternate turns, each removing 1 or more pegs from a **single** pile.
- The player who removes the **last peg** wins the game.

## How It Works

This project pits two AI agents against each other in thousands of simulated games to learn optimal strategy before facing a human player.

- **`State`** — represents the current pile configuration and checks for a win condition.
- **`Action`** — represents a move: which pile to remove pegs from, and how many.
- **`StateActionPair`** — a hashable key combining a state and an action, used to index the Q-table.
- **`AIAgent`** — maintains a Q-table (`HashMap<StateActionPair, Double>`) and chooses actions using an epsilon-greedy strategy (exploration vs. exploitation). Updates Q-values using the standard Q-learning update rule.
- **`Trainer`** — runs self-play training games between two agents, rewarding wins, punishing losses, and giving neutral rewards for in-progress moves.
- **`Environment`** — handles interactive gameplay between a human (via console input) and a trained AI agent.
- **`MyMain`** — entry point: trains the agents, then launches a human-vs-AI match.

## Reinforcement Learning Approach

- **Algorithm:** Q-learning (model-free, off-policy TD learning)
- **Learning rate (α):** 0.1
- **Discount factor (γ):** 0.9
- **Exploration rate (ε):** 0.1 during training, set to `0.0` after training completes (fully greedy/optimal play)
- **Rewards:**
  - `+1.0` for a winning move
  - `-1.0` for the move that led to a loss
  - `0.0` for neutral, in-progress moves

Two agents are trained against each other for a configurable number of games (e.g., 10,000 vs. 100,000), allowing comparison of how training volume affects the agent's strategy quality and win rate against humans.

## Running the Project

```bash
# Compile
javac -d out src/karin/*.java

# Run
java -cp out karin.MyMain
```

You'll be prompted to enter a pile ID and a count of pegs to remove on your turn, e.g.:

```
Choose a Pile ID: 0
How many PEGS do you want to remove? 1
```

## Project Structure

```
karin/
├── Action.java
├── AIAgent.java
├── Environment.java
├── MyMain.java
├── State.java
├── StateActionPair.java
└── Trainer.java
```

## Possible Extensions

- Persist the Q-table to disk so training doesn't need to rerun each session.
- Experiment with different learning rates, discount factors, and exploration schedules.
- Add a GUI instead of console-based play.
