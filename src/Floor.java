import java.util.*;

/**
 * Represents a floor in the dungeon, containing a set of rooms.
 */
public class Floor {
    private final LinkedList<Room> floorRooms;
    private final int floorNumber;
    private static final Random randRoom = new Random();

    public Floor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.floorRooms = new LinkedList<>();
    }

    /**
     * Generates rooms for the current floor.
     * Here we are adding 5 rooms per floor.
     */
    public void generateRoomsForFloor() {
        for (int i = 0; i < 5; i++) {
            addRoom();
        }
        System.out.println("There are five rooms on this floor!");
    }

    /**
     * Adds a room to the floor.
     */
    public void addRoom() {
        int randRoomResult = randRoom.nextInt(10);  // values: 0–9
        Room roomToAdd;
        if (randRoomResult <= 5) {
            roomToAdd = new HostileRoom(floorNumber);
        } else {
            roomToAdd = new NeutralRoom(floorNumber);
        }

        if (roomToAdd.getEntities().isEmpty()) {
            randRoomResult = randRoom.nextInt(2);
            if (randRoomResult == 0) {
                roomToAdd = new HostileRoom(floorNumber);
            } else {
                roomToAdd = new NeutralRoom(floorNumber);
            }
        }

        floorRooms.add(roomToAdd);
    }

    /**
     * Removes a room from the floor.
     * @param room The room to remove.
     */
    public void removeRoom(Room room) {
        floorRooms.remove(room);
    }

    /**
     * Checks if all rooms on the floor have been cleared.
     * A room is considered cleared if it has no entities.
     * @return true if all rooms are cleared, false otherwise.
     */
    public boolean isCleared() {
        for (Room room : floorRooms) {
            if (!room.getEntities().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Moves the player to the next room in the dungeon.
     * @return The next room.
     */
    public Room nextRoom() {
        floorRooms.removeFirst(); // remove current room

        if (floorRooms.isEmpty()) {
            return null; // no more rooms left
        }

        return floorRooms.getFirst(); // return next room
    }

    public LinkedList<Room> getRooms() {
        return floorRooms;
    }

    public Room getCurrentRoom() {
        return floorRooms.getFirst();
    }

    public int getFloorNumber() {
        return floorNumber;
    }
}