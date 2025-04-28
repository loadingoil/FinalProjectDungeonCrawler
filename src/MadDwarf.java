import java.util.Random;

/**
 * A mad dwarf who talks nonsense and gives random weapons.
 */
public class MadDwarf extends Neutral {
    private Random random = new Random();

    public MadDwarf() {
        super("Mad Dwarf", "Gold for goats! Swords for soup! Hahaha!");
    }

    @Override
    public void interact(Player player) {
        talk();
        Equipment weapon = getRandomWeapon();
        giveItem(player, weapon);
    }

    private Equipment getRandomWeapon() {
        int roll = random.nextInt(4);
        switch (roll) {
            case 0: return new Sword();
            case 1: return new Axe();
            case 2: return new Bow();
            case 3: return new Dagger();
            default: return new Sword();
        }
    }
}
