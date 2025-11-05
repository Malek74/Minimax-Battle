package battle;

public class Attack {
    private int attackerIndex;
    private int defenderIndex;
    private Player attackerPlayer;

    public Attack(int attackerIndex, int defenderIndex, Player attackerPlayer) {
        this.attackerIndex = attackerIndex;
        this.defenderIndex = defenderIndex;
        this.attackerPlayer = attackerPlayer;
    }


    public int getAttackerIndex() {
        return attackerIndex;
    }

    public int getDefenderIndex() {
        return defenderIndex;
    }

    public Player getAttackerPlayer() {
        return attackerPlayer;
    }

}
