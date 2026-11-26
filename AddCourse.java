package studentcoursemanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddCourse {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3307/student_course_db";
        String username = "root";
        String password = "root";

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter course name: ");
        String courseName = sc.nextLine();

        System.out.print("Enter course duration: ");
        String duration = sc.nextLine();

        String sql = "INSERT INTO courses (course_name, duration) VALUES (?, ?)";

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, courseName);
            ps.setString(2, duration);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Course added successfully!");
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println("Course insertion failed!");
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}