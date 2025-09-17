
import java.sql.Connection;
import java.util.Scanner;

public class PatientService {
    private Connection conn;
    private Scanner sc;

    // ✅ Add constructor
    public PatientService(Connection conn, Scanner sc) {
        this.conn = conn;
        this.sc = sc;
    }

    public void addPatient() {
        try {
            System.out.print("Enter patient name: ");
            String name = sc.next();
            System.out.print("Enter patient age: ");
            int age = sc.nextInt();
            System.out.print("Enter patient gender: ");
            String gender = sc.next();
            System.out.print("Enter patient phone: ");
            String phone = sc.next();

            String sql = "INSERT INTO patients(name, age, gender, phone) VALUES (?, ?, ?, ?)";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setString(3, gender);
            pstmt.setString(4, phone);
            pstmt.executeUpdate();

            System.out.println("✅ Patient added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}