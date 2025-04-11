/**
 * Represents a basic set of clothes that provides a small defense boost.
 */
public class Clothes extends Armor {

    /**
     * Creates a clothes item with a specified defense boost.
     * @param defenseBoost The defense boost provided by the clothes.
     */
    public Clothes(int defenseBoost) {
        this.defenseBoost = defenseBoost;
    }
}