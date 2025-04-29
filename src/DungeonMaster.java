import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * Manages the overall game, including room progression, player stats, and game state.
 */
public class DungeonMaster {
    private static int score;
    private int currentFloorIndex;
    private int roomCount;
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

        //TEMPORARY HIGH HEALTH FOR TESTING -- FIX AFTER!!!!!
        player.allocateStats(100 + health, 10 + attack, 20 + defense, 20 + speed);
        System.out.println("\nCharacter created: " + player.getName() + "\nStats: [Health: " + player.getHealth() + ", Attack: " + player.getAttack() + ", Defense: " + player.getDefense() + ", Speed: " + player.getSpeed() + "]");
        return player;
    }

    /**
     * Prepares a new floor but does NOT handle any room yet.
     *
     * @param floorNumber the number of the floor to start
     */
    public void startNewFloor(int floorNumber) {
        currentFloor       = new Floor(floorNumber);
        currentFloorNumber = floorNumber;
        System.out.println("\n== Welcome to Floor " + floorNumber + " ==");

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
        System.out.println("Score: " + score);

        // 1) Get (and remove) the next room from the floor’s queue
        Room next = currentFloor.nextRoom();
        if (next == null) {
            // All rooms on this floor have been cleared
            System.out.println("All rooms cleared on Floor " + currentFloorNumber + ".");
            score += 1000;
            System.out.println("Score: " + score);
            startNewFloor(currentFloorNumber + 1);
            return;
        }
        currentRoom = next;

        // 2) Announce the room using the Floor’s room index (adjusted by +1 for human-readable format)
        System.out.println(
                "You enter Room "
                        + (currentFloor.getRoomIndex() - 1)  // << FIXED HERE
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
        score += 100;
        // no empty‐room branch needed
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
        System.out.println(player.name + " HP: " + player.health);
        System.out.println(enemy.name + " HP: " + enemy.health);

        while (player.isAlive() && enemy.isAlive()) {
            int playerChoice = 0;

            // Keep prompting until a valid choice (1 or 2) is made
            while (playerChoice != 1 && playerChoice != 2) {
                System.out.println("\nEnter 1 to Attack\nEnter 2 to Use Inventory Items");
                System.out.println(player.inventoryToString());

                if (scan.hasNextInt()) {
                    playerChoice = scan.nextInt();
                    if (playerChoice != 1 && playerChoice != 2) {
                        System.out.println("Invalid choice. Please enter 1 or 2.");
                    }
                } else {
                    System.out.println("Please enter a number.");
                    scan.next();
                }
            }

            boolean playerTurn = false;

            switch (playerChoice) {
                case 1:
                    if (player.speed > enemy.speed) {
                        System.out.println(player.name + "'s speed is higher, so they go first.");
                        playerTurn = true;
                    } else if (player.speed == enemy.speed) {
                        Random randForTurn = new Random();
                        System.out.println(enemy.name + "'s speed is higher, so they go first.");
                        int randTurn = randForTurn.nextInt(2) + 1;
                        if (randTurn == 1) {
                            System.out.println(player.name + "'s speed is higher, so they go first.");
                            playerTurn = true;
                        } else {
                            System.out.println(enemy.name + "'s speed is higher, so they go first.");
                        }
                    }
                    if (playerTurn) {
                        enemy.takeDamage(player.getAttack());
                        System.out.println("You attack " + enemy.name + ", doing " + player.getAttack() + " damage!");
                        if (enemy.isAlive()) {
                            player.takeDamage(enemy.getAttack());
                            System.out.println(enemy.name + " attacks " + player.name + ", doing " + enemy.getAttack() + " damage!");
                        }
                    } else {
                        player.takeDamage(enemy.getAttack());
                        System.out.println(enemy.name + " attacks " + player.name + ", doing " + enemy.getAttack() + " damage!");
                        if (player.isAlive()) {
                            enemy.takeDamage(player.getAttack());
                            System.out.println("You attack " + enemy.name + ", doing " + player.getAttack() + " damage!");
                        }
                    }
                    System.out.println(player.name + " HP: " + player.health);
                    System.out.println(enemy.name + " HP: " + enemy.health);
                    break;

                case 2:
                    System.out.println(player.inventoryToString());
                    System.out.println("Enter the slot number of the item you wish to use:");

                    int itemSlot = -1;
                    boolean validSlot = false;

                    while (!validSlot) {
                        if (scan.hasNextInt()) {
                            itemSlot = scan.nextInt();
                            if (itemSlot >= 1 && itemSlot <= player.inventory.size()) {
                                validSlot = true;
                                player.takeDamage(enemy.getAttack());
                                System.out.println(enemy.name + " attacks " + player.name + ", doing " + enemy.getAttack() + " damage!");
                            } else {
                                System.out.println("Invalid slot number. Try again:");
                            }
                        } else {
                            System.out.println("Please enter a valid number:");
                            scan.next(); // consume invalid input
                        }
                    }

                    Item itemToUse = player.inventory.get(itemSlot - 1);
                    player.useItem(itemToUse);
                    break;
            }
        }

        if (player.isAlive()) {
            System.out.println("You have defeated " + enemy.getName() + "!\n");
        } else {
            System.out.println("You were defeated by " + enemy.getName() + "...");
            // ← only this line changed:
            System.out.println("You made it to Room "
                    + (currentFloor.getRoomIndex() - 1)
                    + " of Floor "
                    + currentFloorNumber
                    + ".");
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
        ;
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