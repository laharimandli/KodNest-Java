
import java.sql.Connection;
import java.sql.DriverManager;

public class JDBC2 {

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded...");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/kodnest", "root", "Lahari@123");
            System.out.println("Connection Established...");

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

}
