import java.util.ArrayList;

/**
 * Represents the player character and manages inventory, equipment, and actions.
 */
public class Player extends Entity {
    private ArrayList<Item> inventory;
    private Item[] equippedItems;
    private int statPoints;

    public Player(String name, int statPoints) {
        this.name = name;
        this.statPoints = statPoints;
        this.inventory = new ArrayList<>();
        this.equippedItems = new Item[4];
    }

    /**
     * Allocates stat points to the player's base stats.
     */
    public void allocateStats(int health, int attack, int defense, int speed) {
        setStats(health, attack, defense, speed);
    }

    /**
     * Adds an item to the player's inventory if space is available.
     */
    public boolean addItem(Item item) {
        if (inventory.size() < 10) {
            inventory.add(item);
            return true;
        }
        return false; // Inventory full
    }

    /**
     * Equips an item if it's equippable and there's a free slot.
     */
    public boolean equipItem(Item item) {
        if (item.isEquippable()) {
            for (int i = 0; i < equippedItems.length; i++) {
                if (equippedItems[i] == null) {
                    equippedItems[i] = item;
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Unequips an item from a specific slot.
     */
    public void unequipItem(int slotIndex) {
        if (slotIndex >= 0 && slotIndex < equippedItems.length) {
            equippedItems[slotIndex] = null;
        }
    }

    /**
     * Uses a consumable item from the inventory.
     */
    public void useItem(Consumable item) {
        item.consume(this);
        inventory.remove(item);
    }

    /**
     * Applies all equipped equipment bonuses to the player’s base stats.
     */
    public void applyEquipmentStats() {
        int bonusHealth = 0;
        int bonusAttack = 0;
        int bonusDefense = 0;
        int bonusSpeed = 0;

        for (Item item : equippedItems) {
            if (item instanceof Equipment) {
                Equipment equipment = (Equipment) item;
                bonusHealth += equipment.getHealthBonus();
                bonusAttack += equipment.getAttackBonus();
                bonusDefense += equipment.getDefenseBonus();
                bonusSpeed += equipment.getSpeedBonus();
            }
        }

        // Add bonuses to base stats
        this.maxHealth += bonusHealth;
        this.health = Math.min(this.health + bonusHealth, this.maxHealth); // Heal if max increases
        this.attack += bonusAttack;
        this.defense += bonusDefense;
        this.speed += bonusSpeed;
    }

    /**
     * Returns a string representation of the player's inventory.
     */
    public String inventoryToString() {
        StringBuilder sb = new StringBuilder("Inventory:\n");
        for (Item item : inventory) {
            sb.append(item.getName()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Calculates total attack value including equipment.
     */
    public int calculateTotalAttack() {
        int totalAttack = this.attack;
        for (Item item : equippedItems) {
            if (item instanceof Equipment) {
                totalAttack += ((Equipment) item).getAttackBonus();
            }
        }
        return totalAttack;
    }

    /**
     * Calculates total defense value including equipment.
     */
    public int calculateTotalDefense() {
        int totalDefense = this.defense;
        for (Item item : equippedItems) {
            if (item instanceof Equipment) {
                totalDefense += ((Equipment) item).getDefenseBonus();
            }
        }
        return totalDefense;
    }
}
