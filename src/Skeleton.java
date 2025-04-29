/**
 * Skeleton: fast but weak and dies easily.
 */
public class Skeleton extends Hostile {
    private static final int BASE_HEALTH   = 20;
    private static final int BASE_ATTACK   =  5;
    private static final int BASE_DEFENSE  =  2;
    private static final int BASE_SPEED    = 12;
    private static final int DIFFICULTY    =  1;

    public Skeleton(int roomCount) {
        super("Skeleton", DIFFICULTY);
        scaleStats(roomCount);
    }

    @Override protected int baseHealth()  { return BASE_HEALTH;  }
    @Override protected int baseAttack()  { return BASE_ATTACK;  }
    @Override protected int baseDefense() { return BASE_DEFENSE; }
    @Override protected int baseSpeed()   { return BASE_SPEED;   }
}