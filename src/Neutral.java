import java.util.Scanner;

public abstract class Neutral extends Entity {
    protected String dialogue;
    protected boolean doneInteraction = false;
    protected Scanner takeItemScan = new Scanner(System.in);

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
     * Neutrals can offer items to players. If inventory is full,
     * the player is given a chance to discard an item.
     * @param player the player receiving the item
     * @param item the item to give
     */
    public void giveItem(Player player, Item item) {
        System.out.println(name + " offers you " + item.getName() + ".");
        System.out.println("Description: " + item.description);
        System.out.println("Enter 1 to accept\nEnter 2 to decline");

        int choice = getUserChoice(1, 2);

        if (choice == 1) {
            if (player.addItem(item)) {
                System.out.println(name + " gives you " + item.getName() + "!");
                System.out.println(player.inventoryToString());
            } else {
                handleFullInventory(player, item);
            }
        } else {
            System.out.println("You politely decline " + item.getName() + ".");
        }

        doneInteraction = true;
    }

    /**
     * Prompts the user for a valid integer between min and max (inclusive).
     */
    private int getUserChoice(int min, int max) {
        int input = -1;
        while (true) {
            if (takeItemScan.hasNextInt()) {
                input = takeItemScan.nextInt();
                if (input >= min && input <= max) {
                    return input;
                } else {
                    System.out.println("Invalid choice. Please enter a number between " + min + " and " + max + ".");
                }
            } else {
                System.out.println("Please enter a number.");
                takeItemScan.next(); // consume invalid input
            }
        }
    }

    /**
     * Handles inventory full scenario by offering to discard an item.
     */
    private void handleFullInventory(Player player, Item item) {
        System.out.println(name + " tries to give you the " + item.getName() + ", but your inventory is full.");
        System.out.println("Enter 1 to discard an item and accept the " + item.getName());
        System.out.println("Enter 2 to decline the " + item.getName());
        System.out.println("Enter 0 to return to main options.");

        int choice = getUserChoice(0, 2);

        if (choice == 1) {
            discardAndReplaceItem(player, item);
        } else if (choice == 2) {
            System.out.println("You politely decline the " + item.getName() + ".");
        } else {
            // Option 0: Return to main options
            System.out.println("Returning to main options.");
        }
    }

    /**
     * Lets the player choose an item to discard in exchange for the offered item.
     */
    private void discardAndReplaceItem(Player player, Item newItem) {
        System.out.println("Your inventory:");
        player.inventoryToString();
        System.out.println("Enter the slot number of the item you wish to discard (Enter 0 to return to options):");

        int slot = -1;
        while (true) {
            if (takeItemScan.hasNextInt()) {
                slot = takeItemScan.nextInt();

                if (slot == 0) {
                    System.out.println("Returning to main options.");
                    return;  // Return to main options
                }

                if (slot >= 1 && slot <= player.inventory.size()) {
                    break;
                } else {
                    System.out.println("Invalid slot number. Try again:");
                }
            } else {
                System.out.println("Please enter a valid number:");
                takeItemScan.next(); // consume invalid input
            }
        }

        Item discarded = player.inventory.get(slot - 1);
        player.useItem(discarded);
        player.addItem(newItem);

        System.out.println("You discarded " + discarded.getName() + " and accepted the " + newItem.getName() + ".");
    }
}