/**
 *
 * ABSTRACT CLASS Room
 *
 * Use Case 2: Basic Room Types & Static Availability
 *
 * Description:
 * This abstract class represents a generic hotel room.
 * It models attributes that are intrinsic to a room type
 * and remain constant regardless of availability.
 *
 * @version 2.1
 */
abstract class Room {

  /** Number of beds available in the room. */
  protected int numberOfBeds;

  /** Total size of the room in square feet. */
  protected int squareFeet;

  /** Price charged per night for this room type. */
  protected double pricePerNight;

  /**
   * Constructor used by child classes to
   * initialize common room attributes.
   */
  public Room(int numberOfBeds, int squareFeet, double pricePerNight) {
    this.numberOfBeds = numberOfBeds;
    this.squareFeet = squareFeet;
    this.pricePerNight = pricePerNight;
  }

  /** Displays room details. */
  public void displayRoomDetails() {
    System.out.println("Beds: " + numberOfBeds);
    System.out.println("Room Size: " + squareFeet + " sq ft");
    System.out.println("Price Per Night: ₹" + pricePerNight);
    System.out.println("----------------------------------");
  }
}


/**
 * CLASS SingleRoom
 *
 * Represents a single room in the hotel.
 *
 * @version 2.1
 */
class SingleRoom extends Room {

  /** Initializes a SingleRoom with predefined attributes */
  public SingleRoom() {
    super(1, 250, 1500.0);
  }
}


/**
 * CLASS DoubleRoom
 *
 * Represents a double room in the hotel.
 *
 * @version 2.1
 */
class DoubleRoom extends Room {

  /** Initializes a DoubleRoom with predefined attributes */
  public DoubleRoom() {
    super(2, 400, 2500.0);
  }
}


/**
 *
 * MAIN CLASS
 *
 * Use Case 2: Basic Room Types & Static Availability
 *
 * @version 2.1
 */
public class Main {

  public static void main(String[] args) {

    // Static availability variables
    int availableSingleRooms = 5;
    int availableDoubleRooms = 3;

    // Create room objects
    SingleRoom singleRoom = new SingleRoom();
    DoubleRoom doubleRoom = new DoubleRoom();

    System.out.println("===== Hotel Room Types =====");

    System.out.println("\nSingle Room Details:");
    singleRoom.displayRoomDetails();
    System.out.println("Available Single Rooms: " + availableSingleRooms);

    System.out.println("\nDouble Room Details:");
    doubleRoom.displayRoomDetails();
    System.out.println("Available Double Rooms: " + availableDoubleRooms);
  }
}