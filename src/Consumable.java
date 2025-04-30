/**
 * Abstract base for all consumable items.
 * Subclasses supply specific effect values and implement `consume`.
 */
public abstract class Consumable extends Item {
    protected Consumable(String name, String description) {
        super(name, description, false, null); // Not equippable, so slot is null
    }

    /**
     * Apply this consumable's effect to the player.
     * @param player the player using the item
     */
    public abstract void consume(Player player);
}