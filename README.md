# Minimax Battle

This project is an implementation of an adversarial search agent for a turn-based battle game. The agent uses the Minimax algorithm, with and without Alpha-Beta Pruning, to determine the optimal sequence of moves to win the game.

This project was developed for the ***"Introduction to Artificial Intelligence"*** course (Winter Term 2025).

## 🚀 Project Goal

The primary objective is to implement the `solve` function in `BattleSolver.java`, which can play a turn-based battle game. The implementation is required in two forms:
1.  Using the standard **Minimax** algorithm.
2.  Using **Minimax with Alpha-Beta Pruning** for optimization.

---

## 📜 Game Rules

The game is played by two players, each controlling an army of units.

* **Units:** Each unit has a specific `health` and `damage` value. A unit's damage is constant.
* **Turns:** Players take turns attacking. A move consists of choosing one of your living units to attack one of the opponent's living units.
* **Damage:** An attack reduces the target unit's health by the attacking unit's damage amount. A unit's health cannot go below zero.
* **Defeat:** When a unit's health reaches 0, it is removed from the team and can no longer attack or be attacked.
* **Game End:** The game ends when the total health of one player's entire army becomes 0. The other player is the winner.
* **Scoring:** The utility value of a terminal (end-game) state is the total remaining health of the **starting player's** army if they win, or **-1 times** the total remaining health of the other army if they lose.

---

## 💻 Implementation Details

The core logic is contained within the `BattleSolver.java` class, which must be implemented within a provided starter folder.

### Main Function: `solve()`

The `solve` function is the main entry point for the search agent.

`public String solve(String initialStateString, boolean ab, boolean visualize)`

* `initialStateString`: A string defining the entire starting state of the game.
    * **Format:** `"healthA1,damageA1,...:healthB1,damageB1,...;StartingPlayer;"`
    * **Example:** `"3,1,4,2;3,5;A;"`
* `ab` (boolean): A flag to control the algorithm:
    * `false`: Use standard Minimax.
    * `true`: Use Minimax with Alpha-Beta Pruning.
* `visualize` (boolean): An optional flag to print the solution steps to the console.

### Output Format

The `solve` function must return a single string with three parts, separated by semicolons and ending with a semicolon:

`plan;score;nodesExpanded;`

1.  **`plan`:** A comma-separated list of actions in the format `Player(attacker index, target index)`.
    * **Example:** `A(1,0),B(0,1),A(0,0)`
2.  **`score` (Utility):** The final score of the terminal state from the *starting player's* perspective.
    * **If starting player wins:** `(Total remaining health of their army)`
    * **If starting player loses:** `-1 * (Total remaining health of the opponent's army)`
3.  **`nodesExpanded`:** The total number of nodes expanded during the search.

---

## 📂 Project Structure

This project uses a provided starter folder structure. Per the requirements, existing files must not be moved or deleted.

aiproject1/   
  ├── src/ 
    ├── battle/  
    │   ├── BattleSolver // Main class to implement 
    │   └── Node // Class for a search-tree node 
    └── tests/ 
        ├── battleTestsPublic // Public JUnit tests 
        └── BattleGameChecker // Helper class for tests
