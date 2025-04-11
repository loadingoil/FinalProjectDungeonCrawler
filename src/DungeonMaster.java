/**
 * Manages the overall game, including room progression, player stats, and game state.
 */
public class DungeonMaster {
    private int score;
    private int roomCount;
    private Player player;
    private Room currentRoom;

    /**
     * Creates a new player character.
     * @param name The name of the player.
     * @param statDistribution Array of stats (health, attack, defense, speed) to allocate to the player.
     * @return The newly created player.
     */
    public Player createCharacter(String name, int[] statDistribution) {
        return null;
    }

    /**
     * Moves the player to the next room in the dungeon.
     * @return The next room.
     */
    public Room nextRoom() {
        return null;
    }

    /**
     * Advances the game by one turn, handling combat and interactions.
     */
    public void nextTurn() {
        //stub
    }

    /**
     * Displays the current score to the player.
     */
    public void presentScore() {
        //stub
    }

    /**
     * Handles the battle between the player and a hostile enemy.
     * @param player The player character.
     * @param enemy The hostile enemy.
     */
    public void handleBattle(Player player, Hostile enemy) {
        //stub
    }

    /**
     * Handles the interaction between the player and a neutral entity.
     * @param player The player character.
     * @param neutral The neutral entity.
     */
    public void handleInteraction(Player player, Neutral neutral) {
        //stub
    }
}