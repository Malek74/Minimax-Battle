package battle;

public class Soldier {
    private int health;
    private int damage;

    public Soldier(int health, int damage) {
        this.health = health;
        this.damage = damage;
    }

    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public void takeDamage(int damage) {
        health -= damage;
    }

    public String toString() {
        return "Soldier(Health: " + health + ", Damage: " + damage + ")";
    }
}
