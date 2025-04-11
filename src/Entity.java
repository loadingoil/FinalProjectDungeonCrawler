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

    /**
     * Applies damage to the entity and reduces its health.
     * @param damage Amount of damage to apply.
     */
    public void takeDamage(int damage) {
        //stub
    }

    /**
     * Checks if the entity is still alive.
     * @return true if health > 0, false otherwise.
     */
    public boolean isAlive() {
        return false;
    }

    public String getName() {
        return null;
    }

    public int getAttack() {
        return 0;
    }

    public int getDefense() {
        return 0;
    }

    public int getSpeed() {
        return 0;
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
}