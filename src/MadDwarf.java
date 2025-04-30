import java.util.Random;

/**
 * A mad dwarf who talks nonsense and gives random weapons.
 */
public class MadDwarf extends Neutral {
    private Random random = new Random();
    private String[] lines = {
            "Gold for goats! Swords for soup! HAHAHA!",
            "The walls have ears, the floor has feet! HAHAHA!",
            "I traded my beard for a chicken once! HAHAHA!",
            "Steel sings sweeter than any bard! I taught mine opera! HAHAHA!",
            "Who needs pants when ya got courage?! HAHAHA!",
            "Watching yer weight? How about the wait for yer watch? HAHAHA!",
            "If it's a mimic, I'll give yer body a refund! HAHAHA!",
            "Ya ever wonder if all of this ain't real, and we're just the machinations of some mad gods' twisted game...? Me neither! HAHAHA!",
            "Exception in thread \"main\" java.lang.NullPointerException: Fooled ya! HAHAHA!",
    };

    public MadDwarf() {
        super("Mad Dwarf", "Best weapons around! Or my name ain't Grubblefink Splendor- and I dunno if I am! HAHAHA!");
    }

    @Override
    public void interact(Player player) {
        randomTalk(); // Say random line after interacted with
        Equipment weapon = getRandomWeapon();
        giveItem(player, weapon);
    }

    private void randomTalk() {
        String line = lines[random.nextInt(lines.length)];
        System.out.println("\"" + line + "\"");
    }

    private Equipment getRandomWeapon() {
        int roll = random.nextInt(6);
        switch (roll) {
            case 0: return new Sword();
            case 1: return new Axe();
            case 2: return new Bow();
            case 3: return new Dagger();
            case 4: return new WoodenShield();
            case 5: return new SteelShield();
            default: return new Sword();
        }
    }
}
