/**
 * Iron Helmet: sturdy headwear offering solid defense.
 */
public class IronHelmet extends Equipment {
    private static final int HEALTH_BONUS  = 0;
    private static final int ATTACK_BONUS  = 0;
    private static final int DEFENSE_BONUS = 5;
    private static final int SPEED_BONUS   = -1;

    public IronHelmet() {
        super("Iron Helmet",
                "A heavy helmet made of iron, protects the head but slows you slightly.",
                EquipmentSlot.HEAD,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}