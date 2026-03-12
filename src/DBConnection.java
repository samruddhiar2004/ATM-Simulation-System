import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/atm_project",
                    "root",
                    "compadmin4085"
            );

            System.out.println("Database Connected");

        } catch (Exception e) {

            e.printStackTrace();
        }

        return con;
    }
}