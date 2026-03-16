import java.util.LinkedList;
import java.util.Queue;

/* ===============================
   CLASS Reservation
   =============================== */
class Reservation {

  /** Name of the guest making the booking. */
  private String guestName;

  /** Requested room type. */
  private String roomType;

  /**
   * Creates a new booking request.
   * @param guestName name of the guest
   * @param roomType requested room type
   */
  public Reservation(String guestName, String roomType) {
    this.guestName = guestName;
    this.roomType = roomType;
  }

  /** @return guest name */
  public String getGuestName() {
    return guestName;
  }

  /** @return requested room type */
  public String getRoomType() {
    return roomType;
  }
}

/* ===============================
   CLASS BookingRequestQueue
   =============================== */
class BookingRequestQueue {

  /** Queue that stores booking requests. */
  private Queue<Reservation> requestQueue;

  /** Initializes an empty booking queue. */
  public BookingRequestQueue() {
    requestQueue = new LinkedList<>();
  }

  /**
   * Adds a booking request to the queue.
   * @param reservation booking request
   */
  public void addRequest(Reservation reservation) {
    requestQueue.offer(reservation);
  }

  /**
   * Retrieves and removes the next booking request.
   * @return next reservation request
   */
  public Reservation getNextRequest() {
    return requestQueue.poll();
  }

  /**
   * Checks whether there are pending booking requests.
   * @return true if queue is not empty
   */
  public boolean hasPendingRequests() {
    return !requestQueue.isEmpty();
  }
}

/* ===============================
   MAIN CLASS
   =============================== */
public class Main {

  public static void main(String[] args) {

    // Display application header
    System.out.println("Booking Request Queue");

    // Initialize booking queue
    BookingRequestQueue bookingQueue = new BookingRequestQueue();

    // Create booking requests
    Reservation r1 = new Reservation("Abhi", "Single");
    Reservation r2 = new Reservation("Subha", "Double");
    Reservation r3 = new Reservation("Vanmathi", "Suite");

    // Add requests to the queue
    bookingQueue.addRequest(r1);
    bookingQueue.addRequest(r2);
    bookingQueue.addRequest(r3);

    // Process booking requests in FIFO order
    while (bookingQueue.hasPendingRequests()) {

      Reservation r = bookingQueue.getNextRequest();

      System.out.println(
              "Processing booking for Guest: " +
                      r.getGuestName() +
                      ", Room Type: " +
                      r.getRoomType()
      );
    }
  }
}
