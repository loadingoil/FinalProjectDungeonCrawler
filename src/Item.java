/**
 * Abstract base class for all items in the game.
 */
public abstract class Item {
    protected String name;
    protected String description;
    protected boolean isEquippable;
    protected EquipmentSlot slot;  // Only relevant if isEquippable is true

    public enum EquipmentSlot {
        HEAD, BODY, GLOVES, FEET, WEAPON, SHIELD
    }

    public Item(String name, String description, boolean isEquippable, EquipmentSlot slot) {
        this.name = name;
        this.description = description;
        this.isEquippable = isEquippable;
        this.slot = isEquippable ? slot : null;  // Ensure slot is null if not equippable
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isEquippable() {
        return isEquippable;
    }

    public EquipmentSlot getSlot() {
        return slot;
    }

    /**
     * Use the item on the given player. Optional for consumables.
     */
    public abstract void consume(Player player);
}
