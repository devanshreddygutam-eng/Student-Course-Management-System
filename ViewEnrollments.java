package studentcoursemanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewEnrollments {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3307/student_course_db";
        String username = "root";
        String password = "root";

        String sql = "SELECT s.name, c.course_name, e.enrollment_date "
                   + "FROM enrollments e "
                   + "JOIN students s ON e.student_id = s.student_id "
                   + "JOIN courses c ON e.course_id = c.course_id";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("----- Enrollment Details -----");

            while (rs.next()) {

                System.out.println(
                        "Student: " + rs.getString("name")
                        + " | Course: " + rs.getString("course_name")
                        + " | Date: " + rs.getDate("enrollment_date")
                );
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}