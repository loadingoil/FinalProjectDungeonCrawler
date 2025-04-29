import java.util.Random;

public class NeutralRoom extends Room {

    private Neutral neutralEntity;
    private static final Random randNeutral = new Random();

    public NeutralRoom(int roomNumber) {
        super(roomNumber);
        this.neutralEntity = generateNeutral();
        addEntity(neutralEntity);
    }

    // Generates a random neutral entity based on the room number
    private Neutral generateNeutral() {
        int randomNumber = randNeutral.nextInt(3);  // Random number to choose between different hostiles

        return switch (randomNumber) {
            case 0 -> new DeadAdventurer();
            case 1 -> new Apothecary();
            case 2 -> new MadDwarf();
            default -> throw new IllegalStateException("Error: chooseNeutral failed with number " + randomNumber);
        };
    }

    @Override
    public void addEntity(Entity e) {
        // Ensure that the neutral entity is only added once
        if (neutralEntity == null) {
            neutralEntity = generateNeutral();  // Generate and add a new neutral if needed
        }
        super.addEntity(e); // Call the parent method to add the entity to the room
    }

    @Override
    public void removeEntity(Entity e) {
        if (e != null && neutralEntity.doneInteraction) {
            super.removeEntity(e);  // Only remove entity if the interaction is done
        }
    }
}