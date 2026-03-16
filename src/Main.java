import java.util.*;

/* ===============================
   ABSTRACT CLASS Room
   =============================== */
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

/* ===============================
   ROOM TYPES
   =============================== */
class SingleRoom extends Room {
  public SingleRoom() { super(1, 250, 1500.0); }
}

class DoubleRoom extends Room {
  public DoubleRoom() { super(2, 400, 2500.0); }
}

class SuiteRoom extends Room {
  public SuiteRoom() { super(3, 750, 5000.0); }
}

/* ===============================
   CLASS RoomInventory
   =============================== */
class RoomInventory {
  private Map<String, Integer> roomAvailability;

  public RoomInventory() {
    roomAvailability = new HashMap<>();
    initializeInventory();
  }

  private void initializeInventory() {
    roomAvailability.put("Single Room", 5);
    roomAvailability.put("Double Room", 3);
    roomAvailability.put("Suite Room", 2);
  }

  public Map<String, Integer> getRoomAvailability() { return roomAvailability; }

  public void updateAvailability(String roomType, int count) {
    roomAvailability.put(roomType, count);
  }
}

/* ===============================
   CLASS Reservation
   =============================== */
class Reservation {
  private String guestName;
  private String roomType;

  public Reservation(String guestName, String roomType) {
    this.guestName = guestName;
    this.roomType = roomType;
  }

  public String getGuestName() { return guestName; }
  public String getRoomType() { return roomType; }
}

/* ===============================
   CLASS BookingRequestQueue
   =============================== */
class BookingRequestQueue {
  private Queue<Reservation> requestQueue;

  public BookingRequestQueue() {
    requestQueue = new LinkedList<>();
  }

  public void addRequest(Reservation reservation) {
    requestQueue.offer(reservation);
  }

  public Reservation getNextRequest() {
    return requestQueue.poll();
  }

  public boolean hasPendingRequests() {
    return !requestQueue.isEmpty();
  }
}

/* ===============================
   CLASS RoomAllocationService
   =============================== */
class RoomAllocationService {

  private Set<String> allocatedRoomIds;
  private Map<String, Set<String>> assignedRoomsByType;

  public RoomAllocationService() {
    allocatedRoomIds = new HashSet<>();
    assignedRoomsByType = new HashMap<>();
  }

  public void allocateRoom(Reservation reservation, RoomInventory inventory) {

    String roomType = reservation.getRoomType();
    Map<String, Integer> availability = inventory.getRoomAvailability();

    Integer availableCount = availability.getOrDefault(roomType, 0);

    if (availableCount == null || availableCount <= 0) {
      System.out.println("No available " + roomType + " for guest " + reservation.getGuestName());
      return;
    }

    // Generate unique room ID
    String roomId = generateRoomId(roomType);

    // Update assigned rooms map
    assignedRoomsByType.computeIfAbsent(roomType, k -> new HashSet<>()).add(roomId);
    allocatedRoomIds.add(roomId);

    // Update inventory
    inventory.updateAvailability(roomType, availableCount - 1);

    // Display allocation confirmation
    System.out.println("Guest: " + reservation.getGuestName() +
            " assigned Room ID: " + roomId +
            " (" + roomType + ")");
  }

  private String generateRoomId(String roomType) {
    String prefix = "";
    switch (roomType) {
      case "Single Room": prefix = "S"; break;
      case "Double Room": prefix = "D"; break;
      case "Suite Room": prefix = "SU"; break;
      default: prefix = "R"; break;
    }

    int id = 1;
    while (allocatedRoomIds.contains(prefix + id)) {
      id++;
    }
    return prefix + id;
  }
}

/* ===============================
   MAIN CLASS
   =============================== */
public class Main {

  public static void main(String[] args) {

    // Initialize inventory and booking queue
    RoomInventory inventory = new RoomInventory();
    BookingRequestQueue bookingQueue = new BookingRequestQueue();

    // Sample reservations
    bookingQueue.addRequest(new Reservation("Abhi", "Single Room"));
    bookingQueue.addRequest(new Reservation("Subha", "Double Room"));
    bookingQueue.addRequest(new Reservation("Vanmathi", "Suite Room"));
    bookingQueue.addRequest(new Reservation("Karthik", "Single Room"));

    // Room allocation service
    RoomAllocationService allocationService = new RoomAllocationService();

    System.out.println("Room Allocation Processing\n");

    // Process reservations FIFO
    while (bookingQueue.hasPendingRequests()) {
      Reservation reservation = bookingQueue.getNextRequest();
      allocationService.allocateRoom(reservation, inventory);
    }

    System.out.println("\nRemaining Inventory:");
    inventory.getRoomAvailability().forEach((roomType, count) ->
            System.out.println(roomType + ": " + count + " rooms remaining"));
  }
}