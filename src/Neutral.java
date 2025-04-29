import java.util.Scanner;

public abstract class Neutral extends Entity {
    protected String dialogue;
    protected boolean doneInteraction = false;
    Scanner takeItemScan = new Scanner(System.in);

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
        System.out.println(name + " offers you a " + item + ". They say it is: \"" + item.description + "\"\nEnter 1 to accept\nEnter 2 to decline");
        int takeItemChoice = 0;
        while (takeItemChoice != 1 && takeItemChoice != 2) {
            if (takeItemScan.hasNextInt()) {
                takeItemChoice = takeItemScan.nextInt();
                if (takeItemChoice != 1 && takeItemChoice != 2) {
                    System.out.println("Invalid choice. Please enter 1 or 2.");
                } else {
                    if (player.addItem(item) && takeItemChoice == 1) {
                        System.out.println(name + " gives you a " + item.getName() + "!");
                    } else if (takeItemChoice == 2) {
                        System.out.println("You politely decline the " + item.getName() + ".");
                    } else {
                        System.out.println(name + " tries to give you an item, but your inventory is full.");
                    }
                }
            } else {
                System.out.println("Please enter a number.");
                takeItemScan.next();
            }
        }
        doneInteraction = true;
    }
}