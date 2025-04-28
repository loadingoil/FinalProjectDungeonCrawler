import java.util.Random;

/**
 * A silent, dead adventurer who leaves behind random armor or clothing.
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
            return null;
        }
    }
}
