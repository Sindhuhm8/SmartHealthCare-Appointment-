
import java.sql.Connection;
import java.util.Scanner;

public class DoctorService {
    private Connection conn;
    private Scanner sc;

    // ✅ Add constructor
    public DoctorService(Connection conn, Scanner sc) {
        this.conn = conn;
        this.sc = sc;
    }

    public void addDoctor() {
        try {
            System.out.print("Enter doctor name: ");
            String name = sc.next();
            System.out.print("Enter specialization: ");
            String specialization = sc.next();

            String sql = "INSERT INTO doctors(name, specialization) VALUES (?, ?)";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, specialization);
            pstmt.executeUpdate();

            System.out.println("✅ Doctor added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}