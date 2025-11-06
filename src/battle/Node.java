package battle;

import java.util.ArrayList;

public class Node {

    //you can add a state representation attribute or any other attributes you need
    private int value;
    private Soldier[] armyA;
    private Soldier[] armyB;
    private Player currentPlayer;

    public Node(){
        this.value = 0;
    }

    public Node(Soldier[] armyA, Soldier[] armyB, Player currentPlayer) {

        this.armyA = new Soldier[armyA.length];
        copyArmy(armyA, this.armyA);

        this.armyB = new Soldier[armyB.length];
        copyArmy(armyB, this.armyB);

        this.value = 0; // default value, can be modified later
        this.currentPlayer = currentPlayer;
    }

    public Node(Soldier[] armyA, Soldier[] armyB,int value, Player currentPlayer) {
        
        this.armyA = new Soldier[armyA.length];
        copyArmy(armyA, this.armyA);

        this.armyB = new Soldier[armyB.length];
        copyArmy(armyB, this.armyB);

        this.value = value;
        this.currentPlayer = currentPlayer;
    }


    public int getValue() {
        // you are allowed to modify this implementation, but it must return the value of this node.
        return value;
    }

    //getter & setters
    public Soldier[] getArmyA() {
        return armyA;
    }
    public Soldier[] getArmyB() {
        return armyB;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }
    public void setValue(int value) {
        this.value = value;
    }

    public boolean isTerminal() {
        if(getTotalHealth(armyA) == 0){
            return true;
        }

        if(getTotalHealth(armyB) == 0){
            return true;
        }

        return false;
    }

    public int utility(Player startingPlayer){
        int totalHealthA=getTotalHealth(armyA);
        int totalHealthB=getTotalHealth(armyB);

        if(startingPlayer==Player.A ){
            if(totalHealthA>0){
                return totalHealthA;
            }
            else{
                return -totalHealthB;
            }
        }
        else if(startingPlayer==Player.B ){
            if(totalHealthB>0){
                return totalHealthB;
            }
            else{
                return -totalHealthA;
            }
        }
        return 0;
}
  
    public ArrayList<Attack> actions(){
        ArrayList<Attack> possibleAttacks = new ArrayList<>();

        if(currentPlayer == Player.A){
            for(int i = 0; i < armyA.length; i++){
                Soldier attacker = armyA[i];
                if(attacker.getHealth() > 0){
                    for(int j = 0; j < armyB.length; j++){
                        Soldier defender = armyB[j];
                        if(defender.getHealth() > 0){
                            possibleAttacks.add(new Attack(i, j, Player.A));
                        }
                    }
                }
            }
        } else {
            for(int i = 0; i < armyB.length; i++){
                Soldier attacker = armyB[i];
                if(attacker.getHealth() > 0){
                    for(int j = 0; j < armyA.length; j++){
                        Soldier defender = armyA[j];
                        if(defender.getHealth() > 0){
                            possibleAttacks.add(new Attack(i, j, Player.B));
                        }
                    }
                }
            }
        }
        return possibleAttacks;
    }


    public Node result(Attack action){
        Node newState = new Node(this.getArmyA(), this.getArmyB(), 0, action.getAttackerPlayer());
        newState.currentPlayer = this.currentPlayer == Player.A ? Player.B : Player.A;

        if(action.getAttackerPlayer() == Player.A){
           Soldier attacker=newState.armyA[action.getAttackerIndex()];
           Soldier defender=newState.armyB[action.getDefenderIndex()];
           defender.takeDamage(attacker.getDamage());
        }

        else{
           Soldier attacker=newState.armyB[action.getAttackerIndex()];
           Soldier defender=newState.armyA[action.getDefenderIndex()];
           defender.takeDamage(attacker.getDamage());
        }
        return newState;

    }
    private int getTotalHealth(Soldier[] army) {
        int totalHealth = 0;
        for (Soldier soldier : army) {
            totalHealth += soldier.getHealth();
        }
        return totalHealth;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Node State (Player ").append(currentPlayer).append("'s Turn):\n");
        sb.append("Army A (").append(armyA.length).append(" soldiers):\n");
        sb.append("--------------------\n");
        for (Soldier soldier : armyA) {
            sb.append(soldier.toString()).append("\n");
        }
        sb.append("\nArmy B (").append(armyB.length).append(" soldiers):\n");
        sb.append("--------------------\n");
        for (Soldier soldier : armyB) {
            sb.append(soldier.toString()).append("\n");
        }
        return sb.toString();
    }

    private void copyArmy(Soldier[] source, Soldier[] destination) {
        for (int i = 0; i < source.length; i++) {
            destination[i] = new Soldier(source[i].getHealth(), source[i].getDamage());
        }
    }
}