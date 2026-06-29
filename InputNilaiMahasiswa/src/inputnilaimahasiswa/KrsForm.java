package inputnilaimahasiswa;

import controller.KrsController;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class KrsForm extends JFrame {

    private KrsController controller = new KrsController();
    private DefaultTableModel tableModel;
    private int currentPage = 1;
    private final int PAGE_SIZE = 5;

    private JTextField txtNim, txtScore, txtSearch;
    private JComboBox<Course> cmbCourse;
    private JLabel lblGrade;
    private JButton btnSimpan, btnBatal, btnHapus, btnCari, btnPrev, btnNext;
    private JTable table;
    private JLabel lblPage;

    public KrsForm() {
        setTitle("Master KRS");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        buildUI();
        loadData();
    }

    private void buildUI() {
        JPanel pInput = new JPanel(new java.awt.GridLayout(6, 2, 5, 5));
        pInput.setBorder(BorderFactory.createTitledBorder("Input Data KRS"));

        pInput.add(new JLabel("NIM:"));
        txtNim = new JTextField();
        pInput.add(txtNim);

        pInput.add(new JLabel("Matakuliah:"));
        cmbCourse = new JComboBox<>();
        // Isi combobox dengan data matkul yang sudah ada
        dao.CourseDao courseDao = new dao.CourseDao();
        List<Course> courses = courseDao.getAll();
        for (Course c : courses) {
            cmbCourse.addItem(c);
        }
        pInput.add(cmbCourse);

        pInput.add(new JLabel("Nilai (0-100):"));
        txtScore = new JTextField();
        pInput.add(txtScore);

        pInput.add(new JLabel("Grade:"));
        lblGrade = new JLabel("-");
        pInput.add(lblGrade);

        JPanel pBtn = new JPanel(new java.awt.FlowLayout());
        btnSimpan = new JButton("Simpan");
        btnBatal = new JButton("Batal");
        btnHapus = new JButton("Hapus");
        pBtn.add(btnSimpan);
        pBtn.add(btnBatal);
        pBtn.add(btnHapus);
        pInput.add(new JLabel());
        pInput.add(pBtn);

        JPanel pSearch = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        pSearch.add(new JLabel("Cari NIM/Kode:"));
        txtSearch = new JTextField(15);
        btnCari = new JButton("Cari");
        pSearch.add(txtSearch);
        pSearch.add(btnCari);

        String[] cols = {"ID", "Kode MK", "NIM", "Nilai", "Grade"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);

        JPanel pPage = new JPanel(new java.awt.FlowLayout());
        btnPrev = new JButton("<< Prev");
        lblPage = new JLabel("Hal 1");
        btnNext = new JButton("Next >>");
        pPage.add(btnPrev);
        pPage.add(lblPage);
        pPage.add(btnNext);

        setLayout(new java.awt.BorderLayout(5, 5));
        add(pInput, java.awt.BorderLayout.NORTH);

        JPanel pCenter = new JPanel(new java.awt.BorderLayout());
        pCenter.add(pSearch, java.awt.BorderLayout.NORTH);
        pCenter.add(new JScrollPane(table), java.awt.BorderLayout.CENTER);
        pCenter.add(pPage, java.awt.BorderLayout.SOUTH);
        add(pCenter, java.awt.BorderLayout.CENTER);

        // Event nilai berubah → hitung grade otomatis
        txtScore.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                hitungGradePreview();
            }
        });

        btnSimpan.addActionListener(e -> simpan());
        btnBatal.addActionListener(e -> clearForm());
        btnHapus.addActionListener(e -> hapus());
        btnCari.addActionListener(e -> cari());

        btnPrev.addActionListener(e -> {
            if (currentPage > 1) { currentPage--; loadData(); }
        });
        btnNext.addActionListener(e -> {
            if (currentPage < controller.totalHalaman(PAGE_SIZE)) {
                currentPage++; loadData();
            }
        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtNim.setText(tableModel.getValueAt(row, 2).toString());
                    txtScore.setText(tableModel.getValueAt(row, 3).toString());
                    lblGrade.setText(tableModel.getValueAt(row, 4).toString());
                }
            }
        });
    }

    // Preview grade saat mengetik nilai
    private void hitungGradePreview() {
        try {
            double score = Double.parseDouble(txtScore.getText().trim());
            String grade;
            if (score >= 85) grade = "A";
            else if (score >= 75) grade = "B";
            else if (score >= 60) grade = "C";
            else grade = "D";
            lblGrade.setText(grade);
        } catch (NumberFormatException e) {
            lblGrade.setText("-");
        }
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Object[]> list = controller.krsPerHalaman(currentPage, PAGE_SIZE);
        for (Object[] row : list) {
            tableModel.addRow(row);
        }
        int total = controller.totalHalaman(PAGE_SIZE);
        lblPage.setText("Hal " + currentPage + " / " + Math.max(1, total));
        btnPrev.setEnabled(currentPage > 1);
        btnNext.setEnabled(currentPage < total);
    }

    private void simpan() {
        Course selectedCourse = (Course) cmbCourse.getSelectedItem();
        String msg = controller.tambahKRS(
            selectedCourse,
            txtNim.getText().trim(),
            txtScore.getText().trim()
        );
        JOptionPane.showMessageDialog(this, msg);
        clearForm();
        loadData();
    }

    private void hapus() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
            return;
        }
        int id = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        int ok = JOptionPane.showConfirmDialog(this,
            "Hapus KRS ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, controller.hapusKRS(id));
            loadData();
        }
    }

    private void cari() {
        tableModel.setRowCount(0);
        List<Object[]> list = controller.cariKRS(txtSearch.getText().trim());
        for (Object[] row : list) {
            tableModel.addRow(row);
        }
    }

    private void clearForm() {
        txtNim.setText("");
        txtScore.setText("");
        lblGrade.setText("-");
        cmbCourse.setSelectedIndex(0);
        table.clearSelection();
    }
}