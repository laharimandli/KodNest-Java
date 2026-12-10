
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class JDBCUpdate {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Connection con = null;
        PreparedStatement ps = null;
        String dpath = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/kodnest? user = root & password = Lahari@123";
        String sql = "update employee set name = ? where empid = ?";

        try {
            Class.forName(dpath);
            con = DriverManager.getConnection(url);
            ps = con.prepareStatement(sql);
            System.out.println("Enter id and name to update: ");
            int id = sc.nextInt();
            String name = sc.next();
            ps.setInt(2, id);
            ps.setString(1, name);
            int nora = ps.executeUpdate();
            System.out.println(nora + " rows(s) Updated");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
                if (ps != null) {
                    ps.close();
                }
                if (sc != null) {
                    sc.close();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }

}
