package battle;

import java.util.ArrayList;

public class BattleSolver {


    public Node initialNode; // this attribute MUST be used to store the initial node in the search tree
    public String armyAData;
    public String armyBData;
    
    public Soldier[] armyA;
    public Soldier[] armyB;
    public String startingPlayer;
    private int nodesCounter;

    public BattleSolver() {
        this.nodesCounter = 0;
    }

    public String solve(String initialStateString, boolean ab, boolean visualize){
       /**
     * Uses minimax search, with or without alpha-beta pruning, to find the optimal
     * sequence of actions to win the battle game.
     *
     * @param initialStateString A provided string that defines the parameters of the
     * game instance. It specifies the initial health 
     * and damage values for each army and the starting player.
     * example:health0A, damage0A, health1A, damage1A, ...healthiA, damageiA;
     * health0B, damage0B, health1B, damage1B, ...healthjB, damagejB;StartingPlayer;
     
     * @param ab A boolean flag indicating whether alpha-beta pruning should be applied.
     * 
     * @param visualize A Boolean parameter to enable (optional) console visualization
     * of the state information for each step of the discovered solution.
     * **/

        String sol="";
        String initialGame=parseInitialStateString(initialStateString);
        System.out.println("Initial Game State:\n"+initialGame);

        if(ab){
            //check if initial state is terminal
            if(initialNode.isTerminal()){
                int score= initialNode.utility(initialNode.getCurrentPlayer());
                return ";" + score + ";" + nodesCounter + ";";
            }

            return alphaBetaPruning(initialNode);
        }
        else{

            //check if initial state is terminal
            if(initialNode.isTerminal()){
                int score= initialNode.utility(initialNode.getCurrentPlayer());
                return ";" + score + ";" + nodesCounter + ";";
            }

            return minimax(initialNode);
        }
        
    }

    private String minimax(Node startingNode){
        String attackSeq="";
        Attack bestAction;
        Node curr= startingNode;

        while(!curr.isTerminal()){
            if(curr.getCurrentPlayer()== initialNode.getCurrentPlayer()){
                bestAction= maxTurn(curr);
            }
            else{
                bestAction=minTurn(curr);
            }    

        attackSeq+= bestAction.toString()+",";
        curr= curr.result(bestAction);
        }
        int score=curr.utility(initialNode.getCurrentPlayer());
        
        return attackSeq.substring(0, attackSeq.length()-1) + ";" + score+ ";" + nodesCounter+ ";";
    }

