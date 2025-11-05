package battle;



public class BattleSolver {


    public Node initialNode; // this attribute MUST be used to store the initial node in the search tree
    public String armyAData;
    public String armyBData;
    
    public Soldier[] armyA;
    public Soldier[] armyB;
    public String startingPlayer;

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
        
        return sol;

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

       String res= "Army A"+" ("+armyA.length+" soldiers):\n";
        res+="--------------------\n";
        res+=displayArmy(armyA)+ "\n";

       

        res+="Army B"+" ("+armyB.length+" soldiers):\n";
        res+="--------------------\n";
        res+=displayArmy(armyB);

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

         //TODO:check if army can be empty or not
        if (armyA.isEmpty() || armyB.isEmpty()) {
            System.out.println("Invalid format: army definitions cannot be empty.");
            return false;
        }

        if (armyA.isEmpty() && armyB.isEmpty()) {
            System.out.println("Invalid format: army definitions cannot be empty.");
            return false;
        }

        if ( armyAData.split(",").length % 2 != 0) {
            System.err.println("Invalid format: Army A has an odd number of data points.");
            return false;
        }

        if (armyBData.split(",").length % 2 != 0) {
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
        String testString = "100,20,80,15,110,25;120,25,90,10;A";
        BattleSolver solver = new BattleSolver();
        System.out.println(solver.parseInitialStateString(testString)); // Expected output: true

    }

    public String displayArmy(Soldier[] army){
        StringBuilder sb = new StringBuilder();
        for (Soldier soldier : army) {
            sb.append(soldier.toString()).append("\n");
        }
        return sb.toString();
    }

    
}