/**
 * Represents hostile entities that the player must fight.
 * These entities initiate combat with the player.
 */
public class Hostile extends Entity {
    private int difficultyLevel; // Level of difficulty, based on progression

    /**
     * Attacks the player by calculating damage.
     */
    public void attackPlayer(Player player) {
        int damage = Math.max(0, this.attack - player.calculateTotalDefense());
        player.takeDamage(damage);
    }

    /**
     * Scales the hostile entity's stats based on the number of rooms cleared.
     */
    public void scaleStats(int roomCount) {
        this.health = 20 + roomCount * 5;
        this.maxHealth = health;
        this.attack = 5 + roomCount * 2;
        this.defense = 2 + roomCount;
        this.speed = 3 + roomCount;
    }
}