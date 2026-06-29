package dao;

import inputnilaimahasiswa.Course;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDao {

    private Connection connection;

    public CourseDao() {
        this.connection = DBConnection.getConnection();
    }

    // CREATE - Tambah matkul baru
    public int create(Course c) {
        String sql = "INSERT INTO courses (code, courseName, sks, semester) VALUES (?,?,?,?)";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, c.getCode());
            ps.setString(2, c.getCourseName());
            ps.setInt(3, c.getSKS());
            ps.setInt(4, c.getSemester());
            ps.executeUpdate();
            return 1;
        } catch (SQLException e) {
            System.out.println("Error create: " + e.getMessage());
            return 0;
        }
    }

    // READ - Ambil semua matkul
    public List<Course> getAll() {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM courses";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Course(
                    rs.getString("code"),
                    rs.getString("courseName"),
                    rs.getInt("sks"),
                    rs.getInt("semester")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error getAll: " + e.getMessage());
        }
        return list;
    }

    // READ - Pencarian matkul
    public List<Course> search(String keyword) {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM courses WHERE courseName LIKE ? OR code LIKE ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Course(
                    rs.getString("code"),
                    rs.getString("courseName"),
                    rs.getInt("sks"),
                    rs.getInt("semester")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error search: " + e.getMessage());
        }
        return list;
    }

    // READ - Pagination
    public List<Course> getPaged(int offset, int limit) {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT * FROM courses LIMIT ? OFFSET ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Course(
                    rs.getString("code"),
                    rs.getString("courseName"),
                    rs.getInt("sks"),
                    rs.getInt("semester")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error getPaged: " + e.getMessage());
        }
        return list;
    }

    // Hitung total data
    public int count() {
        String sql = "SELECT COUNT(*) FROM courses";
        try {
            ResultSet rs = connection.prepareStatement(sql).executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.out.println("Error count: " + e.getMessage());
        }
        return 0;
    }

    // DELETE - Hapus matkul
    public int delete(String code) {
        String sql = "DELETE FROM courses WHERE code=?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, code);
            ps.executeUpdate();
            return 1;
        } catch (SQLException e) {
            System.out.println("Error delete: " + e.getMessage());
            return 0;
        }
    }
}