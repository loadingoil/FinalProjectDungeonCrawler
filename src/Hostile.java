/**
 * Represents hostile entities that the player must fight.
 * These entities initiate combat with the player.
 */
public class Hostile extends Entity {
    private int difficultyLevel;

    /**
     * Attacks the player with the entity's attack value.
     * @param player The player character.
     */
    public void attackPlayer(Player player) {
        //stub
    }

    /**
     * Adjusts the enemy's stats based on how many rooms the player has completed.
     * @param roomCount The number of rooms the player has completed.
     */
    public void scaleStats(int roomCount) {
        //stub
    }
}