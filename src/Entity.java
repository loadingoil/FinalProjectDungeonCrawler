import java.util.concurrent.ThreadLocalRandom;

/**
 * Abstract base class for all entities.
 */
public abstract class Entity {
    protected String name;
    protected int health;
    protected int maxHealth;
    protected int attack;
    protected int defense;
    protected int speed;
    protected int minDamage;
    protected int maxDamage;

    public void takeDamage(int damage) {
        damage = Math.max(0, damage);   // reject negative damage
        this.health = Math.max(0, this.health - damage);
    }

    /**
     * Sets both current and maximum health, plus attack, defense, and speed.
     */
    public void setStats(int health, int attack, int defense, int speed) {
        this.health = health;
        this.maxHealth = health;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        // Initialize our randomized damage range:
        this.minDamage = Math.max(1, attack / 2);
        this.maxDamage = attack;
    }

    // Added getters
    public int getHealth() {
        return health;
    }

    public String getName() {
        return name;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public int getAttack() {
        return ThreadLocalRandom.current().nextInt(minDamage, maxDamage + 1);
    }

    public int getDefense() {
        return defense;
    }

    public int getSpeed() {
        return speed;
    }
}