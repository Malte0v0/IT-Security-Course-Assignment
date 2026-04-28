import java.sql.SQLException;
import java.util.List;

public class UserManager {
    DatabaseManager databaseManager;
    private User loggedInUser = null;

    public UserManager() throws SQLException {
        this.databaseManager = new DatabaseManager();
    }

    public void createUser(String name, String password) {
        try {
            databaseManager.insertUser(name, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void login(String name, String password) {
        try {
            loggedInUser = databaseManager.getUser(name, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Note> getNotes() {
        try {
            return databaseManager.getNotes(loggedInUser);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void addNote(String content) {
        try {
            databaseManager.insertNote(loggedInUser, content);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteNote(int id) {
        try {
            databaseManager.deleteNote(loggedInUser, id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateNote(int id, String content) {
        try {
            databaseManager.updateNote(loggedInUser, id, content);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void changePassword(String currentPassword, String newPassword) {
        try {
            if (databaseManager.validatePassword(loggedInUser, currentPassword)) {
                databaseManager.setPassword(loggedInUser, newPassword);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void logOut() {
        loggedInUser = null;
    }
}
