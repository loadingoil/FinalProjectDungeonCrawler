import java.util.ArrayList;

/**
 * Represents a room in the dungeon. Each room contains entities and the player moves from room to room.
 */
public class Room {
    private ArrayList<Entity> entities;
    private int roomNumber;

    public Room(int roomNumber) {
        this.entities = new ArrayList<>();
        this.roomNumber = roomNumber;
    }

    /**
     * Adds an entity to the room.
     * @param e The entity to add.
     */
    public void addEntity(Entity e) {
        //stub
    }

    /**
     * Removes an entity from the room.
     * @param e The entity to remove.
     */
    public void removeEntity(Entity e) {
        //stub
    }

    /**
     * Adds points to the player's score based on the room's events.
     * @param points The points to add.
     * @return The new score.
     */
    public int addScore(int points) {
        return 0;
    }

    /**
     * Retrieves the list of entities in the room.
     * @return The list of entities.
     */
    public ArrayList<Entity> getEntities() {
        return entities;
    }
}