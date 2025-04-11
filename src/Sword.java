/**
 * Represents a sword weapon that provides an attack boost to the player.
 */
public class Sword extends Weapon {

    /**
     * Creates a sword item with a specified attack boost.
     * @param attackBoost The attack boost provided by the sword.
     */
    public Sword(int attackBoost) {
        this.attackBoost = attackBoost;
    }
}