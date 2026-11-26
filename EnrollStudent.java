package studentcoursemanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class EnrollStudent {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3307/student_course_db";
        String username = "root";
        String password = "root";

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student ID: ");
        int studentId = sc.nextInt();

        System.out.print("Enter course ID: ");
        int courseId = sc.nextInt();

        String sql = "INSERT INTO enrollments "
                   + "(student_id, course_id, enrollment_date) "
                   + "VALUES (?, ?, CURDATE())";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student enrolled successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Enrollment failed!");
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}