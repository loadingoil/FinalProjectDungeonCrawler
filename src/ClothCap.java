/**
 * Cloth Cap: light headwear, minimal defense but fast.
 */
public class ClothCap extends Equipment {
    private static final int HEALTH_BONUS  = 0;
    private static final int ATTACK_BONUS  = 0;
    private static final int DEFENSE_BONUS = 2;
    private static final int SPEED_BONUS   = 1;

    public ClothCap() {
        super("Cloth Cap",
                "A simple cloth cap, offers little protection but lets you move freely.",
                EquipmentSlot.HEAD,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}