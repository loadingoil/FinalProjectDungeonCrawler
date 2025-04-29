import java.util.Random;

public class HostileRoom extends Room {

    private Hostile hostileEntity;
    private static final Random randHostile = new Random();

    public HostileRoom(int roomNumber) {
        super(roomNumber);
        this.hostileEntity = generateHostile();
        addEntity(hostileEntity);
    }

    // Generates a random hostile entity based on the room number
    private Hostile generateHostile() {
        int randomNumber = randHostile.nextInt(4);  // Random number to choose between different hostiles
        Hostile chosenHostile;

        switch (randomNumber) {
            case 0:
                chosenHostile = new Goblin(getRoomNumber());
                break;
            case 1:
                chosenHostile = new Orc(getRoomNumber());
                break;
            case 2:
                chosenHostile = new Skeleton(getRoomNumber());
                break;
            case 3:
                chosenHostile = new Zombie(getRoomNumber());
                break;
            default:
                throw new IllegalStateException("Error: chooseHostile failed with number " + randomNumber);
        }

        return chosenHostile;
    }

    @Override
    public void addEntity(Entity e) {
        // Ensure that the hostile entity is only added once
        if (hostileEntity == null) {
            hostileEntity = generateHostile();  // Generate and add a new hostile if needed
        }
        super.addEntity(e); // Call the parent method to add the entity to the room
    }

    @Override
    public void removeEntity(Entity e) {
        if (e != null && !e.isAlive()) {
            super.removeEntity(e);  // Only remove entity if it's not alive
        }
    }
}
