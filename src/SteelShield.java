/**
 * A basic shield: small defense boost, no other bonuses.
 */
public class SteelShield extends Equipment {
    private static final int HEALTH_BONUS  = 0;
    private static final int ATTACK_BONUS  = 0;
    private static final int DEFENSE_BONUS = 5;
    private static final int SPEED_BONUS   = 0;

    public SteelShield() {
        super("Wooden Shield",
                "A sturdy shield made of steel that provides reliable defense",
                EquipmentSlot.SHIELD,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}