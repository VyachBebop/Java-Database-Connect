package StudentApp;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {



    public boolean addStudent(Student s) {
        String sql = "INSERT INTO Students (Id, Name, Surname, Age, Phone, Email) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setString(3, s.getSurname());
            ps.setInt(4, s.getAge());
            ps.setString(5, s.getPhone());
            ps.setString(6, s.getEmail());

            int rows = ps.executeUpdate(); // выполняем INSERT
            return rows == 1;

        } catch (SQLException e) {
            System.out.println("Ошибка при добавлении студента");
            return false;
        }
    }


    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM Students"; // SQL-запрос

        try (Connection conn = DBUtil.getConnection(); // подключение
             Statement stmt = conn.createStatement(); // объект для выполнения запроса
             ResultSet rs = stmt.executeQuery(sql)) { // выполняем SELECT

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("Id"),
                        rs.getString("Name"),
                        rs.getString("Surname"),
                        rs.getInt("Age"),
                        rs.getString("Phone"),
                        rs.getString("Email")
                );
                students.add(s);
            }
        } catch (Exception e) {
            System.out.println("Ошибка при чтении данных");
        }

        return students;
    }


    public boolean updateStudent(Student s) {
        String sql = "UPDATE Students SET Name=?, Surname=?, Age=?, Phone=?, Email=? WHERE Id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getSurname());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getPhone());
            ps.setString(5, s.getEmail());
            ps.setInt(6, s.getId());

            int rows = ps.executeUpdate();
            return rows == 1; // true, если 1 строка обновлена

        } catch (Exception e) {
            System.out.println("Ошибка при обновлении студента");
            return false;
        }
    }

    public boolean deleteById(int id) {
        String sql = "DELETE FROM Students WHERE Id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows == 1; // true, если 1 запись удалена

        } catch (SQLException e) {
            System.out.println("Ошибка при удалении студента");
            return false;
        }
    }


    public Student getStudentById(int id) {
        String sql = "SELECT * FROM Students WHERE Id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Student(
                        rs.getInt("Id"),
                        rs.getString("Name"),
                        rs.getString("Surname"),
                        rs.getInt("Age"),
                        rs.getString("Phone"),
                        rs.getString("Email")
                );
            }
        } catch (SQLException e) {
            System.out.println("Ошибка при поиске по ID");
        }
        return null;
    }

    public List<Student> searchByNameOrSurname(String keyword) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM Students WHERE Name LIKE ? OR Surname LIKE ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("Id"),
                        rs.getString("Name"),
                        rs.getString("Surname"),
                        rs.getInt("Age"),
                        rs.getString("Phone"),
                        rs.getString("Email")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Ошибка при поиске по имени/фамилии");
        }
        return list;
    }

    public Student searchByEmail(String email) {
        String sql = "SELECT * FROM Students WHERE Email = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Student(
                        rs.getInt("Id"),
                        rs.getString("Name"),
                        rs.getString("Surname"),
                        rs.getInt("Age"),
                        rs.getString("Phone"),
                        rs.getString("Email")
                );
            }
        } catch (SQLException e) {
            System.out.println("Ошибка при поиске по email");
        }
        return null;
    }

    public List<Student> filterByAge(int minAge, int maxAge) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM Students WHERE Age BETWEEN ? AND ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, minAge);
            ps.setInt(2, maxAge);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("Id"),
                        rs.getString("Name"),
                        rs.getString("Surname"),
                        rs.getInt("Age"),
                        rs.getString("Phone"),
                        rs.getString("Email")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Ошибка при фильтрации по возрасту");
        }
        return list;
    }


}

