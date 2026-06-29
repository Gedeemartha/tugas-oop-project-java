package dao;

import inputnilaimahasiswa.Course;
import inputnilaimahasiswa.KRS;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KrsDao {

    private Connection connection;

    public KrsDao() {
        this.connection = DBConnection.getConnection();
    }

    // CREATE - Tambah KRS baru
    public int create(KRS krs) {
        String sql = "INSERT INTO krs (code, nim, score, grade) VALUES (?,?,?,?)";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, krs.getCourse().getCode());
            ps.setString(2, krs.getNim());
            ps.setDouble(3, krs.getScore());
            ps.setString(4, krs.getGrade());
            ps.executeUpdate();
            return 1;
        } catch (SQLException e) {
            System.out.println("Error create KRS: " + e.getMessage());
            return 0;
        }
    }

    // READ - Ambil semua KRS
    public List<Object[]> getAll() {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT * FROM krs";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("code"),
                    rs.getString("nim"),
                    rs.getDouble("score"),
                    rs.getString("grade")
                };
                list.add(row);
            }
        } catch (SQLException e) {
            System.out.println("Error getAll KRS: " + e.getMessage());
        }
        return list;
    }

    // READ - Pencarian KRS
    public List<Object[]> search(String keyword) {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT * FROM krs WHERE nim LIKE ? OR code LIKE ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("code"),
                    rs.getString("nim"),
                    rs.getDouble("score"),
                    rs.getString("grade")
                };
                list.add(row);
            }
        } catch (SQLException e) {
            System.out.println("Error search KRS: " + e.getMessage());
        }
        return list;
    }

    // READ - Pagination
    public List<Object[]> getPaged(int offset, int limit) {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT * FROM krs LIMIT ? OFFSET ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("id"),
                    rs.getString("code"),
                    rs.getString("nim"),
                    rs.getDouble("score"),
                    rs.getString("grade")
                };
                list.add(row);
            }
        } catch (SQLException e) {
            System.out.println("Error getPaged KRS: " + e.getMessage());
        }
        return list;
    }

    // Hitung total data
    public int count() {
        String sql = "SELECT COUNT(*) FROM krs";
        try {
            ResultSet rs = connection.prepareStatement(sql).executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.out.println("Error count: " + e.getMessage());
        }
        return 0;
    }

    // DELETE - Hapus KRS
    public int delete(int id) {
        String sql = "DELETE FROM krs WHERE id=?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return 1;
        } catch (SQLException e) {
            System.out.println("Error delete KRS: " + e.getMessage());
            return 0;
        }
    }
}