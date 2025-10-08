import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MoviesDataProvider {

    public MoviesDataProvider() {
        String connectionStr = "jdbc:sqlite:db/sqlite3/movies.db";
        try {
            Connection conn = DriverManager.getConnection(connectionStr);
            System.out.println("Successfully connected");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}


