package studentcoursemanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewStudents {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3307/student_course_db";
        String username = "root";
        String password = "root";

        String sql = "SELECT name, email, phone FROM students";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("----- Student Details -----");

            while (rs.next()) {

                System.out.println(
                        "Name: " + rs.getString("name")
                        + " | Email: " + rs.getString("email")
                        + " | Phone: " + rs.getString("phone")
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