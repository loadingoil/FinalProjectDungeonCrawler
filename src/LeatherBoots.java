/**
 * Leather Boots: light footwear boosting speed.
 */
public class LeatherBoots extends Equipment {
    private static final int HEALTH_BONUS  = 0;
    private static final int ATTACK_BONUS  = 0;
    private static final int DEFENSE_BONUS = 1;
    private static final int SPEED_BONUS   = 3;

    public LeatherBoots() {
        super("Leather Boots",
                "Soft leather boots that allow for quick movement.",
                EquipmentSlot.FEET,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}