
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class JDBCInsert {

    public static void main(String[] args) {
        Connection con = null;
        PreparedStatement ps = null;
        Scanner sc = new Scanner(System.in);
        String dpath = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/kodnest";
        String user = "root";
        String pwd = "Lahari@123";
        String sql = "insert into employee values(?,?,?,?)";
        try {
            Class.forName(dpath);
            con = DriverManager.getConnection(url, user, pwd);
            ps = con.prepareStatement(sql);

            System.out.println("Enter id,name,gender,salary: ");
            int id = sc.nextInt();
            String name = sc.next();
            String gender = sc.next();
            int salary = sc.nextInt();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, gender);
            ps.setInt(4, salary);

            int no_of_rows_affected = ps.executeUpdate();
            System.out.println(no_of_rows_affected + " row(s) Inserted...");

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
