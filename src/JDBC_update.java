import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class JDBC_update {
    public static void main(String[] args) {
        try (Connection con = DBConn.getConn();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter empid to update: ");
            int empid = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter new empname: ");
            String empname = sc.nextLine();

            System.out.print("Enter new department: ");
            String dept = sc.nextLine();

            System.out.print("Enter new salary: ");
            double sal = sc.nextDouble();

            String sql = "UPDATE emp1 SET name = ?, department = ?, salary = ? WHERE id = ?";
            try (PreparedStatement pstmt = con.prepareStatement(sql)) {
                pstmt.setString(1, empname);
                pstmt.setString(2, dept);
                pstmt.setDouble(3, sal);
                pstmt.setInt(4, empid);

                int rowsUpdated = pstmt.executeUpdate();
                if (rowsUpdated > 0) {
                    System.out.println("✅ Record updated successfully.");
                } else {
                    System.out.println("❌ No record found with empid: " + empid);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
