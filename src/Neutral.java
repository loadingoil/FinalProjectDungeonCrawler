public abstract class Neutral extends Entity {
    protected String dialogue;
    protected boolean doneInteraction = false;

    public Neutral(String name, String dialogue) {
        this.name = name;
        this.dialogue = dialogue;
    }

    /**
     * Interaction logic with the player.
     * Subclasses implement specific behavior.
     * @param player the player interacting
     */
    public abstract void interact(Player player);

    /**
     * Optional: neutrals can speak.
     */
    public void talk() {
        if (dialogue != null && !dialogue.isEmpty()) {
            System.out.println(name + " says: \"" + dialogue + "\"");
        } else {
            System.out.println(name + " remains silent.");
        }
    }

    /**
     * Optional: neutrals can give items to players.
     * @param player the player receiving the item
     * @param item the item to give
     */
    public void giveItem(Player player, Item item) {
        if (player.addItem(item)) {
            System.out.println(name + " gives you a " + item.getName() + "!");
        } else {
            System.out.println(name + " tries to give you an item, but your inventory is full.");
        }
        doneInteraction = true;
    }
}