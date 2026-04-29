import java.sql.SQLException;

public class ChangePasswordException extends SQLException {
    public ChangePasswordException(SQLException errorMessage) {
        super(errorMessage);
    }
}
