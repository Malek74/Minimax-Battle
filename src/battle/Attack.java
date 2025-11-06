package battle;

public class Attack {
    private int attackerIndex;
    private int defenderIndex;
    private Player attackerPlayer;
    private int value;

    public Attack(int attackerIndex, int defenderIndex, Player attackerPlayer) {
        this.attackerIndex = attackerIndex;
        this.defenderIndex = defenderIndex;
        this.attackerPlayer = attackerPlayer;
        this.value = value;
    }


    public int getAttackerIndex() {
        return attackerIndex;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public int getDefenderIndex() {
        return defenderIndex;
    }

    public Player getAttackerPlayer() {
        return attackerPlayer;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return attackerPlayer+"("+attackerIndex+","+defenderIndex+")";
    }
}
