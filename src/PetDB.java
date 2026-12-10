import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores Pets in the same SQLite file as the users (pets.db).
 * Every pet row has: owner, type (Dog, Cat...), name, hunger, energy,
 * and "extra" = the subclass-specific fields joined with "|".
 */
public class PetDB {
    private static final String URL = "jdbc:sqlite:pets.db";

    public static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS pets ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "owner TEXT NOT NULL, "
                + "type TEXT NOT NULL, "
                + "name TEXT NOT NULL, "
                + "hunger INTEGER NOT NULL, "
                + "energy INTEGER NOT NULL, "
                + "extra TEXT)";
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Could not create pets table: " + e.getMessage());
        }
    }

    // Replaces all of this user's saved pets with their current pets
    public static void savePets(User user) {
        deletePets(user.getName());
        String sql = "INSERT INTO pets (owner, type, name, hunger, energy, extra) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Pet pet : user.getPets()) {
                ps.setString(1, user.getName());
                ps.setString(2, pet.getType());
                ps.setString(3, pet.getName());
                ps.setInt(4, pet.getHunger());
                ps.setInt(5, pet.getEnergy());
                ps.setString(6, pet.getExtra());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("Could not save pets: " + e.getMessage());
        }
    }

    // Loads all pets belonging to this owner
    public static List<Pet> getPets(String owner) {
        List<Pet> pets = new ArrayList<>();
        String sql = "SELECT type, name, hunger, energy, extra FROM pets WHERE owner = ?";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, owner);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pet pet = buildPet(rs.getString("type"),
                                       rs.getString("name"),
                                       rs.getString("extra"));
                    if (pet != null) {
                        pet.setStats(rs.getInt("hunger"), rs.getInt("energy"));
                        pets.add(pet);
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not load pets: " + e.getMessage());
        }
        return pets;
    }

    // Removes all of a user's pets (also use this when a user gets kicked out)
    public static void deletePets(String owner) {
        String sql = "DELETE FROM pets WHERE owner = ?";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, owner);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Could not delete pets: " + e.getMessage());
        }
    }

    // Turns a saved row back into the right subclass.
    // The "extra" values are in the same order as each constructor's arguments.
    private static Pet buildPet(String type, String name, String extra) {
        String[] p = extra.split("\\|", -1);
        switch (type) {
            case "Dog":
                return new Dog(name, p[0], Boolean.parseBoolean(p[1]));
            case "Cat":
                return new Cat(name, p[0], Boolean.parseBoolean(p[1]));
            case "Bird":
                return new Bird(name, Double.parseDouble(p[0]), Boolean.parseBoolean(p[1]),
                                Boolean.parseBoolean(p[2]), p[3]);
            case "Bunny":
                return new Bunny(name, Double.parseDouble(p[0]), Boolean.parseBoolean(p[1]),
                                 Double.parseDouble(p[2]));
            case "Fish":
                return new Fish(name, p[0], Integer.parseInt(p[1]), Double.parseDouble(p[2]));
            default:
                return null;
        }
    }
}
