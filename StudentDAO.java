package com.jdbc;

import java.sql.*;

public class StudentDAO {

    Connection con = DBConnection.getConnection();

    // INSERT
    public void insertStudent(Student student) {

        String sql = "INSERT INTO student(id, name, course, marks) VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setString(3, student.getCourse());
            ps.setInt(4, student.getMarks());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student inserted successfully!");
            }

            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SELECT
    public void viewStudents() {

        String sql = "SELECT * FROM student";

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("ID\tName\tCourse\tMarks");
            System.out.println("--------------------------------");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("id") + "\t" +
                    rs.getString("name") + "\t" +
                    rs.getString("course") + "\t" +
                    rs.getInt("marks")
                );
            }

            rs.close();
            st.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
 // UPDATE STUDENT MARKS
    public void updateStudent(int id, int marks) {

        String sql = "UPDATE student SET marks = ? WHERE id = ?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found!");
            }

            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
 // DELETE STUDENT
    public void deleteStudent(int id) {

        String sql = "DELETE FROM student WHERE id = ?";

        try {

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }

            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}