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

           // Parse Army B
           int healthB = Integer.parseInt(armyBTemp[i].trim());
           int damageB = Integer.parseInt(armyBTemp[i+1].trim());
           armyB[j] = new Soldier(healthB, damageB);
            j++;
       }


        String res="";
        res="Army A: \n";
        for(Soldier s: armyA){
            res+=s.toString()+"\n";
        }
        res+="Army B: \n";
        for(Soldier s: armyB){
            res+=s.toString()+"\n";
        }



        return res;

    }

    public boolean isValidInitialStateString(String armyA, String armyB, String startingPlayer){
        /**
         * Validates the format of the initial state string.
         *
         * @param s The initial state string to validate.
         * @return true if the string is valid, false otherwise.
         * **/

        if (armyA.isEmpty() || armyB.isEmpty()) {
            System.out.println("Invalid format: army definitions cannot be empty.");
            return false;
        }

        if(armyA.length()!=armyB.length()){
            System.out.println("Invalid format: both armies must have the same number of units.");
            return false;
        }

        if (startingPlayer.isEmpty()) {
            System.out.println("Invalid format: starting player cannot be empty.");
            return false;
        }

        return true;

    }

   
    public static void main(String[] args) {
        String testString = "100,20,80,15;120,25,90,10;A";
        BattleSolver solver = new BattleSolver();
        System.out.println(solver.parseInitialStateString(testString)); // Expected output: true

    }


}