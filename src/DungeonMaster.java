import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;

/**
 * Manages the overall game, including room progression, player stats, and game state.
 */
public class DungeonMaster {
    private static int score;
    private int currentFloorIndex;
    private Player player;
    private Room currentRoom;
    private Floor currentFloor;
    private int currentFloorNumber;
    Scanner scan = new Scanner(System.in);
    private List<Floor> floors;

    public DungeonMaster(List<Floor> floors, Player player) {
        this.floors = floors;
        this.currentFloorIndex = 0;
        this.player = player;
    }

    public DungeonMaster() {

    }

    /**
     * Creates a new player character.
     *
     * @param name The name of the player.
     * @return The newly created player.
     */
    public Player createCharacter(String name) {
        boolean legal = false;
        boolean hasBeenSet = false;

        System.out.println("Enter a name for your character: ");
        name = scan.nextLine();

        int totalPoints = 20;
        int health = 0, attack = 0, defense = 0, speed = 0;

        System.out.println("You have " + totalPoints + " points to distribute among your stats (Health, Attack, Defense, Speed).");
        System.out.println("Base Stats: [Health: 100, Attack: 10, Defense: 20, Speed: 20]");

        while (totalPoints > 0) {
            while (!legal) {
                System.out.println("Points remaining: " + totalPoints);
                System.out.print("Allocate points to Health: ");
                if (scan.hasNextInt()) {
                    int input = scan.nextInt();
                    if (input > totalPoints) {
                        System.out.println("You can't allocate more than " + totalPoints + " points. Try again.");
                        health = 0;
                    } else {
                        health = input;
                        legal = true;
                        totalPoints -= health;
                    }
                } else {
                    System.out.println("Please enter an integer.");
                    scan.next();
                }
            }

            legal = false;

            while (!legal) {
                System.out.println("Points remaining: " + totalPoints);
                System.out.print("Allocate points to Attack: ");
                if (scan.hasNextInt()) {
                    int input = scan.nextInt();
                    if (input > totalPoints) {
                        System.out.println("You can't allocate more than " + totalPoints + " points. Try again.");
                        attack = 0;
                    } else {
                        attack = input;
                        legal = true;
                        totalPoints -= attack;
                    }
                } else {
                    System.out.println("Please enter an integer.");
                    scan.next();
                }
            }

            legal = false;

            while (!legal) {
                System.out.println("Points remaining: " + totalPoints);
                System.out.print("Allocate points to Defense: ");
                if (scan.hasNextInt()) {
                    int input = scan.nextInt();
                    if (input > totalPoints) {
                        System.out.println("You can't allocate more than " + totalPoints + " points. Try again.");
                        defense = 0;
                    } else {
                        defense = input;
                        legal = true;
                        totalPoints -= defense;
                    }
                } else {
                    System.out.println("Please enter an integer.");
                    scan.next();
                }
            }

            legal = false;

            while (!legal) {
                System.out.println("Points remaining: " + totalPoints);
                System.out.print("Allocate points to Speed: ");
                if (scan.hasNextInt()) {
                    int input = scan.nextInt();
                    if (input > totalPoints) {
                        System.out.println("You can't allocate more than " + totalPoints + " points. Try again.");
                        speed = 0;
                    } else {
                        speed = input;
                        legal = true;
                        totalPoints -= speed;
                    }
                } else {
                    System.out.println("Please enter an integer.");
                    scan.next();
                }
            }

            if (totalPoints > 0) {
                System.out.println("You didn't spend all your points. Restarting allocation.");
                legal = false;
                totalPoints = 20;
            }
        }

        // Create the player with the allocated stats
        player = new Player(name, totalPoints);
        player.allocateStats(health, attack, defense, speed);

        System.out.println(
                "\nCharacter created: " + player.getName() +
                        "\nStats: [Health: " + player.getHealth() +
                        ", Attack: " + player.getAttack() +
                        ", Defense: " + player.getDefense() +
                        ", Speed: " + player.getSpeed() + "]"
        );
        return player;
    }

