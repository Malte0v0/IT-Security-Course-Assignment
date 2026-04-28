import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    Connection conn;
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public DatabaseManager() throws SQLException {
        conn = DriverManager.getConnection("jdbc:sqlite:database.db");
    }

    public void insertUser(String name, String password) throws SQLException {
        String hashedPassword = encoder.encode(password);

        PreparedStatement ps = conn.prepareStatement("INSERT INTO users(name, password) VALUES (?, ?)");
        ps.setString(1, name);
        ps.setString(2, hashedPassword);
        ps.executeUpdate();
    }

    public void insertNote(User user, String content) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("INSERT INTO notes(owner_id, content) VALUES (?, ?)");
        ps.setInt(1, user.getId());
        ps.setString(2, content);
        ps.executeUpdate();
    }

    private boolean nonUserOwnedNote(User user, int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM notes WHERE id = ?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        return !(rs.next() && rs.getInt("owner_id") == user.getId());
    }

    public void deleteNote(User user, int id) throws SQLException {
        if (!user.isAdmin() && nonUserOwnedNote(user, id)) {
            throw new SQLException(id + " is not owned by this user");
        }

        PreparedStatement ps = conn.prepareStatement("DELETE FROM notes WHERE id = ?");
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    public void updateNote(User user, int id, String newContent) throws SQLException {
        if (nonUserOwnedNote(user, id)) {
            throw new SQLException(id + " is not owned by this user");
        }

        PreparedStatement ps = conn.prepareStatement("UPDATE notes SET content = ? WHERE id = ?");
        ps.setString(1, newContent);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    public List<Note> getNotes(User user) throws Exception {
        PreparedStatement ps;

        if (user.isAdmin()) {
            ps = conn.prepareStatement("SELECT * FROM notes");
        } else {
            ps = conn.prepareStatement("SELECT * FROM notes WHERE owner_id = ?");
            ps.setInt(1, user.getId());
        }

        ResultSet rs = ps.executeQuery();

        List<Note> notes = new ArrayList<>();

        while (rs.next()) {
            notes.add(new Note(rs.getInt("id"), rs.getInt("owner_id"), rs.getString("content")));
        }

        return notes;
    }

    public User getUser(String name, String password) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM users WHERE name = ?");
        ps.setString(1, name);
        ResultSet rs = ps.executeQuery();

        if (rs.next() && encoder.matches(password, rs.getString("password"))) {
            int id = rs.getInt("id");

            return new User(id, rs.getString("name"), isAdmin(id));
        }

        throw new SQLException("User not found");
    }

    public void setPassword(User user, String password) throws SQLException {
        String hashedPassword = encoder.encode(password);

        PreparedStatement ps = conn.prepareStatement("UPDATE users SET password = ? WHERE id = ?");
        ps.setString(1, hashedPassword);
        ps.setInt(2, user.getId());
        ps.executeUpdate();
    }

    public boolean validatePassword(User user, String password) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("SELECT password FROM users WHERE id = ?");
        ps.setInt(1, user.getId());
        ResultSet rs = ps.executeQuery();

        return (rs.next() && encoder.matches(password, rs.getString("password")));
    }

    private boolean isAdmin(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("SELECT is_admin FROM users WHERE id = ?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getBoolean("is_admin");
        }
        return false;
    }
}
