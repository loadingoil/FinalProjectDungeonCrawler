/**
 * Abstract base class for all entities in the game (players, enemies, NPCs).
 */
public abstract class Entity {
    protected String name;
    protected int health;
    protected int maxHealth;
    protected int attack;
    protected int defense;
    protected int speed;

    public Entity(String name, int health, int attack, int defense, int speed) {
    }

    /**
     * Applies damage to the entity and reduces its health.
     * @param damage Amount of damage to apply.
     */
    public void takeDamage(int damage) {
        health-=damage;
    }

    /**
     * Checks if the entity is still alive.
     * @return true if health > 0, false otherwise.
     */
    public boolean isAlive() {
        return health > 0;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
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
        //stub
    }

    /**
     * Sets the health of the entity.
     * @param health The new health value.
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Sets the attack value of the entity.
     * @param attack The new attack value.
     */
    public void setAttack(int attack) {
        this.attack = attack;
    }

    /**
     * Sets the defense value of the entity.
     * @param defense The new defense value.
     */
    public void setDefense(int defense) {
        this.defense = defense;
    }

    /**
     * Sets the speed value of the entity.
     * @param speed The new speed value.
     */
    public void setSpeed(int speed) {
        this.speed = speed;
    }

}