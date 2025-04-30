import java.util.ArrayList;

/**
 * Represents the player character.
 * Manages inventory, equipment, and stat calculations.
 */
public class Player extends Entity {
    private static final int MAX_INVENTORY = 10;

    protected ArrayList<Item> inventory;
    private Item[] equippedItems;
    private int statPoints;

    // Base stats for equipment reset
    private int baseHealth = 100;
    private int baseAttack = 10;
    private int baseDefense = 20;
    private int baseSpeed = 20;

    /**
     * Constructs a new Player.
     *
     * @param name       the player's name
     * @param statPoints the points available for initial stat allocation
     */
    public Player(String name, int statPoints) {
        this.name = name;
        this.statPoints = statPoints;
        this.inventory = new ArrayList<>();
        this.equippedItems = new Item[4];
    }

    /**
     * Adds an item to the inventory if there is room (max 10 items).
     *
     * @return true if successful, false if inventory is full
     */
    public boolean addItem(Item item) {
        if (inventory.size() < MAX_INVENTORY) {
            inventory.add(item);
            return true;
        }
        System.out.println("Cannot add " + item.getName() + ": inventory is full ("
                + MAX_INVENTORY + " items).");
        return false;
    }

    /**
     * Equips an item if it is equippable and a slot is available.
     *
     * @return true if successful
     */
    public boolean equipItem(Item item) {
        if (item.isEquippable() && inventory.remove(item)) {
            for (int i = 0; i < equippedItems.length; i++) {
                if (equippedItems[i] == null) {
                    equippedItems[i] = item;
                    return true;
                }
            }
            // no free slot: put it back
            inventory.add(item);
        }
        return false;
    }

    /**
     * Unequips an item at a specific slot index.
     */
    public void unequipItem(int slotIndex) {
        if (slotIndex >= 0
                && slotIndex < equippedItems.length
                && equippedItems[slotIndex] != null) {
            inventory.add(equippedItems[slotIndex]);
            equippedItems[slotIndex] = null;
        }
    }

    /**
     * Uses either a consumable or equipment from the inventory.
     * Equipment is equipped (if a slot is free) and then stats are reapplied.
     */
    public void useItem(Item item) {
        if (item.isEquippable()) {
            // Try to equip
            if (equipItem(item)) {
                System.out.println(item.getName() + " equipped!");
                applyEquipmentStats();
            } else {
                System.out.println("No free slot to equip " + item.getName());
            }
        } else {
            // Try to consume as a consumable
            if (inventory.remove(item)) {
                item.consume(this);
            } else {
                System.out.println(item.getName() + " cannot be used or consumed!");
            }
        }
    }

    /**
     * Resets stats to base and reapplies equipment bonuses.
     */
    public void applyEquipmentStats() {
        // Reset to base
        setStats(baseHealth, baseAttack, baseDefense, baseSpeed);

        // Sum up bonuses
        int bonusHealth = 0;
        int bonusAttack = 0;
        int bonusDefense = 0;
        int bonusSpeed = 0;

        for (Item item : equippedItems) {
            if (item instanceof Equipment) {
                Equipment eq = (Equipment) item;
                bonusHealth += eq.getHealthBonus();
                bonusAttack += eq.getAttackBonus();
                bonusDefense += eq.getDefenseBonus();
                bonusSpeed += eq.getSpeedBonus();
            }
        }

        // Apply bonuses on top of base
        // (setStats sets maxHealth, attack, defense, speed)
        setStats(
                baseHealth + bonusHealth,
                baseAttack + bonusAttack,
                baseDefense + bonusDefense,
                baseSpeed + bonusSpeed
        );
    }

    /**
     * Calculates the total defense including equipment bonuses.
     *
     * @return total defense value
     */
    public int calculateTotalDefense() {
        int total = this.defense;
        for (Item item : equippedItems) {
            if (item instanceof Equipment) {
                total += ((Equipment) item).getDefenseBonus();
            }
        }
        return total;
    }

    /**
     * Heals the player by the given amount, without exceeding maxHealth.
     *
     * @param amount the number of HP to restore
     */
    public void heal(int amount) {
        this.health = Math.min(this.maxHealth, this.health + amount);
        System.out.println(name + " heals for " + amount +
                " HP (now " + this.health + "/" + this.maxHealth + ").");
    }

    /**
     * Returns a string representation of the inventory slots.
     */
    public String inventoryToString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Inventory: [");

        for (int i = 0; i < inventory.size(); i++) {
            sb.append("Slot ").append(i + 1)
                    .append(": ").append(inventory.get(i).getName())
                    .append(", ");
        }

        if (!inventory.isEmpty()) {
            sb.setLength(sb.length() - 2); // remove trailing comma + space
        } else {
            sb.append("Empty");
        }

        sb.append("]");
        return sb.toString();
    }
}