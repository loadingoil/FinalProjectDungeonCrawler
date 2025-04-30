/**
 * A basic shield: small defense boost, no other bonuses.
 */
public class WoodenShield extends Equipment {
    private static final int HEALTH_BONUS  = 0;
    private static final int ATTACK_BONUS  = 0;
    private static final int DEFENSE_BONUS = 5;
    private static final int SPEED_BONUS   = 0;

    public WoodenShield() {
        super("Wooden Shield",
                "A simple shield made of wood that provides some basic defense",
                EquipmentSlot.SHIELD,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}