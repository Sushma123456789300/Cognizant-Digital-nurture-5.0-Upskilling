import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class StudentDAO {

    private static final String URL =
            "jdbc:mysql://localhost:3306/studentdb";

    private static final String USER = "root";

    private static final String PASSWORD = "******";

    public void insertStudent(Student student) {

        String sql =
                "INSERT INTO students(id, name, age) VALUES (?, ?, ?)";

        try {
            Connection con =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getAge());

            ps.executeUpdate();

            System.out.println("Student inserted successfully");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStudent(int id, String newName, int newAge) {

        String sql =
                "UPDATE students SET name = ?, age = ? WHERE id = ?";

        try {
            Connection con =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, newName);
            ps.setInt(2, newAge);
            ps.setInt(3, id);

            ps.executeUpdate();

            System.out.println("Student updated successfully");

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}