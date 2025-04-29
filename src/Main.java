import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DungeonMaster dungeonMaster = new DungeonMaster();
        Scanner inputScan = new Scanner(System.in);
        int playerInput = 0;
        int floorNum = 1;

        // Create a new character
        Player player = dungeonMaster.createCharacter("");

        System.out.println("\nWelcome to the Dungeon!");

        // Wait for the user to start the journey
        while (playerInput != 1) {
            System.out.println("Enter 1 to start your journey.");
            if (inputScan.hasNextInt()) {
                playerInput = inputScan.nextInt();
            } else {
                System.out.println("Please enter 1 to start.");
                inputScan.next(); // consume invalid input
            }
        }

        // Start the game loop
        while (player.isAlive()) {
            // Start a new floor
            dungeonMaster.startNewFloor(floorNum);

            // Move through all rooms on the current floor
            while (!dungeonMaster.getCurrentFloor().isCleared() && player.isAlive()) {
                dungeonMaster.moveToNextRoom(); // This both advances and handles the room
            }

            if (player.isAlive()) {
                System.out.println("\nAll rooms cleared on Floor " + dungeonMaster.getFloorNum() + ".");
                floorNum++;
            }
        }

        System.out.println("\nGame Over!");
        DungeonMaster.presentScore();
    }
}
