import java.util.ArrayList;

/**
 * Represents the player character and manages inventory, equipment, and actions.
 */
public class Player extends Entity {
    private ArrayList<Item> inventory;
    private Item[] equippedItems;
    private int statPoints;

    /**
     * Allocates stat points to the player's base stats.
     * @param health Health points.
     * @param attack Attack value.
     * @param defense Defense value.
     * @param speed Speed value.
     */
    public void allocateStats(int health, int attack, int defense, int speed) {
        //stub
    }

    /**
     * Adds an item to the player's inventory if space is available.
     * @param item Item to add.
     * @return true if added, false if inventory is full.
     */
    public boolean addItem(Item item) {
        return false;
    }

    /**
     * Equips an item if it's equippable.
     * @param item Item to equip.
     * @return true if successful, false otherwise.
     */
    public boolean equipItem(Item item) {
        return false;
    }

    /**
     * Unequips an item from the specified equipment slot.
     * @param slotIndex Index of the slot to unequip.
     */
    public void unequipItem(int slotIndex) {
        //stub
    }

    /**
     * Uses a consumable item.
     * @param item Consumable item to use.
     */
    public void useItem(Consumable item) {
        //stub
    }

    /**
     * Returns a string representation of the player's inventory.
     * @return Inventory list as a string.
     */
    public String inventoryToString() {
        return null;
    }

    public int calculateTotalAttack() {
        return 0;
    }

    public int calculateTotalDefense() {
        return 0;
    }
}