    /**
     * Prepares a new floor but does NOT handle any room yet.
     *
     * @param floorNumber the number of the floor to start
     */
    public void startNewFloor(int floorNumber) {
        currentFloor = new Floor(floorNumber);
        currentFloorNumber = floorNumber;
        System.out.println("\nWelcome to Floor " + floorNumber + ".");

        currentFloor.generateRoomsForFloor();
        // No immediate room handling here, moveToNextRoom will fetch and process Room 1
    }

    /**
     * Advances to the next room (or the first room on a new floor),
     * announces it, handles combat/interaction once, and then checks
     * for player death or floor completion.
     */
    public void moveToNextRoom() {
        System.out.println("\n== Moving to next room ==");
        System.out.println("Current Floor: " + currentFloorNumber);

        // 1) Get (and remove) the next room from the floor’s queue
        Room next = currentFloor.nextRoom();
        if (next == null) {
            // All rooms on this floor have been cleared
            System.out.println("All rooms cleared on Floor " + currentFloorNumber + ".");
            startNewFloor(currentFloorNumber + 1);
            return;
        }
        currentRoom = next;

        // 2) Announce the room using the Floor’s room index (adjusted by +1 for human-readable format)
        System.out.println(
                "You enter Room "
                        + (currentFloor.getRoomIndex() - 1)
                        + " of Floor "
                        + currentFloorNumber
                        + "."
        );

        // 3) Handle exactly one interaction/combat per call
        handleRoom(currentRoom);

        // 4) If the player was killed during that interaction, end the game
        if (!player.isAlive()) {
            System.out.println("\nGame Over!");
            presentScore();
            System.exit(0);
        }
    }

    private void handleRoom(Room room) {
        if (room instanceof HostileRoom) {
            handleHostileRoom((HostileRoom) room);
        } else if (room instanceof NeutralRoom) {
            handleNeutralRoom((NeutralRoom) room);
        }
    }

    /**
     * Handles interactions with a hostile room.
     */
    public void handleHostileRoom(HostileRoom room) {
        Hostile monster = (Hostile) room.getEntity();
        System.out.println("You enter a hostile room! Prepare for battle.");
        handleBattle(player, monster);
    }

    /**
     * Handles interactions with a neutral room.
     */
    public void handleNeutralRoom(NeutralRoom room) {
        Entity entity = room.getEntity();
        if (entity instanceof Neutral) {
            handleInteraction(player, (Neutral) entity);
        }
    }

    /**
     * Displays the current score to the player.
     */
    public static void presentScore() {
        System.out.println("Your score: " + score);
    }

