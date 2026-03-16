import java.util.HashMap;
import java.util.Map;

/**
 * ABSTRACT CLASS Room
 * Represents common room attributes.
 */
abstract class Room {

  protected int numberOfBeds;
  protected int squareFeet;
  protected double pricePerNight;

  public Room(int numberOfBeds, int squareFeet, double pricePerNight) {
    this.numberOfBeds = numberOfBeds;
    this.squareFeet = squareFeet;
    this.pricePerNight = pricePerNight;
  }

  public void displayRoomDetails() {
    System.out.println("Beds: " + numberOfBeds);
    System.out.println("Size: " + squareFeet + " sqft");
    System.out.println("Price per night: " + pricePerNight);
  }
}


/**
 * CLASS SingleRoom
 */
class SingleRoom extends Room {

  public SingleRoom() {
    super(1, 250, 1500.0);
  }
}


/**
 * CLASS DoubleRoom
 */
class DoubleRoom extends Room {

  public DoubleRoom() {
    super(2, 400, 2500.0);
  }
}


/**
 * CLASS SuiteRoom
 */
class SuiteRoom extends Room {

  public SuiteRoom() {
    super(3, 750, 5000.0);
  }
}


/**
 *
 * CLASS RoomInventory
 *
 * Use Case 3: Centralized Room Inventory Management
 *
 * This class stores room availability centrally.
 */
class RoomInventory {

  /**
   * Stores available room count for each room type.
   * Key -> Room type
   * Value -> Available count
   */
  private Map<String, Integer> roomAvailability;

  /**
   * Constructor initializes inventory.
   */
  public RoomInventory() {
    roomAvailability = new HashMap<>();
    initializeInventory();
  }

  /**
   * Initializes default room availability.
   */
  private void initializeInventory() {
    roomAvailability.put("Single Room", 5);
    roomAvailability.put("Double Room", 3);
    roomAvailability.put("Suite Room", 2);
  }

  /**
   * Returns availability map.
   */
  public Map<String, Integer> getRoomAvailability() {
    return roomAvailability;
  }

  /**
   * Updates availability for a room type.
   */
  public void updateAvailability(String roomType, int count) {
    roomAvailability.put(roomType, count);
  }
}


/**
 *
 * MAIN CLASS
 *
 * Use Case 3: Inventory Setup
 */
public class Main {

  public static void main(String[] args) {

    RoomInventory inventory = new RoomInventory();

    SingleRoom single = new SingleRoom();
    DoubleRoom doubleRoom = new DoubleRoom();
    SuiteRoom suite = new SuiteRoom();

    System.out.println("Hotel Room Inventory Status\n");

    System.out.println("Single Room:");
    single.displayRoomDetails();
    System.out.println("Available Rooms: " + inventory.getRoomAvailability().get("Single Room"));

    System.out.println("\nDouble Room:");
    doubleRoom.displayRoomDetails();
    System.out.println("Available Rooms: " + inventory.getRoomAvailability().get("Double Room"));

    System.out.println("\nSuite Room:");
    suite.displayRoomDetails();
    System.out.println("Available Rooms: " + inventory.getRoomAvailability().get("Suite Room"));
  }
}