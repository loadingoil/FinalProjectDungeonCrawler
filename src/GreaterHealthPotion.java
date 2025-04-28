/**
 * A greater health potion that restores a moderate amount of health.
 */
public class GreaterHealthPotion extends Consumable {
    private int healAmount = 50;

    public GreaterHealthPotion() {
        super("Greater Health Potion", "Restores a moderate amount of health.");
    }

    @Override
    public void consume(Player player) {
        player.heal(healAmount);
        System.out.println(player.getName() + " drinks a Greater Health Potion and restores " + healAmount + " health!");
    }
}
