public class Main {
    public static void main(String[] args) {
        DungeonMaster dungeonMaster = new DungeonMaster();

        //Create a new character
        int[] statDistribution = new int[4]; // Placeholder, actual stats will be asked inside createCharacter
        Player player = dungeonMaster.createCharacter("", statDistribution);

        System.out.println("Welcome to the Dungeon!");

        //Game loop
        while (player.isAlive()) {
            dungeonMaster.nextTurn();
        }

        System.out.println("Game Over!");
        DungeonMaster.presentScore();
    }
}