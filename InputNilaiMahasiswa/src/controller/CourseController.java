package controller;

import dao.CourseDao;
import inputnilaimahasiswa.Course;
import java.util.List;

public class CourseController {

    private CourseDao dao;

    public CourseController() {
        this.dao = new CourseDao();
    }

    // LOGIC: Validasi input sebelum simpan
    public String tambahMatkul(String code, String name, String sksStr, String semStr) {
        // Logic 1: Cek field kosong
        if (code.isEmpty() || name.isEmpty() || sksStr.isEmpty() || semStr.isEmpty()) {
            return "GAGAL: Semua field wajib diisi!";
        }
        // Logic 2: SKS dan Semester harus angka
        int sks, semester;
        try {
            sks = Integer.parseInt(sksStr);
            semester = Integer.parseInt(semStr);
        } catch (NumberFormatException e) {
            return "GAGAL: SKS dan Semester harus berupa angka!";
        }
        // Logic 3: Validasi range SKS dan Semester
        if (sks < 1 || sks > 6) {
            return "GAGAL: SKS harus antara 1-6!";
        }
        if (semester < 1 || semester > 8) {
            return "GAGAL: Semester harus antara 1-8!";
        }

        Course c = new Course(code, name, sks, semester);
        int result = dao.create(c);
        return result == 1 ? "Matakuliah berhasil ditambahkan!" : "GAGAL: Terjadi kesalahan!";
    }

    // Ambil semua matkul
    public List<Course> semuaMatkul() {
        return dao.getAll();
    }

    // Cari matkul
    public List<Course> cariMatkul(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            return dao.getAll();
        }
        return dao.search(keyword);
    }

    // Ambil matkul per halaman (pagination)
    public List<Course> matkulPerHalaman(int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        return dao.getPaged(offset, pageSize);
    }

    // Hitung total halaman
    public int totalHalaman(int pageSize) {
        int total = dao.count();
        return (int) Math.ceil((double) total / pageSize);
    }

    // Hapus matkul
    public String hapusMatkul(String code) {
        if (code == null || code.isEmpty()) {
            return "GAGAL: Kode tidak valid!";
        }
        int result = dao.delete(code);
        return result == 1 ? "Matakuliah berhasil dihapus!" : "GAGAL: Data tidak ditemukan!";
    }
}