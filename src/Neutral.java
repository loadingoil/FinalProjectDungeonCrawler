/**
 * Represents neutral entities that the player can interact with.
 * These entities will not initiate combat.
 */
public class Neutral extends Entity {

    /**
     * Interacts with the player. Specific behavior depends on the entity.
     * @param player The player character.
     */
    public void interact(Player player) {
        System.out.println(name + " interacts with " + player.getName() + ".");
    }
}