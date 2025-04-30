/**
 * Ranged weapon: moderate attack boost and slight speed bonus.
 */
public class Bow extends Equipment {
    private static final int HEALTH_BONUS  = 0;
    private static final int ATTACK_BONUS  = 8;
    private static final int DEFENSE_BONUS = 0;
    private static final int SPEED_BONUS   = 1;

    public Bow() {
        super("Bow",
                "A wooden bow for attacking from a distance. Increases agility.",
                EquipmentSlot.WEAPON,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}
