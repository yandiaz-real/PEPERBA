/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package peperba.view;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import peperba.dao.PenggunaDAO;
import peperba.model.Pengguna;
public class PnlPengguna extends javax.swing.JPanel {
    private final PenggunaDAO dao = new PenggunaDAO();
    private DefaultTableModel modelTabel;

    private JTextField txtIdPengguna;
    private JTextField txtNamaLengkap;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JCheckBox chkLihatPassword;
    private JComboBox<String> cmbHakAkses;
    private JTextField txtCari;

    private JButton btnSimpan;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBatal;
    private JButton btnTelusuri;

    private JTable tblPengguna;
    private char defaultEchoChar;

    public PnlPengguna() {
        initComponents();
        bangunTampilan();
        pasangEvent();
        resetForm();
        tampilData("");
    }

    private void bangunTampilan() {
        removeAll();
        setLayout(new BorderLayout(16, 16));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel pnlKiri = new JPanel(new BorderLayout(0, 14));
        pnlKiri.setBackground(Color.WHITE);
        pnlKiri.setPreferredSize(new Dimension(370, 0));
        pnlKiri.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));

        JLabel lblJudulForm = new JLabel("Form Data Pengguna");
        lblJudulForm.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblJudulForm.setForeground(new Color(33, 37, 41));

        JPanel pnlInput = new JPanel(new GridBagLayout());
        pnlInput.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("ID Pengguna (Otomatis)"), gbc);

        txtIdPengguna = new JTextField();
        txtIdPengguna.setEditable(false);
        txtIdPengguna.setBackground(new Color(245, 246, 248));
        txtIdPengguna.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtIdPengguna.setPreferredSize(new Dimension(0, 32));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 10, 0);
        pnlInput.add(txtIdPengguna, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Nama Lengkap *"), gbc);

        txtNamaLengkap = new JTextField();
        txtNamaLengkap.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNamaLengkap.setPreferredSize(new Dimension(0, 32));
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 10, 0);
        pnlInput.add(txtNamaLengkap, gbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Username *"), gbc);

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtUsername.setPreferredSize(new Dimension(0, 32));
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 10, 0);
        pnlInput.add(txtUsername, gbc);

        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Password *"), gbc);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtPassword.setPreferredSize(new Dimension(0, 32));
        defaultEchoChar = txtPassword.getEchoChar();
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(txtPassword, gbc);

        chkLihatPassword = new JCheckBox("Tampilkan Password");
        chkLihatPassword.setOpaque(false);
        chkLihatPassword.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        chkLihatPassword.setForeground(new Color(73, 80, 87));
        chkLihatPassword.setFocusPainted(false);
        gbc.gridy = 8;
        gbc.insets = new Insets(0, 0, 10, 0);
        pnlInput.add(chkLihatPassword, gbc);

        gbc.gridy = 9;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Hak Akses *"), gbc);

        cmbHakAkses = new JComboBox<>(new String[]{"Admin", "Kasir"});
        cmbHakAkses.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbHakAkses.setPreferredSize(new Dimension(0, 32));
        gbc.gridy = 10;
        gbc.insets = new Insets(0, 0, 18, 0);
        pnlInput.add(cmbHakAkses, gbc);

        JPanel pnlTombol = new JPanel(new GridLayout(2, 2, 10, 10));
        pnlTombol.setOpaque(false);

        btnSimpan = buatTombol("Simpan", new Color(25, 111, 61));
        btnUbah = buatTombol("Ubah", new Color(41, 128, 185));
        btnHapus = buatTombol("Hapus", new Color(192, 57, 43));
        btnBatal = buatTombol("Batal", new Color(108, 117, 125));

        pnlTombol.add(btnSimpan);
        pnlTombol.add(btnUbah);
        pnlTombol.add(btnHapus);
        pnlTombol.add(btnBatal);

        gbc.gridy = 11;
        gbc.insets = new Insets(0, 0, 0, 0);
        pnlInput.add(pnlTombol, gbc);

        JPanel pnlWadahForm = new JPanel(new BorderLayout());
        pnlWadahForm.setOpaque(false);
        pnlWadahForm.add(pnlInput, BorderLayout.NORTH);

        JLabel lblInfo = new JLabel("<html><body style='color:#6c757d;font-size:11px;'>Saat mengubah data pengguna, kosongkan kolom password jika tidak ingin mengganti password lama.</body></html>");

        pnlKiri.add(lblJudulForm, BorderLayout.NORTH);
        pnlKiri.add(pnlWadahForm, BorderLayout.CENTER);
        pnlKiri.add(lblInfo, BorderLayout.SOUTH);

        JPanel pnlKanan = new JPanel(new BorderLayout(0, 14));
        pnlKanan.setBackground(Color.WHITE);
        pnlKanan.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));

        JPanel pnlAtasTabel = new JPanel(new BorderLayout(10, 0));
        pnlAtasTabel.setOpaque(false);

        JLabel lblJudulTabel = new JLabel("Daftar Akun Pengguna");
        lblJudulTabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblJudulTabel.setForeground(new Color(33, 37, 41));

        JPanel pnlCari = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        pnlCari.setOpaque(false);

        JLabel lblCari = new JLabel("Cari:");
        lblCari.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        txtCari = new JTextField(18);
        txtCari.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCari.setPreferredSize(new Dimension(200, 32));

        btnTelusuri = buatTombol("Telusuri", new Color(25, 111, 61));
        btnTelusuri.setPreferredSize(new Dimension(95, 32));

        pnlCari.add(lblCari);
        pnlCari.add(txtCari);
        pnlCari.add(btnTelusuri);

        pnlAtasTabel.add(lblJudulTabel, BorderLayout.WEST);
        pnlAtasTabel.add(pnlCari, BorderLayout.EAST);

        modelTabel = new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID Pengguna", "Nama Lengkap", "Username", "Password", "Hak Akses"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblPengguna = new JTable(modelTabel);
        tblPengguna.setRowHeight(30);
        tblPengguna.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblPengguna.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblPengguna.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        tblPengguna.getColumnModel().getColumn(0).setMinWidth(115);
        tblPengguna.getColumnModel().getColumn(0).setPreferredWidth(120);
        tblPengguna.getColumnModel().getColumn(0).setMaxWidth(135);
        tblPengguna.getColumnModel().getColumn(3).setMaxWidth(120);
        tblPengguna.getColumnModel().getColumn(4).setMaxWidth(110);

        DefaultTableCellRenderer rataTengah = new DefaultTableCellRenderer();
        rataTengah.setHorizontalAlignment(SwingConstants.CENTER);
        tblPengguna.getColumnModel().getColumn(3).setCellRenderer(rataTengah);
        tblPengguna.getColumnModel().getColumn(4).setCellRenderer(rataTengah);

        JScrollPane scrollTabel = new JScrollPane(tblPengguna);
        scrollTabel.getViewport().setBackground(Color.WHITE);

        pnlKanan.add(pnlAtasTabel, BorderLayout.NORTH);
        pnlKanan.add(scrollTabel, BorderLayout.CENTER);

        add(pnlKiri, BorderLayout.WEST);
        add(pnlKanan, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    private JLabel buatLabel(String teks) {
        JLabel lbl = new JLabel(teks);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(new Color(73, 80, 87));
        return lbl;
    }

    private JButton buatTombol(String teks, Color warnaLatar) {
        JButton btn = new JButton(teks);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(warnaLatar);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 35));
        return btn;
    }

    private void pasangEvent() {
        chkLihatPassword.addActionListener(e -> {
            if (chkLihatPassword.isSelected()) {
                txtPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar(defaultEchoChar);
            }
        });

        btnSimpan.addActionListener(e -> simpanData());
        btnUbah.addActionListener(e -> ubahData());
        btnHapus.addActionListener(e -> hapusData());
        btnBatal.addActionListener(e -> {
            resetForm();
            tampilData("");
        });
        btnTelusuri.addActionListener(e -> tampilData(txtCari.getText().trim()));
        txtCari.addActionListener(e -> tampilData(txtCari.getText().trim()));

        tblPengguna.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                pilihBarisTabel();
            }
        });
    }

    private void tampilData(String keyword) {
        modelTabel.setRowCount(0);
        String kataKunci = keyword.toUpperCase().startsWith("PGN-")
                ? keyword.substring(4).replaceFirst("^0+(?!$)", "")
                : keyword;

        List<Pengguna> daftar = kataKunci.isEmpty() ? dao.getAll() : dao.cari(kataKunci);

        for (Pengguna p : daftar) {
            String kodeFormat = String.format("PGN-%03d", p.getIdPengguna());
            modelTabel.addRow(new Object[]{
                kodeFormat,
                p.getNamaLengkap(),
                p.getUsername(),
                "••••••••",
                p.getHakAkses()
            });
        }
    }

    private void resetForm() {
        txtIdPengguna.setText("");
        txtNamaLengkap.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
        chkLihatPassword.setSelected(false);
        txtPassword.setEchoChar(defaultEchoChar);
        cmbHakAkses.setSelectedIndex(0);
        txtCari.setText("");
        tblPengguna.clearSelection();
        btnSimpan.setEnabled(true);
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
        txtNamaLengkap.requestFocus();
    }

    private void pilihBarisTabel() {
        int baris = tblPengguna.getSelectedRow();
        if (baris >= 0) {
            txtIdPengguna.setText(modelTabel.getValueAt(baris, 0).toString());
            txtNamaLengkap.setText(modelTabel.getValueAt(baris, 1).toString());
            txtUsername.setText(modelTabel.getValueAt(baris, 2).toString());
            txtPassword.setText("");
            cmbHakAkses.setSelectedItem(modelTabel.getValueAt(baris, 4).toString());

            btnSimpan.setEnabled(false);
            btnUbah.setEnabled(true);
            btnHapus.setEnabled(true);
        }
    }

    private void simpanData() {
        String nama = txtNamaLengkap.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String hakAkses = cmbHakAkses.getSelectedItem().toString();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama lengkap wajib diisi!");
            txtNamaLengkap.requestFocus();
            return;
        }
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username wajib diisi!");
            txtUsername.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Password wajib diisi untuk pengguna baru!");
            txtPassword.requestFocus();
            return;
        }
        if (dao.cekUsernameAda(username, 0)) {
            JOptionPane.showMessageDialog(this, "Username sudah digunakan akun lain, silakan pilih username berbeda!");
            txtUsername.requestFocus();
            return;
        }

        Pengguna p = new Pengguna(0, nama, username, password, hakAkses);

        if (dao.tambah(p)) {
            JOptionPane.showMessageDialog(this, "Data pengguna berhasil disimpan.");
            resetForm();
            tampilData("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data pengguna.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ubahData() {
        if (txtIdPengguna.getText().isEmpty()) {
            return;
        }
        int idAsli = Integer.parseInt(txtIdPengguna.getText().replaceAll("[^0-9]", ""));
        String nama = txtNamaLengkap.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String hakAkses = cmbHakAkses.getSelectedItem().toString();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama lengkap wajib diisi!");
            txtNamaLengkap.requestFocus();
            return;
        }
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username wajib diisi!");
            txtUsername.requestFocus();
            return;
        }
        if (dao.cekUsernameAda(username, idAsli)) {
            JOptionPane.showMessageDialog(this, "Username sudah digunakan akun lain!");
            txtUsername.requestFocus();
            return;
        }

        Pengguna p = new Pengguna(idAsli, nama, username, password, hakAkses);
        boolean berhasil = password.isEmpty() ? dao.ubahTanpaPassword(p) : dao.ubahDenganPassword(p);

        if (berhasil) {
            JOptionPane.showMessageDialog(this, "Data pengguna berhasil diperbarui.");
            resetForm();
            tampilData("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data pengguna.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusData() {
        if (txtIdPengguna.getText().isEmpty()) {
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus akun pengguna \"" + txtNamaLengkap.getText() + "\"?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            int idAsli = Integer.parseInt(txtIdPengguna.getText().replaceAll("[^0-9]", ""));
            String hasil = dao.hapus(idAsli);

            if ("OK".equals(hasil)) {
                JOptionPane.showMessageDialog(this, "Data pengguna berhasil dihapus.");
                resetForm();
                tampilData("");
            } else if ("DIPAKAI".equals(hasil)) {
                JOptionPane.showMessageDialog(this,
                    "Akun pengguna tidak dapat dihapus karena sudah tercatat pada riwayat transaksi!",
                    "Peringatan Relasi Data", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data pengguna.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
