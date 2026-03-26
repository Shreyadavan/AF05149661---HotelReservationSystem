package app;
import java.util.Scanner;
import dao.RoomDAO;
import dao.BookingDAO;


public class MainApp {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        RoomDAO room = new RoomDAO();
        BookingDAO booking = new BookingDAO();

        while (true) {
            System.out.println("\n1. Add Room");
            System.out.println("2. View Rooms");
            System.out.println("3. Update Room");
            System.out.println("4. Delete Room");
            System.out.println("5. Book Room");
            System.out.println("6. View Bookings");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Exit");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Type: ");
                    String type = sc.next();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    room.addRoom(type, price, true);
                    break;

                case 2:
                    room.viewRooms();
                    break;

                case 3:
                    System.out.print("Room ID: ");
                    int id = sc.nextInt();
                    System.out.print("New Price: ");
                    double p = sc.nextDouble();
                    room.updateRoom(id, p);
                    break;

                case 4:
                    System.out.print("Room ID: ");
                    room.deleteRoom(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Room ID: ");
                    int rid = sc.nextInt();
                    System.out.print("Customer Name: ");
                    String name = sc.next();
                    System.out.print("Days: ");
                    int days = sc.nextInt();
                    booking.bookRoom(rid, name, days);
                    break;

                case 6:
                    booking.viewBookings();
                    break;

                case 7:
                    System.out.print("Booking ID: ");
                    booking.cancelBooking(sc.nextInt());
                    break;

                case 8:
                    System.exit(0);
            }
        }
    }
}