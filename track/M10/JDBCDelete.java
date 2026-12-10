
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class JDBCDelete {

    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement ps = null;
        Scanner sc = new Scanner(System.in);
        String dpath = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/kodnest?user = root & password = Lahari@123";
        String sql = "delete from employee where empid = ?";
        try {
            Class.forName(dpath);
            con = DriverManager.getConnection(url);
            ps = con.prepareStatement(sql);
            System.out.println("Enter id to Delete: ");
            int id = sc.nextInt();
            ps.setInt(1, id);
            int no_of_rows_affected = ps.executeUpdate();
            System.out.println(no_of_rows_affected + " row(s) Deleted");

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
