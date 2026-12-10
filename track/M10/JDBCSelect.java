
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JDBCSelect {

    public static void main(String[] args) {

        Connection con = null;
        PreparedStatement ps = null;
        Scanner sc = new Scanner(System.in);
        ResultSet res = null;

        String dpath = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/kodnest";
        String user = "root";
        String pwd = "Lahari@123";
        String sql = "select * from student where sid = ?";

        try {
            Class.forName(dpath);
            con = DriverManager.getConnection(url, user, pwd);
            ps = con.prepareStatement(sql);

            System.out.println("Enter SID to fetch Data: ");
            int uid = sc.nextInt();
            ps.setInt(1, uid);
            res = ps.executeQuery();
            if (res.next()) {
                System.out.println(res.getInt(1) + " " + res.getString(2) + " " + res.getInt(3));
            } else {
                System.out.println("Invalid UID: " + uid);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
