import java.util.HashMap;
import java.util.Map;

public class BookMyStayApp {

    static class RoomInventory {

        private Map<String, Integer> inventory;

        public RoomInventory() {
            inventory = new HashMap<>();
        }

        public void addRoomType(String roomType, int count) {
            if (count < 0) {
                System.out.println("Invalid room count.");
                return;
            }
            inventory.put(roomType, count);
        }

        public int getAvailability(String roomType) {
            return inventory.getOrDefault(roomType, 0);
        }

        public boolean bookRoom(String roomType) {
            int available = getAvailability(roomType);

            if (available > 0) {
                inventory.put(roomType, available - 1);
                return true;
            } else {
                System.out.println("No rooms available for: " + roomType);
                return false;
            }
        }

        public void releaseRoom(String roomType) {
            int available = getAvailability(roomType);
            inventory.put(roomType, available + 1);
        }

        public void displayInventory() {
            System.out.println("\nCurrent Room Inventory:");
            for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
    }

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        inventory.addRoomType("Standard", 5);
        inventory.addRoomType("Deluxe", 3);
        inventory.addRoomType("Suite", 2);

        inventory.displayInventory();

        System.out.println("\nBooking Deluxe room...");
        inventory.bookRoom("Deluxe");

        System.out.println("Booking Suite room...");
        inventory.bookRoom("Suite");

        inventory.displayInventory();

        System.out.println("\nReleasing Deluxe room...");
        inventory.releaseRoom("Deluxe");

        inventory.displayInventory();
    }
}