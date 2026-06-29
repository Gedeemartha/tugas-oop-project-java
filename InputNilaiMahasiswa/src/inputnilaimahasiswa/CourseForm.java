package inputnilaimahasiswa;

import controller.CourseController;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CourseForm extends JFrame {

    private CourseController controller = new CourseController();
    private DefaultTableModel tableModel;
    private int currentPage = 1;
    private final int PAGE_SIZE = 5;

    private JTextField txtCode, txtName, txtSks, txtSemester, txtSearch;
    private JButton btnSimpan, btnBatal, btnHapus, btnCari, btnPrev, btnNext;
    private JTable table;
    private JLabel lblPage;

    public CourseForm() {
        setTitle("Master Matakuliah");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        buildUI();
        loadData();
    }

    private void buildUI() {
        JPanel pInput = new JPanel(new java.awt.GridLayout(6, 2, 5, 5));
        pInput.setBorder(BorderFactory.createTitledBorder("Input Data Matakuliah"));

        pInput.add(new JLabel("Kode:"));
        txtCode = new JTextField();
        pInput.add(txtCode);

        pInput.add(new JLabel("Nama MK:"));
        txtName = new JTextField();
        pInput.add(txtName);

        pInput.add(new JLabel("SKS:"));
        txtSks = new JTextField();
        pInput.add(txtSks);

        pInput.add(new JLabel("Semester:"));
        txtSemester = new JTextField();
        pInput.add(txtSemester);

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
        pSearch.add(new JLabel("Cari:"));
        txtSearch = new JTextField(15);
        btnCari = new JButton("Cari");
        pSearch.add(txtSearch);
        pSearch.add(btnCari);

        String[] cols = {"Kode", "Nama MK", "SKS", "Semester"};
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
                    txtCode.setText(tableModel.getValueAt(row, 0).toString());
                    txtName.setText(tableModel.getValueAt(row, 1).toString());
                    txtSks.setText(tableModel.getValueAt(row, 2).toString());
                    txtSemester.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Course> list = controller.matkulPerHalaman(currentPage, PAGE_SIZE);
        for (Course c : list) {
            tableModel.addRow(new Object[]{
                c.getCode(), c.getCourseName(), c.getSKS(), c.getSemester()
            });
        }
        int total = controller.totalHalaman(PAGE_SIZE);
        lblPage.setText("Hal " + currentPage + " / " + Math.max(1, total));
        btnPrev.setEnabled(currentPage > 1);
        btnNext.setEnabled(currentPage < total);
    }

    private void simpan() {
        String msg = controller.tambahMatkul(
            txtCode.getText().trim(),
            txtName.getText().trim(),
            txtSks.getText().trim(),
            txtSemester.getText().trim()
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
        String code = tableModel.getValueAt(row, 0).toString();
        int ok = JOptionPane.showConfirmDialog(this,
            "Hapus matakuliah dengan kode: " + code + "?",
            "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, controller.hapusMatkul(code));
            loadData();
        }
    }

    private void cari() {
        tableModel.setRowCount(0);
        List<Course> list = controller.cariMatkul(txtSearch.getText().trim());
        for (Course c : list) {
            tableModel.addRow(new Object[]{
                c.getCode(), c.getCourseName(), c.getSKS(), c.getSemester()
            });
        }
    }

    private void clearForm() {
        txtCode.setText("");
        txtName.setText("");
        txtSks.setText("");
        txtSemester.setText("");
        table.clearSelection();
    }
}