import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Represents the player character.
 * Manages inventory, equipment, and stat calculations.
 */
public class Player extends Entity {
    // Default “base” stats before allocation
    private static final int DEFAULT_HEALTH = 100;
    private static final int DEFAULT_ATTACK = 10;
    private static final int DEFAULT_DEFENSE = 20;
    private static final int DEFAULT_SPEED = 20;

    // Maximum number of items the player can carry
    private static final int MAX_INVENTORY = 10;

    protected ArrayList<Item> inventory;
    private Item[] equippedItems;
    private int statPoints;

    // These start at the defaults, and will be bumped by allocateStats(...)
    private int baseHealth = DEFAULT_HEALTH;
    private int baseAttack = DEFAULT_ATTACK;
    private int baseDefense = DEFAULT_DEFENSE;
    private int baseSpeed = DEFAULT_SPEED;

    // Current live stats (health, attack, defense, speed)
    // These are set via setStats(...) in Entity
    // and modified by allocateStats(...) and applyEquipmentStats()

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
        // Initialize current stats to the default bases
        setStats(baseHealth, baseAttack, baseDefense, baseSpeed);
    }

    /**
     * Allocates starting stats by *adding* the given points
     * on top of the default base stats, then sets current stats.
     *
     * @param healthAlloc  points to add to Health
     * @param attackAlloc  points to add to Attack
     * @param defenseAlloc points to add to Defense
     * @param speedAlloc   points to add to Speed
     */
    public void allocateStats(int healthAlloc, int attackAlloc, int defenseAlloc, int speedAlloc) {
        // Bump the base stats
        this.baseHealth += healthAlloc;
        this.baseAttack += attackAlloc;
        this.baseDefense += defenseAlloc;
        this.baseSpeed += speedAlloc;

        // Update current stats to match the new bases
        setStats(baseHealth, baseAttack, baseDefense, baseSpeed);
    }

    /**
     * Adds an item to the inventory if there is room (max 10 items).
     *
     * @param item the item to add
     * @return true if added successfully, false if inventory is full
     */
    public boolean addItem(Item item) {
        if (inventory.size() < MAX_INVENTORY) {
            inventory.add(item);
            return true;
        }
        System.out.println("Cannot add " + item.getName() + ": inventory is full (" + MAX_INVENTORY + " items).");
        return false;
    }

    /**
     * Equips an item if it is equippable and a slot is available.
     *
     * @param item the item to equip
     * @return true if equipped successfully, false otherwise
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
     *
     * @param slotIndex index 0–3 of the slot to clear
     */
    public void unequipItem(int slotIndex) {
        if (slotIndex >= 0 && slotIndex < equippedItems.length && equippedItems[slotIndex] != null) {
            inventory.add(equippedItems[slotIndex]);
            equippedItems[slotIndex] = null;
        }
    }

    /**
     * Uses either a consumable or equipment from the inventory.
     * Equipment is equipped (if a slot is free) and then stats are reapplied.
     *
     * @param item the item to use or equip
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
        // Reset current stats to base values
        setStats(baseHealth, baseAttack, baseDefense, baseSpeed);

        // Sum up bonuses from each equipped Equipment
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

        // Apply bonuses on top of base stats
        setStats(baseHealth + bonusHealth, baseAttack + bonusAttack, baseDefense + bonusDefense, baseSpeed + bonusSpeed);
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
     * Heals the player for a random amount between half the base
     * and one-and-a-half times the base.
     *
     * @param baseAmount the “nominal” heal amount (e.g. potion’s healAmount)
     */
    public void heal(int baseAmount) {
        // half the base, but at least 1
        int minHeal = Math.max(1, baseAmount / 2);
        // 1.5x the base
        int maxHeal = baseAmount * 3 / 2;

        // roll the actual heal
        int actualHeal = ThreadLocalRandom.current().nextInt(minHeal, maxHeal + 1);

        // apply it
        this.health = Math.min(this.maxHealth, this.health + actualHeal);

        // feedback
        System.out.println(name + " heals for " + actualHeal + " HP (now " + this.health + "/" + this.maxHealth + ").");
    }

    /**
     * Returns a string representation of the inventory slots.
     *
     * @return inventory listing
     */
    public String inventoryToString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Inventory: [");

        for (int i = 0; i < inventory.size(); i++) {
            sb.append("Slot ").append(i + 1).append(": ").append(inventory.get(i).getName()).append(", ");
        }

        if (!inventory.isEmpty()) {
            sb.setLength(sb.length() - 2); // remove trailing ", "
        } else {
            sb.append("Empty");
        }

        sb.append("]");
        return sb.toString();
    }
}
