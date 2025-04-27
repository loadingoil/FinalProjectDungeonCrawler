import java.util.Scanner;

/**
 * Manages the overall game, including room progression, player stats, and game state.
 */
public class DungeonMaster {
    private static int score;
    private int roomCount;
    private Player player;
    private Room currentRoom;
    private Floor currentFloor;
    private int currentFloorNumber;

    /**
     * Creates a new player character.
     * @param name The name of the player.
     * @param statDistribution Array of stats (health, attack, defense, speed) to allocate to the player.
     * @return The newly created player.
     */
    public Player createCharacter(String name, int[] statDistribution) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter a name for your character: ");
        name = scan.nextLine();

        int totalPoints = 20;
        int health = 0, attack = 0, defense = 0, speed = 0;

        System.out.println("You have " + totalPoints + " points to distribute among your stats (Health, Attack, Defense, Speed).");

        while (totalPoints > 0) {
            System.out.println("Points remaining: " + totalPoints);
            System.out.print("Allocate points to Health: ");
            health = scan.nextInt();
            if (health > totalPoints) {
                System.out.println("You can't allocate more than " + totalPoints + " points. Try again.");
                continue;
            }
            totalPoints -= health;

            System.out.println("Points remaining: " + totalPoints);
            System.out.print("Allocate points to Attack: ");
            attack = scan.nextInt();
            if (attack > totalPoints) {
                System.out.println("You can't allocate more than " + totalPoints + " points. Try again.");
                totalPoints += health; // Reset back the health allocation
                continue;
            }
            totalPoints -= attack;

            System.out.println("Points remaining: " + totalPoints);
            System.out.print("Allocate points to Defense: ");
            defense = scan.nextInt();
            if (defense > totalPoints) {
                System.out.println("You can't allocate more than " + totalPoints + " points. Try again.");
                totalPoints += health + attack;
                continue;
            }
            totalPoints -= defense;

            System.out.println("Points remaining: " + totalPoints);
            System.out.print("Allocate points to Speed: ");
            speed = scan.nextInt();
            if (speed > totalPoints) {
                System.out.println("You can't allocate more than " + totalPoints + " points. Try again.");
                totalPoints += health + attack + defense;
                continue;
            }
            totalPoints -= speed;

            if (totalPoints > 0) {
                System.out.println("You didn't spend all your points. Restarting allocation.");
                totalPoints = 20;
                continue;
            }

            statDistribution = new int[4];
            statDistribution[0] = health;
            statDistribution[1] = attack;
            statDistribution[2] = defense;
            statDistribution[3] = speed;
        }

        // Create the player with the allocated stats
        player = new Player(name, health, attack, defense, speed);
        System.out.println("Character created: " + name + " [Health: " + health + ", Attack: " + attack + ", Defense: " + defense + ", Speed: " + speed + "]");
        return player;
    }

    /**
     * Starts a new floor with a given floor number.
     */
    public void startNewFloor(int floorNumber) {
        currentFloor = new Floor(floorNumber);
        currentFloorNumber = floorNumber;
        roomCount = 0;
        System.out.println("Welcome to floor " + floorNumber);
        generateRoomsForFloor();
    }

    /**
     * Generates rooms for the current floor.
     * Here we are adding 5 rooms per floor.
     */
    public void generateRoomsForFloor() {
        for (int i = 0; i < 5; i++) {
            Room room = new Room(++roomCount);
            currentFloor.addRoom(room);
            System.out.println("Room " + roomCount + " created!");
        }
    }

    /**
     * Moves the player to the next room in the dungeon.
     * @return The next room.
     */
    public Room nextRoom() {
        roomCount++;
        currentRoom = new Room(roomCount);
        return currentRoom;
    }

    /**
     * Advances the game by one turn, handling combat and interactions.
     */
    public void nextTurn() {
        if (currentRoom == null) {
            nextRoom();
        }

        Entity entity = currentRoom.getEntity();
        if (entity instanceof Hostile) {
            handleBattle(player, (Hostile) entity);
        } else if (entity instanceof Neutral) {
            handleInteraction(player, (Neutral) entity);
        } else {
            System.out.println("The room is empty. Moving on...");
        }
    }

    /**
     * Displays the current score to the player.
     */
    public static void presentScore() {
        System.out.println("Your current score: " + score);
    }

    /**
     * Handles the battle between the player and a hostile enemy.
     * @param player The player character.
     * @param enemy The hostile enemy.
     */
    public void handleBattle(Player player, Hostile enemy) {
        System.out.println("A battle begins against " + enemy.getName() + "!");
        while (player.isAlive() && enemy.isAlive()) {
            enemy.takeDamage(player.calculateTotalAttack());
            if (enemy.isAlive()) {
                player.takeDamage(enemy.getAttack());
            }
        }

        if (player.isAlive()) {
            System.out.println("You defeated " + enemy.getName() + "!");
            score += 100;
        } else {
            System.out.println("You have been defeated...");
        }
    }

    /**
     * Handles the interaction between the player and a neutral entity.
     * @param player The player character.
     * @param neutral The neutral entity.
     */
    public void handleInteraction(Player player, Neutral neutral) {
        System.out.println("You meet " + neutral.getName() + ". They seem friendly.");
        neutral.interact(player);
    }
}