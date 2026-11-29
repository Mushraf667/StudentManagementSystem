import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
    public static Connection getConnection() {
        String url = "jdbc:mysql://localhost:3306/Colg";
        String username = "root";
        String password = "root";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            return con;
        } catch (Exception e) {
            return null;
        }
    }
}
