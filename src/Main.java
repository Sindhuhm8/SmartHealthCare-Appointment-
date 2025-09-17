import java.sql.Connection;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if (conn == null) {
            System.out.println("❌ Failed to connect to database. Exiting...");
            return;
        }

        Scanner sc = new Scanner(System.in);

        // Create service objects (pass connection + scanner)
        PatientService patientService = new PatientService(conn, sc);
        DoctorService doctorService = new DoctorService(conn, sc);
        AppointmentService appointmentService = new AppointmentService(conn, sc);

        int choice;
        do {
            System.out.println("\n=== Smart Healthcare Appointment System ===");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Book Appointment");
            System.out.println("4. View Appointments");
            System.out.println("5. Cancel Appointment");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> patientService.addPatient();
                case 2 -> doctorService.addDoctor();
                case 3 -> appointmentService.bookAppointment();
                case 4 -> appointmentService.viewAppointments();
                case 5 -> appointmentService.cancelAppointment();
                case 6 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice. Try again!");
            }
        } while (choice != 5);

        sc.close();

    }
}
