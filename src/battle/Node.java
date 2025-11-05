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
        for(int i = 0; i < armyA.length; i++){
            Soldier soldier = armyA[i];
            this.armyA[i] = new Soldier(soldier.getHealth(), soldier.getDamage());
        }

        this.armyB = new Soldier[armyB.length];
        for(int i = 0; i < armyB.length; i++){
            Soldier soldier = armyB[i];
            this.armyB[i] = new Soldier(soldier.getHealth(), soldier.getDamage());
        }

        this.value = 0; // default value, can be modified later
        this.currentPlayer = currentPlayer;
    }

    public Node(Soldier[] armyA, Soldier[] armyB,int value, Player currentPlayer) {
        
        this.armyA = new Soldier[armyA.length];
        for(int i = 0; i < armyA.length; i++){
            Soldier soldier = armyA[i];
            this.armyA[i] = new Soldier(soldier.getHealth(), soldier.getDamage());
        }

        this.armyB = new Soldier[armyB.length];
        for(int i = 0; i < armyB.length; i++){
            Soldier soldier = armyB[i];
            this.armyB[i] = new Soldier(soldier.getHealth(), soldier.getDamage());
        }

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

    public int utility(char startingPlayer){
        int totalHealthA=getTotalHealth(armyA);
        int totalHealthB=getTotalHealth(armyB);

        if(startingPlayer=='A' ){
            if(totalHealthA>0){
                return totalHealthA;
            }
            else{
                return -totalHealthB;
            }
        }
        else if(startingPlayer=='B' ){
            if(totalHealthB>0){
                return totalHealthB;
            }
            else{
                return -totalHealthA;
            }
        }
        return 0;
}
    public void actions(){
        //to be implemented
    }

    public ArrayList<Attack> getPossibleAttacks(){
        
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

}