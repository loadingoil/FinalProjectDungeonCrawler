/**
 * Leather Gloves: light gloves improving attack speed.
 */
public class LeatherGloves extends Equipment {
    private static final int HEALTH_BONUS  = 0;
    private static final int ATTACK_BONUS  = 2;
    private static final int DEFENSE_BONUS = 1;
    private static final int SPEED_BONUS   = 2;

    public LeatherGloves() {
        super("Leather Gloves",
                "Soft leather gloves that give a slight attack and speed boost.",
                EquipmentSlot.GLOVES,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}