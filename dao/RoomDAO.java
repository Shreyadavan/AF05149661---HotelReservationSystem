package dao;
import java.sql.*;
import db.DBConnection;
public class RoomDAO {
	public void addRoom(String type, double price, boolean available) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO room(room_type, price, available) VALUES (?, ?, ?)");

            ps.setString(1, type);
            ps.setDouble(2, price);
            ps.setBoolean(3, available);

            ps.executeUpdate();
            System.out.println("Room added!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // READ
    public void viewRooms() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM room");

            System.out.println("\n--- ROOMS ---");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " "
                        + rs.getString(2) + " ₹"
                        + rs.getDouble(3) + " Available:"
                        + rs.getBoolean(4));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // UPDATE
    public void updateRoom(int id, double price) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE room SET price=? WHERE room_id=?");

            ps.setDouble(1, price);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Room updated!");
            else
                System.out.println("Room not found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DELETE
    public void deleteRoom(int id) {
        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM room WHERE room_id=?");

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Room deleted!");
            else
                System.out.println("Room not found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

}
