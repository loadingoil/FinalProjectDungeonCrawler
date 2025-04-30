/**
 * Heavy melee weapon: high attack boost but slows the wielder.
 */
public class Axe extends Equipment {
    private static final int HEALTH_BONUS = 0;
    private static final int ATTACK_BONUS = 14;
    private static final int DEFENSE_BONUS = 0;
    private static final int SPEED_BONUS = -2;

    public Axe() {
        super("Axe",
                "A heavy axe that deals massive damage but weighs you down.",
                EquipmentSlot.WEAPON,
                HEALTH_BONUS,
                ATTACK_BONUS,
                DEFENSE_BONUS,
                SPEED_BONUS);
    }
}