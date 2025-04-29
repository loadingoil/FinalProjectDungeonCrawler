import java.util.Scanner;

// HANDLE INPUT MISMATCHES (ALSO IN DM)

public class Main {
    public static void main(String[] args) {
        DungeonMaster dungeonMaster = new DungeonMaster();
        boolean start = false;
        Scanner inputScan = new Scanner(System.in);
        int playerInput = 0;

        int floorNum = 1;
        int roomNum = 0;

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
                inputScan.next();
            }
        }

        // Start the game loop
        while (player.isAlive()) {
            // Start a new floor
            dungeonMaster.startNewFloor(floorNum);

            // Loop through rooms on the current floor
            while (!dungeonMaster.getCurrentFloor().isCleared() && player.isAlive()) {
                Room currentRoom = dungeonMaster.getCurrentRoom();
                roomNum = currentRoom.getRoomNumber();
                //System.out.println("\nYou are in Room " + dungeonMaster.getRoomNum() + ".");

                // Handle room interactions (combat, neutral, empty, etc.)
                dungeonMaster.moveToNextRoom();

                // If all rooms on the floor are cleared, break out of the loop and go to next floor
                if (dungeonMaster.getCurrentFloor().isCleared()) {
                    System.out.println("\nAll rooms cleared on Floor " + dungeonMaster.getFloorNum() + ".");
                    floorNum++;
                }
            }
        }

        System.out.println("\nGame Over!");
        DungeonMaster.presentScore();
    }
}