import java.sql.*;
import java.util.Scanner;

public class HospitalSystem {

    static final String URL = "jdbc:mysql://localhost:3306/hospital_db";
    static final String USER = "root";
    static final String PASS = "yourpassword";

    static Connection conn;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            conn = DriverManager.getConnection(URL, USER, PASS);

            System.out.println("=== Hospital Patient Record System ===");

            // Login
            System.out.print("Username: ");
            String username = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            if (!login(username, password)) {
                System.out.println("Invalid login!");
                return;
            }

            while (true) {
                System.out.println("\n1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. Update Patient");
                System.out.println("4. Exit");
                System.out.print("Choose: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        addPatient(sc);
                        break;
                    case 2:
                        viewPatients();
                        break;
                    case 3:
                        updatePatient(sc);
                        break;
                    case 4:
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔐 LOGIN METHOD
    static boolean login(String username, String password) throws SQLException {
        String query = "SELECT * FROM users WHERE username=? AND password=?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();
        return rs.next();
    }

    // ➕ ADD PATIENT
    static void addPatient(Scanner sc) throws SQLException {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Gender: ");
        String gender = sc.nextLine();

        System.out.print("Diagnosis: ");
        String diagnosis = sc.nextLine();

        System.out.print("Treatment: ");
        String treatment = sc.nextLine();

        String query = "INSERT INTO patients(name, age, gender, diagnosis, treatment) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, gender);
        ps.setString(4, diagnosis);
        ps.setString(5, treatment);

        ps.executeUpdate();
        System.out.println("Patient added successfully!");
    }

    // 📄 VIEW PATIENTS
    static void viewPatients() throws SQLException {
        String query = "SELECT * FROM patients";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        System.out.println("\n--- Patient Records ---");

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Age: " + rs.getInt("age"));
            System.out.println("Gender: " + rs.getString("gender"));
            System.out.println("Diagnosis: " + rs.getString("diagnosis"));
            System.out.println("Treatment: " + rs.getString("treatment"));
            System.out.println("------------------------");
        }
    }

    // ✏️ UPDATE PATIENT
    static void updatePatient(Scanner sc) throws SQLException {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("New Diagnosis: ");
        String diagnosis = sc.nextLine();

        System.out.print("New Treatment: ");
        String treatment = sc.nextLine();

        String query = "UPDATE patients SET diagnosis=?, treatment=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(query);

        ps.setString(1, diagnosis);
        ps.setString(2, treatment);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Updated successfully!");
        else
            System.out.println("Patient not found!");
    }
}
