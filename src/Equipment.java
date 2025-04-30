public class Equipment extends Item {
    private int healthBonus;
    private int attackBonus;
    private int defenseBonus;
    private int speedBonus;

    public Equipment(String name, String description,
                     EquipmentSlot slot,
                     int healthBonus, int attackBonus,
                     int defenseBonus, int speedBonus) {
        super(name, description, true, slot);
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