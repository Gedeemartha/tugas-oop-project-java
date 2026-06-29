package inputnilaimahasiswa;

import controller.LecturerController;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class LecturerForm extends JFrame {

    private LecturerController controller = new LecturerController();
    private DefaultTableModel tableModel;
    private int currentPage = 1;
    private final int PAGE_SIZE = 5;

    private JTextField txtIdCard, txtName, txtNidn, txtExpertise, txtSearch;
    private JButton btnSimpan, btnBatal, btnHapus, btnCari, btnPrev, btnNext;
    private JTable table;
    private JLabel lblPage;

    public LecturerForm() {
        setTitle("Master Dosen");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        buildUI();
        loadData();
    }

    private void buildUI() {
        JPanel pInput = new JPanel(new java.awt.GridLayout(5, 2, 5, 5));
        pInput.setBorder(BorderFactory.createTitledBorder("Input Data Dosen"));

        pInput.add(new JLabel("ID Card:"));
        txtIdCard = new JTextField();
        pInput.add(txtIdCard);

        pInput.add(new JLabel("Nama:"));
        txtName = new JTextField();
        pInput.add(txtName);

        pInput.add(new JLabel("NIDN:"));
        txtNidn = new JTextField();
        pInput.add(txtNidn);

        pInput.add(new JLabel("Keahlian:"));
        txtExpertise = new JTextField();
        pInput.add(txtExpertise);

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

        String[] cols = {"ID Card", "Nama", "NIDN", "Keahlian"};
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
                    txtIdCard.setText(tableModel.getValueAt(row, 0).toString());
                    txtName.setText(tableModel.getValueAt(row, 1).toString());
                    txtNidn.setText(tableModel.getValueAt(row, 2).toString());
                    txtExpertise.setText(tableModel.getValueAt(row, 3).toString());
                }
            }
        });
    }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Lecturer> list = controller.dosenPerHalaman(currentPage, PAGE_SIZE);
        for (Lecturer l : list) {
            tableModel.addRow(new Object[]{
                l.getIdCard(), l.getName(), l.getNidn(), l.getExpertise()
            });
        }
        int total = controller.totalHalaman(PAGE_SIZE);
        lblPage.setText("Hal " + currentPage + " / " + Math.max(1, total));
        btnPrev.setEnabled(currentPage > 1);
        btnNext.setEnabled(currentPage < total);
    }

    private void simpan() {
        String msg = controller.tambahDosen(
            txtIdCard.getText().trim(),
            txtName.getText().trim(),
            txtNidn.getText().trim(),
            txtExpertise.getText().trim()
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
        String nidn = tableModel.getValueAt(row, 2).toString();
        int ok = JOptionPane.showConfirmDialog(this,
            "Hapus dosen dengan NIDN: " + nidn + "?",
            "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, controller.hapusDosen(nidn));
            loadData();
        }
    }

    private void cari() {
        tableModel.setRowCount(0);
        List<Lecturer> list = controller.cariDosen(txtSearch.getText().trim());
        for (Lecturer l : list) {
            tableModel.addRow(new Object[]{
                l.getIdCard(), l.getName(), l.getNidn(), l.getExpertise()
            });
        }
    }

    private void clearForm() {
        txtIdCard.setText("");
        txtName.setText("");
        txtNidn.setText("");
        txtExpertise.setText("");
        table.clearSelection();
    }
}