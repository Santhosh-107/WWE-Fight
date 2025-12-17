
import java.util.*;

class Fight {
    int id;
    String fighter1;
    String fighter2;
    String date;
    int availableSeats;
    int pricePerSeat;

    public Fight(int id, String fighter1, String fighter2, String date, int seats, int price) {
        this.id = id;
        this.fighter1 = fighter1;
        this.fighter2 = fighter2;
        this.date = date;
        this.availableSeats = seats;
        this.pricePerSeat = price;
    }

    public void display() {
        System.out.println(id + ". " + fighter1 + " vs " + fighter2 +
                " | Date: " + date +
                " | Seats: " + availableSeats +
                " | Price: ₹" + pricePerSeat);
    }
}

class Booking {
    int bookingId;
    String username;
    Fight fight;
    int seatsBooked;
    int totalAmount;
    String paymentMode;

    public Booking(int bookingId, String username, Fight fight,
                   int seats, int amount, String mode) {
        this.bookingId = bookingId;
        this.username = username;
        this.fight = fight;
        this.seatsBooked = seats;
        this.totalAmount = amount;
        this.paymentMode = mode;
    }

    public void display() {
        System.out.println("Booking ID: " + bookingId +
                ", User: " + username +
                ", Fight: " + fight.fighter1 + " vs " + fight.fighter2 +
                ", Seats: " + seatsBooked +
                ", Amount Paid: ₹" + totalAmount +
                ", Payment: " + paymentMode);
    }
}

public class WWEFightTicketBookingSystem {

    static ArrayList<Fight> fights = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static int bookingCounter = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        fights.add(new Fight(1, "Vasanthan", "Monish", "15-Jan-2026", 50, 500));
        fights.add(new Fight(2, "Udhayasankar", "Vishal", "20-Jan-2026", 40, 600));
        fights.add(new Fight(3, "Poovarasan", "Pushpanathan", "25-Jan-2026", 30, 700));

        while (true) {
            System.out.println("\n===== WWE FIGHT TICKET BOOKING SYSTEM =====");
            System.out.println("1. View Fights");
            System.out.println("2. Book Tickets");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View My Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: viewFights(); break;
                case 2: bookTicket(sc); break;
                case 3: cancelBooking(sc); break;
                case 4: viewBookings(); break;
                case 5:
                    System.out.println("Thank you! Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public static void viewFights() {
        System.out.println("\nAvailable Fights:");
        for (Fight f : fights) f.display();
    }

    public static void bookTicket(Scanner sc) {
        viewFights();
        System.out.print("Enter Fight ID: ");
        int id = sc.nextInt();

        Fight selectedFight = null;
        for (Fight f : fights) if (f.id == id) selectedFight = f;

        if (selectedFight == null) {
            System.out.println("Invalid Fight ID!");
            return;
        }

        System.out.print("Enter your name: ");
        String name = sc.next();

        System.out.print("Enter number of seats: ");
        int seats = sc.nextInt();

        if (seats > selectedFight.availableSeats) {
            System.out.println("Not enough seats available!");
            return;
        }

        int totalAmount = seats * selectedFight.pricePerSeat;
        System.out.println("Total Amount: ₹" + totalAmount);

        System.out.println("Select Payment Method:");
        System.out.println("1. UPI");
        System.out.println("2. Debit Card");
        System.out.println("3. Credit Card");
        System.out.print("Choice: ");
        int payChoice = sc.nextInt();

        String paymentMode;
        switch (payChoice) {
            case 1: paymentMode = "UPI"; break;
            case 2: paymentMode = "Debit Card"; break;
            case 3: paymentMode = "Credit Card"; break;
            default:
                System.out.println("Payment Failed!");
                return;
        }

        System.out.println("Payment Successful via " + paymentMode + " ✔");

        selectedFight.availableSeats -= seats;
        Booking b = new Booking(bookingCounter++, name,
                selectedFight, seats, totalAmount, paymentMode);
        bookings.add(b);

        System.out.println("✔ Booking Confirmed!");
        b.display();
    }

    public static void cancelBooking(Scanner sc) {
        System.out.print("Enter Booking ID to cancel: ");
        int id = sc.nextInt();

        Booking toRemove = null;
        for (Booking b : bookings) if (b.bookingId == id) toRemove = b;

        if (toRemove == null) {
            System.out.println("Invalid Booking ID!");
            return;
        }

        toRemove.fight.availableSeats += toRemove.seatsBooked;
        bookings.remove(toRemove);

        System.out.println("✔ Booking Cancelled & Amount Refunded!");
    }

    public static void viewBookings() {
        System.out.println("\nYour Bookings:");
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (Booking b : bookings) b.display();
    }
}
