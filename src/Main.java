import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DungeonMaster dungeonMaster = new DungeonMaster();
        boolean start = false;
        Scanner inputScan = new Scanner(System.in);
        int playerInput = 0;

        int floorNum = 1;
        int roomNum = 1;

        //Create a new character
        Player player = dungeonMaster.createCharacter("");

        System.out.println("Welcome to the Dungeon!");

        while (playerInput != 1) {
            System.out.println("Enter 1 to start your journey.");
            playerInput = inputScan.nextInt();
        }

        while (player.isAlive()) {
            dungeonMaster.startNewFloor(floorNum);
            System.out.println("You are in Room " + roomNum + ".");
        }

        System.out.println("Game Over!");
        DungeonMaster.presentScore();
    }
}