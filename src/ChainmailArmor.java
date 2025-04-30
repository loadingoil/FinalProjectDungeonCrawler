/**
 * Chainmail Armor: heavy bodywear with high defense.
 */
public class ChainmailArmor extends Equipment {
    private static final int HEALTH_BONUS  = 0;
    private static final int ATTACK_BONUS  = 0;
    private static final int DEFENSE_BONUS = 12;
    private static final int SPEED_BONUS   = -2;

    public ChainmailArmor() {
        super("Chainmail Armor",
                "A suit of interlocking metal rings, offers strong protection but hampers mobility.",
                EquipmentSlot.BODY,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}