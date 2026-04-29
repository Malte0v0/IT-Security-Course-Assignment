import java.sql.SQLException;

public class CreateUserException extends SQLException {
    public CreateUserException(SQLException errorMessage) {
        super(errorMessage);
    }
}
