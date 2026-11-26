package studentcoursemanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewCourses {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3307/student_course_db";
        String username = "root";
        String password = "root";

        String sql = "SELECT course_id, course_name, duration FROM courses";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("----- Course Details -----");

            while (rs.next()) {

                System.out.println(
                        "Course ID: " + rs.getInt("course_id")
                        + " | Course Name: " + rs.getString("course_name")
                        + " | Duration: " + rs.getString("duration")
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