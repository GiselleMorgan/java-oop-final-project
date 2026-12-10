import java.sql.*;
import java.util.*;
//this stores users in a local sqlite file 
public class UserDB {
    private static final String URL = "jdbc:sqlite:pets.db";

    //creates user table if it doesn't exit

    public static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS users ("
                + "name TEXT PRIMARY KEY, "
                + "num_pets INTEGER NOT NULL, "
                + "strikes INTEGER NOT NULL)";
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Could not create table: " + e.getMessage());
        }
    }
    //inserts new user or updates them if the name alr exists

    public static void saveUser(User user) {
        String sql = "INSERT OR REPLACE INTO users (name, num_pets, strikes) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setInt(2, user.getNumberOfPets());
            ps.setInt(3, user.getStrikes());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Could not save user: " + e.getMessage());
        }
    }

// returns the user with this name, or null if not found
    public static User getUser(String name) {
        String sql = "SELECT name, num_pets, strikes FROM users WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getString("name"),
                                    rs.getInt("num_pets"),
                                    rs.getInt("strikes"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not load user: " + e.getMessage());
        }
        return null;
    }

    // returns every user in the database
    public static List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT name, num_pets, strikes FROM users";
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                users.add(new User(rs.getString("name"),
                                   rs.getInt("num_pets"),
                                   rs.getInt("strikes")));
            }
        } catch (SQLException e) {
            System.out.println("Could not list users: " + e.getMessage());
        }
        return users;
    }
}
