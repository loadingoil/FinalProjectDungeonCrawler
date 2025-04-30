/**
 * Light melee weapon: low attack boost but grants high speed.
 */
public class Dagger extends Equipment {
    private static final int HEALTH_BONUS  = 0;
    private static final int ATTACK_BONUS  = 6;
    private static final int DEFENSE_BONUS = 0;
    private static final int SPEED_BONUS   = 3;

    public Dagger() {
        super("Dagger",
                "A small, quick blade allowing for fast strikes.",
                EquipmentSlot.WEAPON,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}