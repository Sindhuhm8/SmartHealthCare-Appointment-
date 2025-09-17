import java.sql.Connection;
import java.sql.ResultSet;
import java.util.Scanner;

public class AppointmentService {
    private Connection conn;
    private Scanner sc;

    // ✅ Constructor
    public AppointmentService(Connection conn, Scanner sc) {
        this.conn = conn;
        this.sc = sc;
    }

    public void bookAppointment() {
        try {
            // Show patients
            System.out.println("\n--- Patients ---");
            var ps = conn.createStatement();
            var rs1 = ps.executeQuery("SELECT id, name FROM patients");
            while (rs1.next()) {
                System.out.println(rs1.getInt("id") + " - " + rs1.getString("name"));
            }

            // Show doctors
            System.out.println("\n--- Doctors ---");
            var rs2 = ps.executeQuery("SELECT id, name, specialization FROM doctors");
            while (rs2.next()) {
                System.out.println(rs2.getInt("id") + " - " + rs2.getString("name") +
                        " (" + rs2.getString("specialization") + ")");
            }

            // Now ask for IDs
            System.out.print("Enter Patient ID: ");
            int patientId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Doctor ID: ");
            int doctorId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            System.out.print("Enter Appointment Time (HH:MM:SS): ");
            String time = sc.nextLine();

            String sql = "INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time) VALUES (?, ?, ?, ?)";
            var pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, patientId);
            pstmt.setInt(2, doctorId);
            pstmt.setString(3, date);
            pstmt.setString(4, time);

            pstmt.executeUpdate();
            System.out.println("✅ Appointment booked successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ✅ NEW METHOD
    public void viewAppointments() {
        try {
            String sql = "SELECT a.id, p.name AS patient_name, d.name AS doctor_name, " +
                    "a.appointment_date, a.appointment_time " +
                    "FROM appointments a " +
                    "JOIN patients p ON a.patient_id = p.id " +
                    "JOIN doctors d ON a.doctor_id = d.id " +
                    "ORDER BY a.appointment_date, a.appointment_time";

            var stmt = conn.createStatement();
            var rs = stmt.executeQuery(sql);

            System.out.println("\n=== All Appointments ===");
            System.out.printf("%-5s %-15s %-15s %-12s %-8s%n",
                    "ID", "Patient", "Doctor", "Date", "Time");
            System.out.println("------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-5d %-15s %-15s %-12s %-8s%n",
                        rs.getInt("id"),
                        rs.getString("patient_name"),
                        rs.getString("doctor_name"),
                        rs.getDate("appointment_date"),
                        rs.getTime("appointment_time"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void cancelAppointment() {
        try {
            // Show existing appointments before deleting
            String listSql = "SELECT a.id, p.name AS patient_name, d.name AS doctor_name, " +
                    "a.appointment_date, a.appointment_time " +
                    "FROM appointments a " +
                    "JOIN patients p ON a.patient_id = p.id " +
                    "JOIN doctors d ON a.doctor_id = d.id";

            var stmt = conn.createStatement();
            var rs = stmt.executeQuery(listSql);

            System.out.println("\n=== Current Appointments ===");
            while (rs.next()) {
                System.out.printf("%d - %s with %s on %s at %s%n",
                        rs.getInt("id"),
                        rs.getString("patient_name"),
                        rs.getString("doctor_name"),
                        rs.getDate("appointment_date"),
                        rs.getTime("appointment_time"));
            }

            // Ask user which appointment to cancel
            System.out.print("Enter Appointment ID to cancel: ");
            int apptId = sc.nextInt();
            sc.nextLine();

            String deleteSql = "DELETE FROM appointments WHERE id = ?";
            var pstmt = conn.prepareStatement(deleteSql);
            pstmt.setInt(1, apptId);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Appointment cancelled successfully!");
            } else {
                System.out.println("❌ Appointment ID not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}