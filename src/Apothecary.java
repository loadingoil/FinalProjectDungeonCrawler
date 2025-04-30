import java.util.Random;

/**
 * An apothecary who gives random consumables to aid the player.
 */
public class Apothecary extends Neutral {
    private Random random = new Random();
    private String[] lines = {
            "Here you go, carefully brewed and safe to drink.",
            "A little something to keep you going.",
            "Use it wisely- it's not easy to make more.",
            "This potion should help you on your journey.",
            "It's not much, but it might save your life.",
            "Stay safe out there. The dungeon is unforgiving.",
            "Every traveler needs a helping hand now and then.",
            "May this potion serve you well.",
            "I wish you luck, adventurer."
    };

    public Apothecary() {
        super("Apothecary", "Welcome, traveler. I offer you a gift for your journey.");
    }

    @Override
    public void interact(Player player) {
        randomTalk();
        Consumable potion = getRandomConsumable();
        giveItem(player, potion);
    }

    private void randomTalk() {
        String line = lines[random.nextInt(lines.length)];
        System.out.println("\"" + line + "\"");
    }

    private Consumable getRandomConsumable() {
        int roll = random.nextInt(3);
        switch (roll) {
            case 0:
                return new HealthPotion();
            case 1:
                return new GreaterHealthPotion();
            case 2:
                return new SuperiorHealthPotion();
            default:
                return new HealthPotion();
        }
    }
}
