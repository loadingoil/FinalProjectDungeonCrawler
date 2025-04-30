/**
 * A balanced melee weapon: moderate attack boost, no other bonuses.
 */
public class Sword extends Equipment {
    private static final int HEALTH_BONUS  = 0;
    private static final int ATTACK_BONUS  = 10;
    private static final int DEFENSE_BONUS = 0;
    private static final int SPEED_BONUS   = 0;

    public Sword() {
        super("Sword",
                "A sharp steel blade, reliable in most fights.",
                EquipmentSlot.WEAPON,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}