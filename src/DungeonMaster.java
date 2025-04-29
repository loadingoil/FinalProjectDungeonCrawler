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
    private int roomNumber = 1;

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
        player.allocateStats(10000000+health, 10+attack, 20+defense, 20+speed);
        System.out.println("\nCharacter created: " + player.getName() + "\nStats: [Health: " + player.getHealth() + ", Attack: " + player.getAttack() + ", Defense: " + player.getDefense() + ", Speed: " + player.getSpeed() + "]");
        return player;
    }

    /**
     * Starts a new floor with a given floor number.
     */
    public void startNewFloor(int floorNumber) {
        currentFloor = new Floor(floorNumber);
        currentFloorNumber = floorNumber;
        roomNumber = 1;
        System.out.println("Welcome to Floor " + floorNumber + ".");

        // Generate rooms and begin at the first
        currentFloor.generateRoomsForFloor();
        currentRoom = currentFloor.getCurrentRoom();
        System.out.println("You are in Room " + currentRoom.getRoomNumber() + " of Floor " + currentFloorNumber + ".");

        handleRoom(currentRoom);
    }

    /**
     * Moves the player to the next room and handles interactions or combat.
     */
    public void moveToNextRoom() {
        System.out.println("== Moving to next room ==");
        System.out.println("Current floor: " + currentFloorNumber);
        System.out.println("Current room: " + currentFloor.getRoomIndex() + " of Floor " + currentFloorNumber);

        // handle the current room (combat or interaction)
        if (currentRoom instanceof HostileRoom) {
            handleHostileRoom((HostileRoom) currentRoom);
        } else if (currentRoom instanceof NeutralRoom) {
            handleNeutralRoom((NeutralRoom) currentRoom);
        }

        // AFTER handling the room, check for player death first...
        if (!player.isAlive()) {
            System.out.println("\nGame Over!");
            presentScore();
            System.exit(0);
        }

        // then check if the floor is fully cleared...
        if (currentFloor.isCleared()) {
            System.out.println("\nAll rooms cleared on Floor " + currentFloorNumber + ".");
            startNewFloor(currentFloorNumber + 1);
            return;
        }

        // otherwise, move on to the next room...
        Room next = currentFloor.nextRoom();
        currentRoom = next;
        System.out.println("\nYou are in Room "
                + currentFloor.getRoomIndex()
                + " of Floor "
                + currentFloorNumber
                + ".");
    }


    private void handleRoom(Room room) {
        if (room instanceof HostileRoom) {
            handleHostileRoom((HostileRoom) room);
        } else if (room instanceof NeutralRoom) {
            handleNeutralRoom((NeutralRoom) room);
        } // no empty-room branch
    }

    /**
     * Handles interactions with a hostile room.
     */
    public void handleHostileRoom(HostileRoom room) {
        Entity entity = room.getEntity();
        if (entity instanceof Hostile) {
            System.out.println("You enter a hostile room! Prepare for battle.");
            handleBattle(player, (Hostile) entity);
        }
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
                        playerTurn = true;
                    } else if (player.speed == enemy.speed) {
                        Random randForTurn = new Random();
                        int randTurn = randForTurn.nextInt(2) + 1;
                        if (randTurn == 1) {
                            playerTurn = true;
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
            System.out.println("You have defeated " + enemy.getName() + "!\n");;
        } else {
            System.out.println("You were defeated by " + enemy.getName() + "...");
            System.out.println("You made it to Room " + roomNumber + " of Floor " + currentFloorNumber + ".");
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
        neutral.interact(player);;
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

    public int getRoomNum() {
        return roomNumber;
    }
}