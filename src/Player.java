/**
 * Represents the player character and manages inventory, equipment, and actions.
 */
public class Player extends Entity {
    private Item[] inventory;
    private int statPoints;

    public Player(String name, int health, int attack, int defense, int speed) {
        super(name, health, attack, defense, speed);
        this.inventory = new Item[10];
        this.statPoints = 0;
    }

    /**
     * Allocates stat points to the player's base stats.
     * @param health Health points.
     * @param attack Attack value.
     * @param defense Defense value.
     * @param speed Speed value.
     */
    public void allocateStats(int health, int attack, int defense, int speed) {
        this.setHealth(this.getHealth() + health);
        this.setAttack(this.getAttack() + attack);
        this.setDefense(this.getDefense() + defense);
        this.setSpeed(this.getSpeed() + speed);
    }

    /**
     * Calculates and applies all equipment bonuses from the inventory
     * to the player's base stats.
     *
     * This method should be called when recalculating the player's effective stats.
     */
    public void applyEquipmentStats() {
        int bonusHealth = 0;
        int bonusAttack = 0;
        int bonusDefense = 0;
        int bonusSpeed = 0;

        for (Item item : inventory) {
            if (item instanceof Equipment) {
                Equipment equipment = (Equipment) item;
                bonusHealth += equipment.getHealthBonus();
                bonusAttack += equipment.getAttackBonus();
                bonusDefense += equipment.getDefenseBonus();
                bonusSpeed += equipment.getSpeedBonus();
            }
        }

        // Apply bonuses on top of base stats
        super.setHealth(getHealth() + bonusHealth);
        super.setAttack(getAttack() + bonusAttack);
        super.setDefense(getDefense() + bonusDefense);
        super.setSpeed(getSpeed() + bonusSpeed);
    }

    /**
     * Adds an item to the player's inventory if space is available.
     * @param item Item to add.
     * @return true if added, false if inventory is full.
     */
    public boolean addItem(Item item) {
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] == null) {
                inventory[i] = item;

                if (item instanceof Equipment) {
                    Equipment equipment = (Equipment) item;
                    applyEquipmentStats(equipment);
                }

                return true;
            }
        }
        return false; //Inventory is full
    }

    /**
     * Equips an item if it's equippable.
     * @param item Item to equip.
     * @return true if successful, false otherwise.
     */
    public boolean equipItem(Item item) {
        if (item instanceof Equipment) {
            Equipment equipment = (Equipment) item;
            int slot = equipment.getSlot();
            if (slot >= 0 && slot < equippedItems.length) {
                equippedItems[slot] = item;
                return true;
            }
        }
        return false;
    }

    /**
     * Uses a consumable item.
     * @param item Consumable item to use.
     */
    public void useItem(Consumable item) {
        this.setHealth(this.getHealth() + item.getHealthBonus());
        this.setAttack(this.getAttack() + item.getAttackBonus());
        this.setDefense(this.getDefense() + item.getDefenseBonus());
        this.setSpeed(this.getSpeed() + item.getSpeedBonus());
    }

    /**
     * Returns a string representation of the player's inventory.
     * @return Inventory list as a string.
     */
    public String inventoryToString() {
        StringBuilder inventoryList = new StringBuilder("Inventory:\n");
        for (Item item : inventory) {
            if (item != null) {
                inventoryList.append(item.getName()).append("\n");
            }
        }
        return inventoryList.toString();
    }

    public int calculateTotalAttack() {
        int totalAttack = this.getAttack();  // Start with the base attack
        for (Item item : inventory) {
            if (item instanceof Equipment) {
                totalAttack += ((Equipment) item).getAttackBonus();
            }
        }
        return totalAttack;
    }

    public int calculateTotalDefense() {
        int totalDefense = this.getDefense();  // Start with the base defense
        for (Item item : inventory) {
            if (item instanceof Equipment) {
                totalDefense += ((Equipment) item).getDefenseBonus();
            }
        }
        return totalDefense;
    }
}