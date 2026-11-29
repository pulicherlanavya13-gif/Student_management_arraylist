import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> studentList = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Student s = new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age"),
                    rs.getDouble("marks")
                );

                studentList.add(s);
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        return studentList;
    }

    public boolean insertStudent(Student s) {

        String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getAge());
            ps.setDouble(5, s.getMarks());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Insert Error: " + e.getMessage());
        }

        return false;
    }
    public boolean updateMarks(int id, double newMarks) {

        String sql = "UPDATE students SET marks = ? WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, newMarks);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }

        return false;
    }

    public boolean deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage());
        }

        return false;
    }
}
