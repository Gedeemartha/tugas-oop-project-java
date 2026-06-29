package dao;

import inputnilaimahasiswa.KRS;
import inputnilaimahasiswa.Lecturer;
import inputnilaimahasiswa.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NialaDao {

    private Connection connection;

    public NialaDao() {
        this.connection = DBConnection.getConnection();
    }

    // Simpan nilai ke database
    public int simpanNilai(Student student, KRS krs, String dosen) {
        String sql = "INSERT INTO nilai (nim, nama, matakuliah, sks, nilai, dosen) VALUES (?,?,?,?,?,?)";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, student.getNim());
            ps.setString(2, student.getName());
            ps.setString(3, krs.getCourse().getCourseName());
            ps.setInt(4, krs.getCourse().getSKS());
            ps.setString(5, krs.getGrade());
            ps.setString(6, dosen);
            ps.executeUpdate();
            return 1;
        } catch (SQLException e) {
            System.out.println("Error simpan: " + e.getMessage());
            return 0;
        }
    }

    // Ambil semua nilai
    public List<Object[]> getAllNilai() {
        List<Object[]> data = new ArrayList<>();
        String sql = "SELECT * FROM nilai";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Object[] row = {
                    rs.getString("nim"),
                    rs.getString("nama"),
                    rs.getString("matakuliah"),
                    rs.getInt("sks"),
                    rs.getString("nilai"),
                    rs.getString("dosen")
                };
                data.add(row);
            }
        } catch (SQLException e) {
            System.out.println("Error ambil data: " + e.getMessage());
        }
        return data;
    }
}