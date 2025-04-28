/**
 * Abstract base class for all entities in the game (players, enemies, NPCs).
 */
public abstract class Entity {
    protected String name; // Name of the entity
    protected int health; // Current health points
    protected int maxHealth; // Maximum health points
    protected int attack; // Attack value
    protected int defense; // Defense value
    protected int speed; // Speed value

    /**
     * Applies damage to the entity and reduces its health.
     * @param damage Amount of damage to apply.
     */
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
    }

    /**
     * Checks if the entity is still alive.
     * @return true if health > 0, false otherwise.
     */
    public boolean isAlive() {
        return health > 0;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public String getName() {
        return name;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getSpeed() {
        return speed;
    }

    /**
     * Sets the entity's base stats.
     * @param health Health points.
     * @param attack Attack value.
     * @param defense Defense value.
     * @param speed Speed value.
     */
    public void setStats(int health, int attack, int defense, int speed) {
        this.health = health;
        this.maxHealth = health;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
    }
}
