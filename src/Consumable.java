/**
 * Abstract base for all consumable items.
 * Subclasses supply their specific effect values.
 */
public abstract class Consumable extends Item {
    /**
     * @param name the consumable's display name
     * @param description a short description of its effect
     */
    protected Consumable(String name, String description) {
        this.name = name;
        this.description = description;
        this.isEquippable = false;
    }

    /**
     * @return the amount of health this consumable restores
     */
    protected abstract int healAmount();

    /**
     * Applies healing to the player, capped at max health.
     *
     * @param player the player using this consumable
     */
    @Override
    public void consume(Player player) {
        int currentHealth = player.getHealth();
        int maxHealth = player.getMaxHealth();
        int amount = healAmount();
        int newHealth = Math.min(maxHealth, currentHealth + amount);
        player.setStats(newHealth,
                player.getAttack(),
                player.getDefense(),
                player.getSpeed());
    }
}