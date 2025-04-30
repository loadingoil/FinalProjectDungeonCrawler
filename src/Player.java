import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the player character.
 * Manages inventory, equipment, and stat calculations.
 */
public class Player extends Entity {
    private static final int DEFAULT_HEALTH = 100;
    private static final int DEFAULT_ATTACK = 10;
    private static final int DEFAULT_DEFENSE = 20;
    private static final int DEFAULT_SPEED = 20;
    private static final int MAX_INVENTORY = 10;

    protected ArrayList<Item> inventory;
    private Map<Item.EquipmentSlot, Equipment> equippedItems;
    private int statPoints;

    private int baseHealth = DEFAULT_HEALTH;
    private int baseAttack = DEFAULT_ATTACK;
    private int baseDefense = DEFAULT_DEFENSE;
    private int baseSpeed = DEFAULT_SPEED;

    public Player(String name, int statPoints) {
        this.name = name;
        this.statPoints = statPoints;
        this.inventory = new ArrayList<>();
        this.equippedItems = new EnumMap<>(Item.EquipmentSlot.class);
        setStats(baseHealth, baseAttack, baseDefense, baseSpeed);
    }

    public void allocateStats(int healthAlloc, int attackAlloc, int defenseAlloc, int speedAlloc) {
        this.baseHealth += healthAlloc;
        this.baseAttack += attackAlloc;
        this.baseDefense += defenseAlloc;
        this.baseSpeed += speedAlloc;
        setStats(baseHealth, baseAttack, baseDefense, baseSpeed);
    }

    public boolean addItem(Item item) {
        if (inventory.size() < MAX_INVENTORY) {
            inventory.add(item);
            return true;
        }
        System.out.println("Cannot add " + item.getName() +
                ": inventory is full (" + MAX_INVENTORY + " items).");
        return false;
    }

    public boolean equipItem(Item item) {
        if (item instanceof Equipment equipment && inventory.remove(item)) {
            Item.EquipmentSlot slot = equipment.getSlot();
            if (!equippedItems.containsKey(slot)) {
                equippedItems.put(slot, equipment);
                return true;
            } else {
                inventory.add(item);
            }
        }
        return false;
    }

    public void unequipSlot(Item.EquipmentSlot slot) {
        Equipment removed = equippedItems.remove(slot);
        if (removed != null) {
            inventory.add(removed);
            applyEquipmentStats();
        }
    }

    public void useItem(Item item) {
        if (item.isEquippable()) {
            if (equipItem(item)) {
                System.out.println(item.getName() + " equipped!");
                applyEquipmentStats();
            } else {
                System.out.println("No free slot to equip " + item.getName());
            }
        } else {
            if (inventory.remove(item)) {
                item.consume(this);
            } else {
                System.out.println(item.getName() + " cannot be used or consumed!");
            }
        }
    }

    public void applyEquipmentStats() {
        setStats(baseHealth, baseAttack, baseDefense, baseSpeed);

        int bonusHealth = 0;
        int bonusAttack = 0;
        int bonusDefense = 0;
        int bonusSpeed = 0;

        for (Equipment eq : equippedItems.values()) {
            bonusHealth += eq.getHealthBonus();
            bonusAttack += eq.getAttackBonus();
            bonusDefense += eq.getDefenseBonus();
            bonusSpeed += eq.getSpeedBonus();
        }

        setStats(
                baseHealth + bonusHealth,
                baseAttack + bonusAttack,
                baseDefense + bonusDefense,
                baseSpeed + bonusSpeed
        );
    }

    public int calculateTotalDefense() {
        int total = this.defense;
        for (Equipment eq : equippedItems.values()) {
            total += eq.getDefenseBonus();
        }
        return total;
    }

    public void heal(int amount) {
        this.health = Math.min(this.maxHealth, this.health + amount);
        System.out.println(name + " heals for " + amount +
                " HP (now " + this.health + "/" + this.maxHealth + ").");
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
            sb.setLength(sb.length() - 2);
        } else {
            sb.append("Empty");
        }

        sb.append("]");
        return sb.toString();
    }

    public Map<Item.EquipmentSlot, Item> getEquippedItems() {
        Map<Item.EquipmentSlot, Item> equippedItemsMap = new HashMap<>();
        for (Map.Entry<Item.EquipmentSlot, Equipment> entry : equippedItems.entrySet()) {
            equippedItemsMap.put(entry.getKey(), entry.getValue());
        }
        return equippedItemsMap;
    }

    public String equippedToString() {
        StringBuilder sb = new StringBuilder("Equipped: [");
        if (equippedItems.isEmpty()) {
            sb.append("None");
        } else {
            for (Map.Entry<Item.EquipmentSlot, Equipment> entry : equippedItems.entrySet()) {
                sb.append(entry.getKey()).append(" = ").append(entry.getValue().getName()).append(", ");
            }
            sb.setLength(sb.length() - 2); // remove trailing comma
        }
        sb.append("]");
        return sb.toString();
    }
}