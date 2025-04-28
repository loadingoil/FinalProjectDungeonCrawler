/**
 * Abstract base class for all items in the game.
 */
public abstract class Item {
    protected String name; // Name of the item
    protected String description; // Description of the item
    protected boolean isEquippable; // Whether the item can be equipped

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isEquippable() {
        return isEquippable;
    }

    public abstract void consume(Player player);
}