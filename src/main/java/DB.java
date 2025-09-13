import java.sql.Connection;
import java.sql.DriverManager;

public class DB {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection("jdbc:mariadb://localhost:3306/projektschulverwaltung", "root", "");
        } catch (Exception e) {
            return null;
        }
    }

}
