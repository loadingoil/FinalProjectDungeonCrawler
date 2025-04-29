/**
 * Zombie: weak and slow, but highly durable.
 */
public class Zombie extends Hostile {
    private static final int BASE_HEALTH   = 80;
    private static final int BASE_ATTACK   =  4;
    private static final int BASE_DEFENSE  =  6;
    private static final int BASE_SPEED    =  1;
    private static final int DIFFICULTY    =  1;

    public Zombie(int roomCount) {
        super("Zombie", DIFFICULTY);
        scaleStats(roomCount);
    }

    @Override protected int baseHealth()  { return BASE_HEALTH;  }
    @Override protected int baseAttack()  { return BASE_ATTACK;  }
    @Override protected int baseDefense() { return BASE_DEFENSE; }
    @Override protected int baseSpeed()   { return BASE_SPEED;   }
}