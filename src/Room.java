import java.util.ArrayList;
import java.util.List;

/**
 * Represents a room in the dungeon. Each room contains entities and the player moves from room to room.
 */
    public abstract class Room {
        private final List<Entity> entities;
        private final int roomNumber;

        public Room(int roomNumber) {
            this.entities = new ArrayList<>();
            this.roomNumber = roomNumber;
        }

    /**
     * Adds an entity to the room.
     * @param e The entity to add.
     */
    public void addEntity(Entity e) {
        if (e != null) {
            entities.add(e);
        }
    }

    /**
     * Removes an entity from the room.
     * @param e The entity to remove.
     */
    public void removeEntity(Entity e) {
        entities.remove(e);
    }

    /**
     * Adds points to the player's score based on the room's events.
     * @param points The points to add.
     * @return The new score.
     */
    public int addScore(int points) {
        return points;
    }

    /**
     * Retrieves the first entity from the room, or null if no entities.
     * @return The first entity in the room, or null.
     */
    public Entity getEntity() {
        if (entities.isEmpty()) {
            return null;
        }
        return entities.getFirst();
    }

    /**
     * Retrieves the list of entities in the room.
     * @return The list of entities.
     */
    public List<Entity> getEntities() {
        return entities;
    }

    /**
     * Retrieves the room number.
     * @return The room's number.
     */
    public int getRoomNumber() {
        return roomNumber;
    }

    /**
     * Checks if the room has been cleared (no entities left).
     * @return true if cleared, false otherwise.
     */
    public boolean isCleared() {
        return entities.isEmpty();
    }
}