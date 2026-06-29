package dao;

import inputnilaimahasiswa.Lecturer;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LecturerDao {

    private Connection connection;

    public LecturerDao() {
        this.connection = DBConnection.getConnection();
    }

    // CREATE - Tambah dosen baru
    public int create(Lecturer l) {
        String sql = "INSERT INTO lectures (idCard, name, nidn, expertise) VALUES (?,?,?,?)";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, l.getIdCard());
            ps.setString(2, l.getName());
            ps.setString(3, l.getNidn());
            ps.setString(4, l.getExpertise());
            ps.executeUpdate();
            return 1;
        } catch (SQLException e) {
            System.out.println("Error create: " + e.getMessage());
            return 0;
        }
    }

    // READ - Ambil semua dosen
    public List<Lecturer> getAll() {
        List<Lecturer> list = new ArrayList<>();
        String sql = "SELECT * FROM lectures";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Lecturer(
                    rs.getString("idCard"),
                    rs.getString("name"),
                    rs.getString("nidn"),
                    rs.getString("expertise")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error getAll: " + e.getMessage());
        }
        return list;
    }

    // READ - Pencarian dosen
    public List<Lecturer> search(String keyword) {
        List<Lecturer> list = new ArrayList<>();
        String sql = "SELECT * FROM lectures WHERE name LIKE ? OR nidn LIKE ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Lecturer(
                    rs.getString("idCard"),
                    rs.getString("name"),
                    rs.getString("nidn"),
                    rs.getString("expertise")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error search: " + e.getMessage());
        }
        return list;
    }

    // READ - Pagination
    public List<Lecturer> getPaged(int offset, int limit) {
        List<Lecturer> list = new ArrayList<>();
        String sql = "SELECT * FROM lectures LIMIT ? OFFSET ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Lecturer(
                    rs.getString("idCard"),
                    rs.getString("name"),
                    rs.getString("nidn"),
                    rs.getString("expertise")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error getPaged: " + e.getMessage());
        }
        return list;
    }

    // Hitung total data
    public int count() {
        String sql = "SELECT COUNT(*) FROM lectures";
        try {
            ResultSet rs = connection.prepareStatement(sql).executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.out.println("Error count: " + e.getMessage());
        }
        return 0;
    }

    // DELETE - Hapus dosen
    public int delete(String nidn) {
        String sql = "DELETE FROM lectures WHERE nidn=?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, nidn);
            ps.executeUpdate();
            return 1;
        } catch (SQLException e) {
            System.out.println("Error delete: " + e.getMessage());
            return 0;
        }
    }
}