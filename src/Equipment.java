public class Equipment extends Item {
    private int healthBonus;
    private int attackBonus;
    private int defenseBonus;
    private int speedBonus;

    /**
     * Constructs a new Equipment item with the specified stat bonuses.
     *
     * @param name         The name of the equipment item.
     * @param description  The description of the equipment item.
     * @param healthBonus  The health bonus provided by the equipment.
     * @param attackBonus  The attack bonus provided by the equipment.
     * @param defenseBonus The defense bonus provided by the equipment.
     * @param speedBonus   The speed bonus provided by the equipment.
     */
    public Equipment(String name, String description,
                     int healthBonus, int attackBonus,
                     int defenseBonus, int speedBonus) {
        this.name = name;
        this.description = description;
        this.isEquippable = true;        // ensure flag is always true
        this.healthBonus = healthBonus;
        this.attackBonus = attackBonus;
        this.defenseBonus = defenseBonus;
        this.speedBonus = speedBonus;
    }

    /**
     * Returns the health bonus provided by the equipment.
     */
    public int getHealthBonus() {
        return healthBonus;
    }

    /**
     * Returns the attack bonus provided by the equipment.
     */
    public int getAttackBonus() {
        return attackBonus;
    }

    /**
     * Returns the defense bonus provided by the equipment.
     */
    public int getDefenseBonus() {
        return defenseBonus;
    }

    /**
     * Returns the speed bonus provided by the equipment.
     */
    public int getSpeedBonus() {
        return speedBonus;
    }

    /**
     * No-op override so Equipment can't be consumed.
     * Required by the Item base class.
     */
    @Override
    public void consume(Player player) {
        // Intentionally left blank
    }
}