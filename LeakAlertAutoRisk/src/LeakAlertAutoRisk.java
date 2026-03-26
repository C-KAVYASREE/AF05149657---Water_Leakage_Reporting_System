import java.sql.*;
import java.util.Scanner;

public class LeakAlertAutoRisk {

    // ✅ Class-level static variables
    static final String URL = "jdbc:mysql://localhost:3306/leakalertdb";
    static final String USER = "root";    // change if needed
    static final String PASS = "kavya";   // change if needed

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("💧 LeakAlert Auto-Risk System Started!");

            int choice;
            do {
                System.out.println("\n==== MENU ====");
                System.out.println("1. Report Leakage");
                System.out.println("2. View Reports");
                System.out.println("3. Analyze Auto-Risk");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                switch (choice) {
                    case 1: reportLeak(); break;
                    case 2: viewReports(); break;
                    case 3: autoRiskAnalysis(); break;
                    case 4: System.out.println("Exiting..."); break;
                    default: System.out.println("Invalid choice!");
                }

            } while (choice != 4);

            con.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e);
        }
    }

    // 🔹 Report a new leakage
    static void reportLeak() {
        try {
            System.out.print("Location: ");
            String location = sc.nextLine();

            System.out.print("Leak Type (Pipe Burst/Dripping/Underground): ");
            String type = sc.nextLine();

            System.out.print("Severity (1-5): ");
            int severity = sc.nextInt();
            sc.nextLine();

            System.out.print("Reported By: ");
            String reporter = sc.nextLine();

            System.out.print("Traffic Density (Low/Medium/High): ");
            String traffic = sc.nextLine();

            String sql = "INSERT INTO leak_reports(location, leak_type, severity, reported_by, traffic_density) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, location);
            ps.setString(2, type);
            ps.setInt(3, severity);
            ps.setString(4, reporter);
            ps.setString(5, traffic);

            ps.executeUpdate();
            System.out.println("✅ Leakage Reported Successfully!");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e);
        }
    }

    // 🔹 View all reports
    static void viewReports() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM leak_reports");

            System.out.println("\nID | Location | Type | Severity | Reporter | Traffic | Status");
            System.out.println("---------------------------------------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("location") + " | " +
                        rs.getString("leak_type") + " | " +
                        rs.getInt("severity") + " | " +
                        rs.getString("reported_by") + " | " +
                        rs.getString("traffic_density") + " | " +
                        rs.getString("status")
                );
            }

        } catch (Exception e) {
            System.out.println("❌ Error: " + e);
        }
    }

    // 🔹 Auto-Risk Classification
    static void autoRiskAnalysis() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM leak_reports");

            System.out.println("\nLocation | Type | Severity | Traffic | Risk Score | Risk Level");
            System.out.println("----------------------------------------------------------------");

            while (rs.next()) {
                int severity = rs.getInt("severity");
                String type = rs.getString("leak_type");
                String traffic = rs.getString("traffic_density");

                // Base risk score = severity * 2
                int riskScore = severity * 2;

                // Add type weight
                if (type.equalsIgnoreCase("Pipe Burst")) riskScore += 3;
                else if (type.equalsIgnoreCase("Underground")) riskScore += 2;
                else riskScore += 1; // Dripping minor

                // Add traffic weight
                if (traffic.equalsIgnoreCase("High")) riskScore += 2;
                else if (traffic.equalsIgnoreCase("Medium")) riskScore += 1;

                // Determine Risk Level
                String riskLevel = riskScore >= 10 ? "HIGH ⚠️" :
                        (riskScore >= 5 ? "MEDIUM ⚠️" : "LOW ✅");

                System.out.println(
                        rs.getString("location") + " | " +
                        type + " | " +
                        severity + " | " +
                        traffic + " | " +
                        riskScore + " | " +
                        riskLevel
                );
            }

        } catch (Exception e) {
            System.out.println("❌ Error: " + e);
        }
    }
}