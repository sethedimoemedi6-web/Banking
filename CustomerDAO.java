import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Everything about the Customer table lives in this one class.
 * Each method: open a connection, send one SQL statement, bring back the answer.
 */
public class CustomerDAO {

    // Where the database is, and the login Java uses (created by login.sql)
    private static final String URL =
            "jdbc:sqlserver://localhost:1433;databaseName=NswazwiBank;encrypt=true;trustServerCertificate=true";
    private static final String USER = "bank_app";
    private static final String PASSWORD = "ChangeMe_123";

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /** INSERT - save a new customer. */
    public void insert(Customer c, String password) {
        String sql = "INSERT INTO Customer (type, name, address, email, phone_number, next_of_kin, password_hash) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getType());
            ps.setString(2, c.getName());
            ps.setString(3, c.getAddress());
            ps.setString(4, c.getEmail().trim().toLowerCase());
            ps.setString(5, c.getPhoneNumber());
            ps.setString(6, c.getNextOfKin());
            ps.setString(7, password);               // stored as typed for now (see note)
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not save customer: " + e.getMessage(), e);
        }
    }

    /** SELECT - is this email already taken? */
    public boolean emailExists(String email) {
        String sql = "SELECT 1 FROM Customer WHERE email = ?";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email.trim().toLowerCase());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not check email: " + e.getMessage(), e);
        }
    }

    /** SELECT - find one customer by email. Returns null if there is none. */
    public Customer findByEmail(String email) {
        String sql = "SELECT type, name, address, email, phone_number, next_of_kin FROM Customer WHERE email = ?";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email.trim().toLowerCase());
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                return new Customer(rs.getString("type"), rs.getString("name"), rs.getString("address"),
                        rs.getString("email"), rs.getString("phone_number"), rs.getString("next_of_kin"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not read customer: " + e.getMessage(), e);
        }
    }

    /** SELECT - the password stored for this email, or null if there is no such customer. */
    public String findPassword(String email) {
        String sql = "SELECT password_hash FROM Customer WHERE email = ?";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email.trim().toLowerCase());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getString("password_hash") : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not read customer: " + e.getMessage(), e);
        }
    }
}
