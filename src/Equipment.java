/**
 * Represents an equippable item that provides stat bonuses to the player.
 * Equipment items affect the player's health, attack, defense, and speed.
 * This class is a subclass of {@link Item}.
 */
public class Equipment extends Item {
    private int healthBonus;
    private int attackBonus;
    private int defenseBonus;
    private int speedBonus;

    /**
     * Constructs a new Equipment item with the specified stat bonuses.
     *
     * @param name The name of the equipment item.
     * @param description The description of the equipment item.
     * @param healthBonus The health bonus provided by the equipment.
     * @param attackBonus The attack bonus provided by the equipment.
     * @param defenseBonus The defense bonus provided by the equipment.
     * @param speedBonus The speed bonus provided by the equipment.
     */
    public Equipment(String name, String description, int healthBonus, int attackBonus, int defenseBonus, int speedBonus) {
        this.name = name;
        this.description = description;
        this.isEquippable = true;
        this.healthBonus = healthBonus;
        this.attackBonus = attackBonus;
        this.defenseBonus = defenseBonus;
        this.speedBonus = speedBonus;
    }

    /**
     * Returns the health bonus provided by the equipment.
     *
     * @return The health bonus.
     */
    public int getHealthBonus() {
        return healthBonus;
    }

    /**
     * Returns the attack bonus provided by the equipment.
     *
     * @return The attack bonus.
     */
    public int getAttackBonus() {
        return attackBonus;
    }

    /**
     * Returns the defense bonus provided by the equipment.
     *
     * @return The defense bonus.
     */
    public int getDefenseBonus() {
        return defenseBonus;
    }

    /**
     * Returns the speed bonus provided by the equipment.
     *
     * @return The speed bonus.
     */
    public int getSpeedBonus() {
        return speedBonus;
    }

    // I don't remember why this is here but there's an error if it isn't so I'll just make it do nothing and live with it
    @Override
    public void consume(Player player) {

    }
}
