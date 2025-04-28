/**
 * Restores a fixed amount of health when consumed.
 */
public class HealthPotion extends Consumable {
    private static final int HEAL_AMOUNT = 25;

    public HealthPotion() {
        super("Health Potion", "Restores " + HEAL_AMOUNT + " HP.");
    }

    @Override
    protected int healAmount() {
        return HEAL_AMOUNT;
    }
}