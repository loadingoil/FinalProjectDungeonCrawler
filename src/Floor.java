import java.util.*;

/**
 * Represents a floor in the dungeon, containing a set of rooms.
 */
public class Floor {
    private final LinkedList<Room> floorRooms;
    private final int floorNumber;
    private static final Random randRoom = new Random();

    // Track which room index the player is on (1–5)
    private int currentRoomIndex = 1;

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
     * Adds a room to the floor, choosing hostile or neutral at random.
     */
    public void addRoom() {
        int randRoomResult = randRoom.nextInt(10);  // values: 0–9
        Room roomToAdd;

        if (randRoomResult <= 5) {
            roomToAdd = new HostileRoom(floorNumber);
        } else {
            roomToAdd = new NeutralRoom(floorNumber);
        }

        // If for some reason that room ended up empty, re-roll once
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
     * Moves to and returns the next room in the queue.
     * Returns null when no rooms remain.
     * UPDATED to increment currentRoomIndex correctly.
     */
    public Room nextRoom() {
        if (floorRooms.isEmpty()) {
            return null;
        }
        Room next = floorRooms.removeFirst();
        currentRoomIndex++;
        return next;
    }

    /**
     * Returns the number of rooms on this floor.
     */
    public LinkedList<Room> getRooms() {
        return floorRooms;
    }

    /**
     * Peeks at the current room without removing it.
     */
    public Room getCurrentRoom() {
        return floorRooms.getFirst();
    }

    /**
     * @return this floor's number (1, 2, 3, …).
     */
    public int getFloorNumber() {
        return floorNumber;
    }

    /**
     * Accessor for the player's current room index (1–5) on this floor.
     */
    public int getRoomIndex() {
        return currentRoomIndex;
    }


    public boolean isCleared() {
        return floorRooms.isEmpty();
    }
}
