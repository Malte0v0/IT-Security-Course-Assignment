import javax.security.auth.login.LoginException;
import java.sql.SQLException;
import java.util.List;

public class UserManager {
    DatabaseManager databaseManager;
    private User loggedInUser = null;

    public UserManager() throws SQLException {
        this.databaseManager = new DatabaseManager();
    }

    public void createUser(String name, String password) throws CreateUserException {
        try {
            databaseManager.insertUser(name, password);
        } catch (SQLException e) {
            throw new CreateUserException(e);
        }
    }

    public void login(String name, String password) throws LoginException {
        try {
            loggedInUser = databaseManager.getUser(name, password);
        } catch (SQLException e) {
            throw new LoginException();
        }
    }

    public List<Note> getNotes() throws GetNoteException {
        try {
            return databaseManager.getNotes(loggedInUser);
        } catch (Exception e) {
            throw new GetNoteException(e);
        }
    }

    public void addNote(String content) throws AddNoteException {
        try {
            databaseManager.insertNote(loggedInUser, content);
        } catch (SQLException e) {
            throw new AddNoteException(e);
        }
    }

    public void deleteNote(int id) throws DeleteNoteException {
        try {
            databaseManager.deleteNote(loggedInUser, id);
        } catch (SQLException e) {
            throw new DeleteNoteException(e);
        }
    }

    public void updateNote(int id, String content) throws UpdateNoteException {
        try {
            databaseManager.updateNote(loggedInUser, id, content);
        } catch (SQLException e) {
            throw new UpdateNoteException(e);
        }
    }

    public void changePassword(String currentPassword, String newPassword) throws ChangePasswordException {
        try {
            if (databaseManager.validatePassword(loggedInUser, currentPassword)) {
                databaseManager.setPassword(loggedInUser, newPassword);
            }
        } catch (SQLException e) {
            throw new ChangePasswordException(e);
        }
    }

    public void logOut() {
        loggedInUser = null;
    }
}
