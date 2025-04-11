/**
 * Represents a healing potion that restores health to the player.
 */
public class Potion extends Consumable {

    /**
     * Creates a potion with a specified healing amount.
     * @param healAmount The amount of health this potion restores.
     */
    public Potion(int healAmount) {
        this.healAmount = healAmount;
    }

    /**
     * Consumes the potion and restores health to the player.
     * @param player The player character.
     */
    @Override
    public void consume(Player player) {
        //stub
    }
}