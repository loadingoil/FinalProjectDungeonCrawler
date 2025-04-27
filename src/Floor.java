import java.util.HashSet;
import java.util.Set;

/**
 * Represents a floor in the dungeon, containing a set of rooms.
 */
public class Floor {
    private Set<Room> rooms;
    private int floorNumber;

    public Floor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.rooms = new HashSet<>();
    }

    /**
     * Adds a room to the floor.
     * @param room The room to add.
     */
    public void addRoom(Room room) {
        rooms.add(room);
    }

    /**
     * Removes a room from the floor.
     * @param room The room to remove.
     */
    public void removeRoom(Room room) {
        rooms.remove(room);
    }

    /**
     * Checks if all rooms on the floor have been cleared.
     * A room is considered cleared if it has no entities.
     * @return true if all rooms are cleared, false otherwise.
     */
    public boolean isCleared() {
        for (Room room : rooms) {
            if (!room.getEntities().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public Set<Room> getRooms() {
        return rooms;
    }

    public int getFloorNumber() {
        return floorNumber;
    }
}