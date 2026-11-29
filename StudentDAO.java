
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class StudentDAO {
    public void insertStudent(Student s) {
        String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, s.getstudentid());
            ps.setString(2, s.getstudentName());
            ps.setInt(3, s.getage());
            ps.setString(4, s.getdepartment());
            ps.setString(5, s.getemail());
            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("Student inserted successfully!");
            }
        } catch (Exception e) {
        }
    }
    public void displayStudents() {
        String query = "SELECT * FROM students";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println("Student ID:"+rs.getInt("studentId"));
                System.out.println("Name:"+rs.getString("studentName"));
                System.out.println("Age: "+rs.getInt("age"));
                System.out.println("Department:"+rs.getString("department"));
                System.out.println("Email:"+rs.getString("email"));
            }
        } catch (Exception e) {
        }
    }
}