/**
 * Orc: strong and durable but slow.
 */
public class Orc extends Hostile {
    private static final int BASE_HEALTH   = 60;
    private static final int BASE_ATTACK   = 15;
    private static final int BASE_DEFENSE  = 10;
    private static final int BASE_SPEED    =  3;
    private static final int DIFFICULTY    =  2;

    public Orc(int roomCount) {
        super("Orc", DIFFICULTY);
        scaleStats(roomCount);
    }

    @Override protected int baseHealth()  { return BASE_HEALTH;  }
    @Override protected int baseAttack()  { return BASE_ATTACK;  }
    @Override protected int baseDefense() { return BASE_DEFENSE; }
    @Override protected int baseSpeed()   { return BASE_SPEED;   }
}