
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBC3 {

    public static void main(String[] args) {
        try {
            //step 1 - Driver Loading 
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded...");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/kodnest", "root", "Lahari@123");
            System.out.println("Connection Established...");

            Statement stmt = con.createStatement();

            String sql = "select * from student";
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println("Executed Query and Received Result..");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));

            }

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

}
