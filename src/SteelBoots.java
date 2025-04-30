/**
 * Steel Boots: heavy footwear boosting defense.
 */
public class SteelBoots extends Equipment {
    private static final int HEALTH_BONUS  = 0;
    private static final int ATTACK_BONUS  = 0;
    private static final int DEFENSE_BONUS = 4;
    private static final int SPEED_BONUS   = -1;

    public SteelBoots() {
        super("Steel Boots",
                "Heavy steel boots that increase defense but slow movement.",
                EquipmentSlot.FEET,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}