    private String alphaBetaPruning(Node startingNode){
        String attackSeq="";
        Attack bestAction;
        Node curr= startingNode;

        while(!curr.isTerminal()){
            if(curr.getCurrentPlayer()== initialNode.getCurrentPlayer()){
                bestAction= maxTurnAlphaBeta(curr, Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
            else{
                bestAction=minTurnAlphaBeta(curr, Integer.MIN_VALUE, Integer.MAX_VALUE);
            }    

        attackSeq+= bestAction.toString()+",";
        curr= curr.result(bestAction);
        }
        int score=curr.utility(initialNode.getCurrentPlayer());
        
        return attackSeq.substring(0, attackSeq.length()-1) + ";" + score+ ";" + nodesCounter+";";
    }

    
    public String parseInitialStateString(String initialStateString){
        /**
         * Parses the initial state string to extract army parameters and starting player.
         *
         * @param initialStateString The initial state string to parse.
         * **/
        String[] parts = initialStateString.split(";");

        if(parts.length != 3){
            return "Invalid Initial State String Format";
        }


        armyAData = parts[0].trim();
        armyBData = parts[1].trim();
        startingPlayer = parts[2].trim();

        isValidInitialStateString(armyAData, armyBData, startingPlayer);

        String[] armyATemp= armyAData.split(",");
        String[] armyBTemp= armyBData.split(",");
        
        if(armyBTemp[0].equals("")){
            armyBTemp= new String[0];
        }

        if(armyATemp[0].equals("")){
            armyATemp= new String[0];
        }

        armyA= new Soldier[armyATemp.length/2];
        armyB= new Soldier[armyBTemp.length/2];
    
        int j=0;
       for (int i=0 ; i<armyATemp.length; i+=2){
           int healthA = Integer.parseInt(armyATemp[i].trim());
           int damageA = Integer.parseInt(armyATemp[i+1].trim());
           armyA[j] = new Soldier(healthA, damageA);
           j++;
       }

       j=0;
       for (int i=0;i<armyBTemp.length; i+=2){
           int healthB = Integer.parseInt(armyBTemp[i].trim());
           int damageB = Integer.parseInt(armyBTemp[i+1].trim());
           armyB[j] = new Soldier(healthB, damageB);
           j++;
       }

        this.initialNode = new Node(armyA, armyB, startingPlayer.equals("A") ? Player.A : Player.B);
        return initialNode.toString();

    }

    public boolean isValidInitialStateString(String armyA, String armyB, String startingPlayer){
        /**
         * Validates the format of the initial state string.
         *
         * @param s The initial state string to validate.
         * @return true if the string is valid, false otherwise.
         * **/
        

        if (armyA.isEmpty() && armyB.isEmpty()) {
            System.out.println("Invalid format: army definitions cannot be empty.");
            return false;
        }

        if ( armyAData.split(",").length % 2 != 0 && !armyAData.isEmpty()) {
            System.err.println("Invalid format: Army A has an odd number of data points.");
            return false;
        }

        if (armyBData.split(",").length % 2 != 0 && !armyBData.isEmpty()) {
            System.err.println("Invalid format: Army B has an odd number of data points.");
            return false;
        }

        if (!startingPlayer.equals("A") && !startingPlayer.equals("B")) {
            System.out.println("Invalid format: starting player must be 'A' or 'B'.");
            return false;
        }
        return true;

    }

    public static void main(String[] args) {
        
        //test sting where A has 2 soldiers & B 2 soldiers 
        String initialState = "10,10;;A;";
        BattleSolver solver = new BattleSolver();
        String result = solver.solve(initialState, false, false);

        System.out.println(result);

    }

    public String displayArmy(Soldier[] army){
        StringBuilder sb = new StringBuilder();
        for (Soldier soldier : army) {
            sb.append(soldier.toString()).append("\n");
        }
        return sb.toString();
    }

    public Attack maxTurn(Node node){
        Attack bestAttack=null;
        
        if(node.isTerminal()){
            bestAttack=new Attack(-1,-1, null);
            bestAttack.setValue(node.utility(initialNode.getCurrentPlayer()));
            return bestAttack;}

        nodesCounter++;
        ArrayList<Attack> possibleActions= node.actions();
        Attack temp;
        int bestVal= Integer.MIN_VALUE;
        for(Attack action: possibleActions){
            temp=minTurn(node.result(action));
            if(temp.getValue() > bestVal){
                bestVal= temp.getValue();
                bestAttack= action;
                bestAttack.setValue(bestVal);
            }
        }
        return bestAttack;
    } 

    public Attack minTurn(Node node){

        if(node.isTerminal()){
            Attack bestAttack=new Attack(-1,-1, null);
            bestAttack.setValue(node.utility(initialNode.getCurrentPlayer()));
            return bestAttack;
        }
        nodesCounter++;


        ArrayList<Attack> possibleActions= node.actions();
        int bestVal= Integer.MAX_VALUE;
        Attack bestAttack=null;

        Attack temp;
        for(Attack action: possibleActions){
            temp=maxTurn(node.result(action));
            if(temp.getValue() < bestVal){
                bestAttack= action;
                bestVal=  temp.getValue();
                bestAttack.setValue(bestVal);
        }
        }
        return bestAttack;
    }

    public Attack maxTurnAlphaBeta(Node node, int alpha, int beta){

        Attack bestAttack;
        if (node.isTerminal()){
            bestAttack = new Attack(-1, -1, null);
            bestAttack.setValue(node.utility(initialNode.getCurrentPlayer()));
            return bestAttack;
        }

        nodesCounter++;
        ArrayList<Attack> possibleActions = node.actions();
        bestAttack = null;
        Attack temp;
        int bestVal = Integer.MIN_VALUE;
        
        for (Attack action : possibleActions){
            temp= minTurnAlphaBeta(node.result(action), alpha, beta);
            if(temp.getValue() > bestVal){
                bestVal = temp.getValue();
                alpha = Math.max(alpha, bestVal);
                bestAttack = action;
                bestAttack.setValue(bestVal);
                if (beta <= alpha){
                    return bestAttack;
                }
            }
        }
        return bestAttack;
    }

    public Attack minTurnAlphaBeta(Node node, int alpha, int beta){
        Attack bestAttack = null;

        if(node.isTerminal()){
            bestAttack = new Attack(-1,-1, null);
            bestAttack.setValue(node.utility(initialNode.getCurrentPlayer()));
            return bestAttack;
        }

        nodesCounter++;

        Attack temp;
        ArrayList<Attack> possibleActions= node.actions();
        int bestVal= Integer.MAX_VALUE;

        for(Attack action: possibleActions){
            temp= maxTurnAlphaBeta(node.result(action), alpha, beta);
            if(temp.getValue() <bestVal){
                bestVal= temp.getValue();
                beta = Math.min(beta, bestVal);
                bestAttack= action;
                bestAttack.setValue(bestVal);
                if (beta <= alpha){
                    return bestAttack;
                }
            }
        }

        return bestAttack;
    }
}