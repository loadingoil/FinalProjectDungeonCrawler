/**
 * Abstract base for all hostile entities.
 */
public abstract class Hostile extends Entity {
    private final int difficultyLevel;

    protected Hostile(String name, int difficultyLevel) {
        this.name = name;
        this.difficultyLevel = difficultyLevel;
    }

    protected abstract int baseHealth();
    protected abstract int baseAttack();
    protected abstract int baseDefense();
    protected abstract int baseSpeed();

    public void scaleStats(int roomCount) {
        int healthInc  = roomCount * difficultyLevel * 3;
        int attackInc  = roomCount * difficultyLevel;
        int defenseInc = (roomCount * difficultyLevel) / 2;
        int speedInc   = roomCount / Math.max(1, difficultyLevel);

        int newHealth  = baseHealth()  + healthInc;
        int newAttack  = baseAttack()  + attackInc;
        int newDefense = baseDefense() + defenseInc;
        int newSpeed   = baseSpeed()   + speedInc;

        setStats(newHealth, newAttack, newDefense, newSpeed);
    }

    public void attackPlayer(Player player) {
        int damage = Math.max(0, this.attack - player.calculateTotalDefense());
        player.takeDamage(damage);
    }
}