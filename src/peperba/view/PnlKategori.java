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
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import peperba.dao.KategoriDAO;
import peperba.model.Kategori;

/**
 *
 * @author Lenovo
 */
public class PnlKategori extends javax.swing.JPanel {

    private final KategoriDAO dao = new KategoriDAO();
    private DefaultTableModel modelTabel;

    private JTextField txtIdKategori;
    private JTextField txtNamaKategori;
    private JTextField txtCari;

    private JButton btnSimpan;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBatal;
    private JButton btnTelusuri;

    private JTable tblKategori;

    public PnlKategori() {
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

        JPanel pnlKiri = new JPanel(new BorderLayout(0, 16));
        pnlKiri.setBackground(Color.WHITE);
        pnlKiri.setPreferredSize(new Dimension(360, 0));
        pnlKiri.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel lblJudulForm = new JLabel("Form Data Kategori");
        lblJudulForm.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblJudulForm.setForeground(new Color(33, 37, 41));

        JPanel pnlInput = new JPanel(new GridBagLayout());
        pnlInput.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        JLabel lblId = new JLabel("ID Kategori (Otomatis)");
        lblId.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblId.setForeground(new Color(73, 80, 87));
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 6, 0);
        pnlInput.add(lblId, gbc);

        txtIdKategori = new JTextField();
        txtIdKategori.setEditable(false);
        txtIdKategori.setBackground(new Color(245, 246, 248));
        txtIdKategori.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtIdKategori.setPreferredSize(new Dimension(0, 34));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 14, 0);
        pnlInput.add(txtIdKategori, gbc);

        JLabel lblNama = new JLabel("Nama Kategori *");
        lblNama.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblNama.setForeground(new Color(73, 80, 87));
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 6, 0);
        pnlInput.add(lblNama, gbc);

        txtNamaKategori = new JTextField();
        txtNamaKategori.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNamaKategori.setPreferredSize(new Dimension(0, 34));
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 20, 0);
        pnlInput.add(txtNamaKategori, gbc);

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

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 0, 0);
        pnlInput.add(pnlTombol, gbc);

        JPanel pnlWadahForm = new JPanel(new BorderLayout());
        pnlWadahForm.setOpaque(false);
        pnlWadahForm.add(pnlInput, BorderLayout.NORTH);

        JLabel lblInfo = new JLabel("<html><body style='color:#6c757d;font-size:11px;'>Klik salah satu baris pada tabel di sebelah kanan untuk mengubah atau menghapus data kategori.</body></html>");

        pnlKiri.add(lblJudulForm, BorderLayout.NORTH);
        pnlKiri.add(pnlWadahForm, BorderLayout.CENTER);
        pnlKiri.add(lblInfo, BorderLayout.SOUTH);

        JPanel pnlKanan = new JPanel(new BorderLayout(0, 14));
        pnlKanan.setBackground(Color.WHITE);
        pnlKanan.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JPanel pnlAtasTabel = new JPanel(new BorderLayout(10, 0));
        pnlAtasTabel.setOpaque(false);

        JLabel lblJudulTabel = new JLabel("Daftar Kategori Barang");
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
            new String[]{"ID Kategori", "Nama Kategori"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblKategori = new JTable(modelTabel);
        tblKategori.setRowHeight(30);
        tblKategori.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblKategori.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblKategori.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblKategori.getColumnModel().getColumn(0).setMinWidth(115);
        tblKategori.getColumnModel().getColumn(0).setPreferredWidth(120);
        tblKategori.getColumnModel().getColumn(0).setMaxWidth(140);

        JScrollPane scrollTabel = new JScrollPane(tblKategori);
        scrollTabel.getViewport().setBackground(Color.WHITE);

        pnlKanan.add(pnlAtasTabel, BorderLayout.NORTH);
        pnlKanan.add(scrollTabel, BorderLayout.CENTER);

        add(pnlKiri, BorderLayout.WEST);
        add(pnlKanan, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    private JButton buatTombol(String teks, Color warnaLatar) {
        JButton btn = new JButton(teks);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(warnaLatar);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 36));
        return btn;
    }

    private void pasangEvent() {
        btnSimpan.addActionListener(e -> simpanData());
        btnUbah.addActionListener(e -> ubahData());
        btnHapus.addActionListener(e -> hapusData());
        btnBatal.addActionListener(e -> {
            resetForm();
            tampilData("");
        });
        btnTelusuri.addActionListener(e -> tampilData(txtCari.getText().trim()));
        txtCari.addActionListener(e -> tampilData(txtCari.getText().trim()));

        tblKategori.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                pilihBarisTabel();
            }
        });
    }

    private void tampilData(String keyword) {
        modelTabel.setRowCount(0);
        String kataKunci = keyword.toUpperCase().startsWith("KTG-")
                ? keyword.substring(4).replaceFirst("^0+(?!$)", "")
                : keyword;
        
        List<Kategori> daftar = kataKunci.isEmpty() ? dao.getAll() : dao.cari(kataKunci);

        for (Kategori k : daftar) {
            String kodeFormat = String.format("KTG-%03d", k.getIdKategori());
            modelTabel.addRow(new Object[]{kodeFormat, k.getNamaKategori()});
        }
    }

    private void resetForm() {
        txtIdKategori.setText("");
        txtNamaKategori.setText("");
        txtCari.setText("");
        tblKategori.clearSelection();
        btnSimpan.setEnabled(true);
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
        txtNamaKategori.requestFocus();
    }

    private void pilihBarisTabel() {
        int baris = tblKategori.getSelectedRow();
        if (baris >= 0) {
            txtIdKategori.setText(modelTabel.getValueAt(baris, 0).toString());
            txtNamaKategori.setText(modelTabel.getValueAt(baris, 1).toString());
            btnSimpan.setEnabled(false);
            btnUbah.setEnabled(true);
            btnHapus.setEnabled(true);
        }
    }

    private void simpanData() {
        String nama = txtNamaKategori.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori wajib diisi!");
            txtNamaKategori.requestFocus();
            return;
        }

        Kategori k = new Kategori();
        k.setNamaKategori(nama);

        if (dao.tambah(k)) {
            JOptionPane.showMessageDialog(this, "Data kategori berhasil disimpan.");
            resetForm();
            tampilData("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data kategori.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ubahData() {
        if (txtIdKategori.getText().isEmpty()) {
            return;
        }
        
        String nama = txtNamaKategori.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori wajib diisi!");
            txtNamaKategori.requestFocus();
            return;
        }
        
        int idAsli = Integer.parseInt(txtIdKategori.getText().replaceAll("[^0-9]", ""));
        Kategori k = new Kategori(idAsli, nama);
        
        if (dao.ubah(k)) {
            JOptionPane.showMessageDialog(this, "Data kategori berhasil diperbarui.");
            resetForm();
            tampilData("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data kategori.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusData() {
        if (txtIdKategori.getText().isEmpty()) {
        return;
    }
        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus kategori \"" + txtNamaKategori.getText() + "\"?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );
        
        if (konfirmasi == JOptionPane.YES_OPTION) {
            int idAsli = Integer.parseInt(txtIdKategori.getText().replaceAll("[^0-9]", ""));
            String hasil = dao.hapus(idAsli);
            
            if ("OK".equals(hasil)) {
                JOptionPane.showMessageDialog(this, "Data kategori berhasil dihapus.");
                resetForm();
                tampilData("");
            } else if ("DIPAKAI".equals(hasil)) {
                JOptionPane.showMessageDialog(this,
                        "Kategori tidak dapat dihapus karena masih digunakan oleh data barang!",
                        "Peringatan Relasi Data", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data kategori.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    /**
     * Creates new form PnlKategori
     */

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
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
