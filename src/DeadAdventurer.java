import java.util.Random;

/**
 * A dead adventurer who leaves behind random armor or clothing.
 */
public class DeadAdventurer extends Neutral {
    private Random random = new Random();

    public DeadAdventurer() {
        super("Dead Adventurer", "...");
    }

    @Override
    public void interact(Player player) {
        Equipment armor = getRandomArmor();
        giveItem(player, armor);
    }

    private Equipment getRandomArmor() {
        int roll = random.nextInt(8);
        switch (roll) {
            case 0: return new ChainmailArmor();
            case 1: return new ClothCap();
            case 2: return new Gauntlets();
            case 3: return new IronHelmet();
            case 4: return new LeatherBoots();
            case 5: return new LeatherGloves();
            case 6: return new Robe();
            case 7: return new SteelBoots();
            default: return new ClothCap();
        }
    }
}