    /**
     * Handles the battle between the player and a hostile enemy.
     *
     * @param player The player character.
     * @param enemy  The hostile enemy.
     */
    public void handleBattle(Player player, Hostile enemy) {
        System.out.println("A battle begins against " + enemy.getName() + "!");

        while (player.isAlive() && enemy.isAlive()) {
            int choice = 0;

            while (choice != 1 && choice != 2 && choice != 3) {
                System.out.println("\nEnter 1 to Attack");
                System.out.println("Enter 2 to Use, Equip, or Unequip Item");
                System.out.println("Enter 3 to See Your Stats");
                System.out.println(player.inventoryToString());  // Display inventory

                if (scan.hasNextInt()) {
                    choice = scan.nextInt();
                } else {
                    scan.next();  // Consume invalid input
                    continue;
                }
            }

            if (choice == 1) {  // Attack action
                boolean playerTurn = (player.getSpeed() > enemy.getSpeed()) ||
                        (player.getSpeed() == enemy.getSpeed() && new Random().nextBoolean());

                if (playerTurn) {
                    enemy.takeDamage(player.getAttack());
                    System.out.println("You deal " + player.getAttack() + " damage to " + enemy.getName());
                    if (enemy.isAlive()) {
                        player.takeDamage(enemy.getAttack());
                        System.out.println(enemy.getName() + " hits you for " + enemy.getAttack() + " damage.");
                    }
                } else {
                    player.takeDamage(enemy.getAttack());
                    System.out.println(enemy.getName() + " hits you for " + enemy.getAttack() + " damage.");
                    if (player.isAlive()) {
                        enemy.takeDamage(player.getAttack());
                        System.out.println("You deal " + player.getAttack() + " damage to " + enemy.getName());
                    }
                }

                System.out.println(player.name + " HP: " + player.getHealth());
                System.out.println(enemy.name + " HP: " + enemy.getHealth());

            } else if (choice == 2) {  // Use/Equip or Unequip items
                System.out.println("Enter 1 to Use/Equip an item from inventory");
                System.out.println("Enter 2 to Unequip an item from equipment slots");
                int subChoice = scan.nextInt();

                if (subChoice == 1) {  // Use or Equip Item
                    if (player.inventory.isEmpty()) {
                        System.out.println("Inventory is empty.");
                        continue;
                    }

                    System.out.println(player.inventoryToString());
                    System.out.print("Select item slot to use (0 to cancel): ");
                    int itemSlot = scan.nextInt();
                    if (itemSlot == 0) {
                        continue;  // Cancel action
                    }

                    if (itemSlot > 0 && itemSlot <= player.inventory.size()) {
                        Item item = player.inventory.get(itemSlot - 1);
                        player.useItem(item);
                        player.applyEquipmentStats();  // Apply new equipment bonuses
                    } else {
                        System.out.println("Invalid inventory slot.");
                    }

                } else if (subChoice == 2) {  // Unequip Item
                    boolean hasEquippedItems = false;
                    for (Map.Entry<Item.EquipmentSlot, Item> entry : player.getEquippedItems().entrySet()) {
                        if (entry.getValue() != null) {
                            hasEquippedItems = true;
                            break;
                        }
                    }
                    if (!hasEquippedItems) {
                        System.out.println("No items are equipped.");
                        continue;
                    }

                    System.out.println("Which slot to unequip?");
                    for (Item.EquipmentSlot slot : Item.EquipmentSlot.values()) {
                        System.out.println("- " + slot);
                    }

                    scan.nextLine();  // Consume leftover newline
                    System.out.print("Type the slot name (e.g., HEAD) or enter 0 to cancel: ");
                    String input = scan.nextLine().trim().toUpperCase();

                    if (input.equals("0")) {
                        continue;  // Cancel unequip action
                    }

                    try {
                        Item.EquipmentSlot slot = Item.EquipmentSlot.valueOf(input);
                        player.unequipSlot(slot);  // Unequip the item in that slot
                        System.out.println("Unequipped item from " + slot + " slot.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid slot name.");
                    }

                } else {
                    System.out.println("Invalid option.");
                }

            } else if (choice == 3) {  // Show Stats
                System.out.println("\nCharacter stats:");
                System.out.println("Health: " + player.getHealth());
                System.out.println("Attack: " + player.getAttack());
                System.out.println("Defense: " + player.getDefense());
                System.out.println("Speed: " + player.getSpeed());
            }
        }

        if (player.isAlive()) {
            System.out.println("You defeated " + enemy.getName() + "!");
        } else {
            System.out.println("You were slain by " + enemy.getName() + "...");
            System.out.println("You made it to Room " + currentFloor.getRoomIndex() + " of Floor " + currentFloorNumber + ".");
        }
    }

    /**
     * Handles the interaction between the player and a neutral entity.
     *
     * @param player  The player character.
     * @param neutral The neutral entity.
     */
    public void handleInteraction(Player player, Neutral neutral) {
        System.out.println("You meet " + neutral.getName() + ". They seem friendly.");
        neutral.talk();
        neutral.interact(player);
    }

    public Floor getCurrentFloor() {
        return currentFloor;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }

    public int getFloorNum() {
        return currentFloorNumber;
    }
}
