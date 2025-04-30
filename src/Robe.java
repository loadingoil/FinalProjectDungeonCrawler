/**
 * Robe: light bodywear boosting magic defense and speed.
 */
public class Robe extends Equipment {
    private static final int HEALTH_BONUS  = 5;
    private static final int ATTACK_BONUS  = 0;
    private static final int DEFENSE_BONUS = 5;
    private static final int SPEED_BONUS   = 1;

    public Robe() {
        super("Robe",
                "A lightweight robe that offers magical defense and slight health boost.",
                EquipmentSlot.BODY,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}