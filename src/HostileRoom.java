import java.util.Random;

public class HostileRoom extends Room {
    public HostileRoom(int roomNumber) {
        super(roomNumber);
    }

    public Entity chooseHostile() {
        Random random = new Random();
        int randomNumber = random.nextInt(4);
        Hostile chosenHostile;
        switch (randomNumber) {
            case 0:
                Goblin goblin = new Goblin(getRoomNumber());
                chosenHostile = goblin;
                break;
            case 1:
                Orc orc = new Orc(getRoomNumber());
                chosenHostile = orc;
                break;
            case 2:
                Skeleton skeleton = new Skeleton(getRoomNumber());
                chosenHostile = skeleton;
                break;
            case 3:
                Zombie zombie = new Zombie(getRoomNumber());
                chosenHostile = zombie;
                break;
            default:
                throw new IllegalStateException("Error: chooseHostile failed with number " + randomNumber);
        }
        return chosenHostile;
    }

    @Override
    public void addEntity(Entity e) {
        e = chooseHostile();
        super.addEntity(e);
    }

    @Override
    public void removeEntity(Entity e) {
        if (!e.isAlive()) {
            removeEntity(e);
        }
    }
}