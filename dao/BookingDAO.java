package dao;
import java.sql.*;
import db.DBConnection;


public class BookingDAO {

	    public void bookRoom(int roomId, String name, int days) {
	        try {
	            Connection con = DBConnection.getConnection();

	            PreparedStatement ps1 = con.prepareStatement(
	                "SELECT price, available FROM room WHERE room_id=?");
	            ps1.setInt(1, roomId);

	            ResultSet rs = ps1.executeQuery();

	            if (rs.next()) {
	                double price = rs.getDouble(1);
	                boolean available = rs.getBoolean(2);

	                if (available) {
	                    double total = price * days;

	                    PreparedStatement ps2 = con.prepareStatement(
	                        "INSERT INTO booking(room_id, customer_name, days, total_amount) VALUES (?, ?, ?, ?)");

	                    ps2.setInt(1, roomId);
	                    ps2.setString(2, name);
	                    ps2.setInt(3, days);
	                    ps2.setDouble(4, total);

	                    ps2.executeUpdate();

	                    // update availability
	                    PreparedStatement ps3 = con.prepareStatement(
	                        "UPDATE room SET available=false WHERE room_id=?");

	                    ps3.setInt(1, roomId);
	                    ps3.executeUpdate();

	                    System.out.println("Room booked!");
	                } else {
	                    System.out.println("Room not available!");
	                }
	            }

	        } catch (Exception e) {
	            System.out.println(e);
	        }
	    }

	    // READ BOOKINGS
	    public void viewBookings() {
	        try {
	            Connection con = DBConnection.getConnection();
	            Statement st = con.createStatement();

	            ResultSet rs = st.executeQuery("SELECT * FROM booking");

	            System.out.println("\n--- BOOKINGS ---");
	            while (rs.next()) {
	                System.out.println(rs.getInt(1) + " "
	                        + rs.getString(3) + " Days:"
	                        + rs.getInt(4) + " ₹"
	                        + rs.getDouble(5));
	            }

	        } catch (Exception e) {
	            System.out.println(e);
	        }
	    }

	    // DELETE BOOKING
	    public void cancelBooking(int id) {
	        try {
	            Connection con = DBConnection.getConnection();

	            PreparedStatement ps = con.prepareStatement(
	                "DELETE FROM booking WHERE booking_id=?");

	            ps.setInt(1, id);

	            int rows = ps.executeUpdate();

	            if (rows > 0)
	                System.out.println("Booking cancelled!");
	            else
	                System.out.println("Booking not found");

	        } catch (Exception e) {
	            System.out.println(e);
	        }
	    }
	}