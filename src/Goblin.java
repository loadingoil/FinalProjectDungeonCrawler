/**
 * A basic Goblin enemy.
 * Stores its own base stats as constants here in its class.
 */
public class Goblin extends Hostile {
    private static final int BASE_HEALTH  = 30;
    private static final int BASE_ATTACK  =  8;
    private static final int BASE_DEFENSE =  3;
    private static final int BASE_SPEED   =  5;
    private static final int DIFFICULTY   =  1;

    /**
     * @param roomCount how many rooms the player has cleared so far
     */
    public Goblin(int roomCount) {
        super("Goblin", DIFFICULTY);
        scaleStats(roomCount);
    }

    @Override protected int baseHealth()  { return BASE_HEALTH;  }
    @Override protected int baseAttack()  { return BASE_ATTACK;  }
    @Override protected int baseDefense() { return BASE_DEFENSE; }
    @Override protected int baseSpeed()   { return BASE_SPEED;   }
}