package battle;

public class Attack {
    private final int attackerIndex;
    private final int defenderIndex;
    private final Player attackerPlayer;
    private int value;

    public Attack(int attackerIndex, int defenderIndex, Player attackerPlayer) {
        this.attackerIndex = attackerIndex;
        this.defenderIndex = defenderIndex;
        this.attackerPlayer = attackerPlayer;
        this.value = 0;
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
