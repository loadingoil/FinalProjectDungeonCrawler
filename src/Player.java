import java.util.ArrayList;

/**
 * Represents the player character.
 * Manages inventory, equipment, and stat calculations.
 */
public class Player extends Entity {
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
     * @param name the player's name
     * @param statPoints the points available for initial stat allocation
     */
    public Player(String name, int statPoints) {
        this.name = name;
        this.statPoints = statPoints;
        this.inventory = new ArrayList<>();
        this.equippedItems = new Item[4];
    }

    /**
     * Allocates starting stats and records base stats for later equipment calculations.
     */
    public void allocateStats(int health, int attack, int defense, int speed) {
        setStats(health, attack, defense, speed);
        this.baseHealth  += health;
        this.baseAttack  += attack;
        this.baseDefense += defense;
        this.baseSpeed   += speed;
    }

    /**
     * Adds an item to the inventory if there is space.
     * @return true if successful
     */
    public boolean addItem(Item item) {
        if (inventory.size() < 10) {
            inventory.add(item);
            return true;
        }
        return false;
    }

    /**
     * Equips an item if it is equippable and a slot is available.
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
            // if no free slot, return it to inventory
            inventory.add(item);
        }
        return false;
    }

    /**
     * Unequips an item at a specific slot index.
     */
    public void unequipItem(int slotIndex) {
        if (slotIndex >= 0 && slotIndex < equippedItems.length && equippedItems[slotIndex] != null) {
            inventory.add(equippedItems[slotIndex]);
            equippedItems[slotIndex] = null;
        }
    }

    /**
     * Uses a consumable item from the inventory.
     */
    public void useItem(Item item) {
        if (!item.isEquippable() && inventory.remove(item)) {
            item.consume(this);
        } else if (item.isEquippable()) {
            if (equipItem(item)) {
                System.out.println(item.getName() + " equipped!");
            } else {
                System.out.println("No free slot to equip " + item.getName());
            }
        } else {
            System.out.println(item.getName() + " cannot be used or consumed!");
        }
    }


    /**
     * Resets stats to base and reapplies equipment bonuses.
     */
    public void applyEquipmentStats() {
        setStats(baseHealth, baseAttack, baseDefense, baseSpeed);

        int bonusHealth = 0, bonusAttack = 0, bonusDefense = 0, bonusSpeed = 0;
        for (Item item : equippedItems) {
            if (item instanceof Equipment) {
                Equipment eq = (Equipment) item;
                bonusHealth  += eq.getHealthBonus();
                bonusAttack  += eq.getAttackBonus();
                bonusDefense += eq.getDefenseBonus();
                bonusSpeed   += eq.getSpeedBonus();
            }
        }

        setStats(
                maxHealth + bonusHealth,
                attack    + bonusAttack,
                defense   + bonusDefense,
                speed     + bonusSpeed
        );
    }

    /**
     * Calculates the total defense including equipment bonuses.
     * @return total defense value
     */
    public int calculateTotalDefense() {
        int total = this.defense;
        for (Item item : equippedItems) {
            if (item instanceof Equipment) {
                total += ((Equipment)item).getDefenseBonus();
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
        // Increase health, but cap at maxHealth
        this.health = Math.min(this.maxHealth, this.health + amount);
        System.out.println(name + " heals for " + amount + " HP (now "
                + this.health + "/" + this.maxHealth + ").");
    }

    public String inventoryToString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Inventory: [");

        for (int i = 0; i < inventory.size(); i++) {
            sb.append("Slot ").append(i + 1)
                    .append(": ").append(inventory.get(i).getName())
                    .append(", ");
        }

        if (!inventory.isEmpty()) {
            sb.setLength(sb.length() - 2); // remove trailing comma and space
        } else {
            sb.append("Empty");
        }

        sb.append("]");
        return sb.toString();
    }
}