/**
 * Gauntlets: metal gloves boosting defense.
 */
public class Gauntlets extends Equipment {
    private static final int HEALTH_BONUS  = 0;
    private static final int ATTACK_BONUS  = 0;
    private static final int DEFENSE_BONUS = 4;
    private static final int SPEED_BONUS   = -1;

    public Gauntlets() {
        super("Gauntlets",
                "Heavy metal gloves that increase defense at the cost of speed.",
                EquipmentSlot.WEAPON,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}