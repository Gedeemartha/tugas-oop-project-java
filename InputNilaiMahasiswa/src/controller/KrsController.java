package controller;

import dao.KrsDao;
import inputnilaimahasiswa.Course;
import inputnilaimahasiswa.KRS;
import java.util.List;

public class KrsController {

    private KrsDao dao;

    public KrsController() {
        this.dao = new KrsDao();
    }

    // LOGIC: Hitung grade otomatis dari nilai
    private String hitungGrade(double score) {
        if (score >= 85) return "A";
        else if (score >= 75) return "B";
        else if (score >= 60) return "C";
        else return "D";
    }

    // LOGIC: Validasi dan simpan KRS
    public String tambahKRS(Course course, String nim, String scoreStr) {
        // Logic 1: Cek field kosong
        if (course == null || nim.isEmpty() || scoreStr.isEmpty()) {
            return "GAGAL: Semua field wajib diisi!";
        }
        // Logic 2: Score harus angka
        double score;
        try {
            score = Double.parseDouble(scoreStr);
        } catch (NumberFormatException e) {
            return "GAGAL: Nilai harus berupa angka!";
        }
        // Logic 3: Validasi range nilai 0-100
        if (score < 0 || score > 100) {
            return "GAGAL: Nilai harus antara 0-100!";
        }

        // Grade dihitung otomatis oleh controller
        String grade = hitungGrade(score);

        KRS krs = new KRS(course, score);
        krs.setNim(nim);

        int result = dao.create(krs);
        return result == 1 ? "KRS berhasil disimpan! Grade: " + grade
                           : "GAGAL: Terjadi kesalahan!";
    }

    // Ambil semua KRS
    public List<Object[]> semuaKRS() {
        return dao.getAll();
    }

    // Cari KRS
    public List<Object[]> cariKRS(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            return dao.getAll();
        }
        return dao.search(keyword);
    }

    // Ambil KRS per halaman (pagination)
    public List<Object[]> krsPerHalaman(int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        return dao.getPaged(offset, pageSize);
    }

    // Hitung total halaman
    public int totalHalaman(int pageSize) {
        int total = dao.count();
        return (int) Math.ceil((double) total / pageSize);
    }

    // Hapus KRS
    public String hapusKRS(int id) {
        int result = dao.delete(id);
        return result == 1 ? "KRS berhasil dihapus!" : "GAGAL: Data tidak ditemukan!";
    }
}