/**
 * Represents non-playable characters (NPCs) that the player can interact with.
 * NPCs may offer items or dialogue to the player.
 */
public class NPC extends Neutral {
    private String dialogue; // The dialogue the NPC will say

    public NPC(String name, int health, int attack, int defense, int speed, String dialogue) {
        setStats(health, attack, defense, speed);
        this.name = name;
        this.dialogue = dialogue;
    }

    /**
     * Initiates conversation with the NPC and displays their dialogue.
     */
    public void talk() {
        System.out.println(name + " says: " + dialogue);
    }

    /**
     * Gives an item to the player.
     * @param player The player character.
     * @param item The item being given to the player.
     */
    public void giveItem(Player player, Item item) {
        // I assume it will work with:
        player.addItem(item);
    }
}