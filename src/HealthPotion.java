/**
 * A small health potion that restores a minor amount of health.
 */
public class HealthPotion extends Consumable {
    private int healAmount = 25;

    public HealthPotion() {
        super("Health Potion", "Restores a small amount of health.");
    }

    @Override
    public void consume(Player player) {
        player.heal(healAmount);
        System.out.println(player.getName() + " drinks a Health Potion and restores " + healAmount + " health!");
    }
}
