/**
 * Represents armor items that provide defense to the player.
 */
public class Armor extends Item {
    protected int defenseBoost;

    /**
     * Retrieves the defense boost this armor provides.
     * @return The defense boost.
     */
    public int getDefenseBoost() {
        return defenseBoost;
    }
}