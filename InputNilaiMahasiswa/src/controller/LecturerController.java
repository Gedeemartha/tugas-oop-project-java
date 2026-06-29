package controller;

import dao.LecturerDao;
import inputnilaimahasiswa.Lecturer;
import java.util.List;

public class LecturerController {

    private LecturerDao dao;

    public LecturerController() {
        this.dao = new LecturerDao();
    }

    // LOGIC: Validasi input sebelum simpan
    public String tambahDosen(String idCard, String name, String nidn, String expertise) {
        // Logic 1: Cek field kosong
        if (idCard.isEmpty() || name.isEmpty() || nidn.isEmpty() || expertise.isEmpty()) {
            return "GAGAL: Semua field wajib diisi!";
        }
        // Logic 2: NIDN harus angka
        if (!nidn.matches("\\d+")) {
            return "GAGAL: NIDN harus berupa angka!";
        }
        Lecturer l = new Lecturer(idCard, name, nidn, expertise);
        int result = dao.create(l);
        return result == 1 ? "Dosen berhasil ditambahkan!" : "GAGAL: Terjadi kesalahan!";
    }

    // Ambil semua dosen
    public List<Lecturer> semuaDosen() {
        return dao.getAll();
    }

    // Cari dosen
    public List<Lecturer> cariDosen(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            return dao.getAll();
        }
        return dao.search(keyword);
    }

    // Ambil dosen per halaman (pagination)
    public List<Lecturer> dosenPerHalaman(int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        return dao.getPaged(offset, pageSize);
    }

    // Hitung total halaman
    public int totalHalaman(int pageSize) {
        int total = dao.count();
        return (int) Math.ceil((double) total / pageSize);
    }

    // Hapus dosen
    public String hapusDosen(String nidn) {
        if (nidn == null || nidn.isEmpty()) {
            return "GAGAL: NIDN tidak valid!";
        }
        int result = dao.delete(nidn);
        return result == 1 ? "Dosen berhasil dihapus!" : "GAGAL: Data tidak ditemukan!";
    }
}