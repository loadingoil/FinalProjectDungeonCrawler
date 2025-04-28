/**
 * A superior health potion that restores a large amount of health.
 */
public class SuperiorHealthPotion extends Consumable {
    private int healAmount = 100;

    public SuperiorHealthPotion() {
        super("Superior Health Potion", "Restores a large amount of health.");
    }

    @Override
    public void consume(Player player) {
        player.heal(healAmount);
        System.out.println(player.getName() + " drinks a Superior Health Potion and restores " + healAmount + " health!");
    }
}
