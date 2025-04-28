/**
 * Abstract base for all hostile entities.  Uses subclass-provided base stats
 * and a shared scaling algorithm that layers on roomCount and difficulty.
 */
public abstract class Hostile extends Entity {
    // How aggressively this mob scales per room
    final int difficultyLevel;

    /**
     * @param difficultyLevel multiplier for per-room stat increases
     */
    protected Hostile(int difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    // Subclasses must provide their own base stats:
    protected abstract int baseHealth();
    protected abstract int baseAttack();
    protected abstract int baseDefense();
    protected abstract int baseSpeed();

    /**
     * Recomputes stats each time you enter a new room.
     * Always builds off the subclass's base values.
     */
    public void scaleStats(int roomCount) {
        int healthInc  = roomCount * difficultyLevel * 3;
        int attackInc  = roomCount * difficultyLevel;
        int defenseInc = (roomCount * difficultyLevel) / 2;
        int speedInc   = roomCount / Math.max(1, difficultyLevel);

        int newHealth  = baseHealth()  + healthInc;
        int newAttack  = baseAttack()  + attackInc;
        int newDefense = baseDefense() + defenseInc;
        int newSpeed   = baseSpeed()   + speedInc;

        // reset both current health and maxHealth, plus other stats
        setStats(newHealth, newAttack, newDefense, newSpeed);
    }

    /**
     * Standard attack routine against the player
     */
    public void attackPlayer(Player player) {
        int damage = Math.max(0, this.attack - player.calculateTotalDefense());
        player.takeDamage(damage);
    }
}