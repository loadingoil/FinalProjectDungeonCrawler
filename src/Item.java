/**
 * Abstract base class for all items in the game.
 */
public abstract class Item {
    protected String name;
    protected String description;
    protected boolean isEquippable;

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