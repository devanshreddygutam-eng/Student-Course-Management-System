/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentcoursemanagement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentCourseManagement {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3307/student_course_db";
        String username = "root";
        String password = "root";

        String sql = "INSERT INTO students (name, email, phone) VALUES (?, ?, ?)";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "sathwik");
            ps.setString(2, "sathwik@example.com");
            ps.setString(3, "98");

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student inserted successfully!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Insert failed!");
            System.out.println("Error: " + e.getMessage());
        }
    }
}