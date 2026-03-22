/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentinformationsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Acer
 */
public class StudentDAO {
    
    public void addStudent(Student student) {
    String sql = "INSERT INTO students (first_name, last_name, age, email) VALUES (?, ?, ?, ?)";
    try (Connection conn = DBConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, student.getFirstName());
        stmt.setString(2, student.getLastName());
        stmt.setInt(3, student.getAge());
        stmt.setString(4, student.getEmail());
        stmt.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    
    public List<Student> getAllStudents() {
    List<Student> students = new ArrayList<>();
    String sql = "SELECT * FROM students";
    try (Connection conn = DBConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {
        while (rs.next()) {
            
            int id = rs.getInt("student_id");
            String fName = rs.getString("first_name");
            String lName = rs.getString("last_name");
            int age = rs.getInt("age");
            String email = rs.getString("email");
            Student student = new Student(id, fName, lName, age, email);
            students.add(student);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return students;
}

    public void updateStudent(Student student) {
        String sql="UPDATE students SET first_name = ?, last_name = ?, age = ?, email = ? WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql) ) {
            
             stmt.setString(1,student.getFirstName());
             stmt.setString(2, student.getLastName());
             stmt.setInt(3, student.getAge());
             stmt.setString(4,student.getEmail());
             stmt.setInt(5, student.getID());
            int affectedrows = stmt.executeUpdate();
            
            if(affectedrows>0) {
                JOptionPane.showMessageDialog(null, "Student updated!");
            } else {
                JOptionPane.showMessageDialog(null, "Could not update student.");
            }
      } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void deleteStudent(int studentId) {
        String sql ="DELETE FROM students WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql) ) {
            stmt.setInt(1,studentId);
            int affectedrows=stmt.executeUpdate();
            
            if(affectedrows>0) {
                JOptionPane.showMessageDialog(null, "Student deleted!");
            } else {
                JOptionPane.showMessageDialog(null, "Could not delete student.");
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

}
