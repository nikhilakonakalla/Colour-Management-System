package simplecrud;

import java.sql.*;
import java.util.*;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/colourdb";
    private static final String USER = "root";
    private static final String PASS = "YOUR_PASSWORD";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load JDBC driver
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static List<Colour> getAllColours() {
        List<Colour> list = new ArrayList<>();
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM colours")) {
            while (rs.next()) {
                list.add(new Colour(rs.getInt("id"), rs.getString("name"), rs.getString("hex_code")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void addColour(Colour c) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO colours (name, hex_code) VALUES (?, ?)")) {
            ps.setString(1, c.getName());
            ps.setString(2, c.getHexCode());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Colour getColourById(int id) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM colours WHERE id=?")) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Colour(rs.getInt("id"), rs.getString("name"), rs.getString("hex_code"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void updateColour(Colour c) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("UPDATE colours SET name=?, hex_code=? WHERE id=?")) {
            ps.setString(1, c.getName());
            ps.setString(2, c.getHexCode());
            ps.setInt(3, c.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteColour(int id) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM colours WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
