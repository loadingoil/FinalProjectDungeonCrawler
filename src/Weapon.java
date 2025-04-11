/**
 * Represents weapon items that boost the player's attack power.
 */
public class Weapon extends Item {
    protected int attackBoost;

    /**
     * Retrieves the attack boost this weapon provides.
     * @return The attack boost.
     */
    public int getAttackBoost() {
        return attackBoost;
    }
}