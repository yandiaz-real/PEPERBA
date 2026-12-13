/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package peperba.view;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.text.NumberFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import peperba.dao.BarangDAO;
import peperba.dao.PemasokDAO;
import peperba.dao.PembelianDAO;
import peperba.dao.PenggunaDAO;
import peperba.model.Barang;
import peperba.model.Pemasok;
import peperba.model.Pembelian;
import peperba.model.Pengguna;

public class PnlPembelian extends javax.swing.JPanel {
    private final PembelianDAO dao = new PembelianDAO();
    private final PemasokDAO pemasokDAO = new PemasokDAO();
    private final PenggunaDAO penggunaDAO = new PenggunaDAO();
    private final BarangDAO barangDAO = new BarangDAO();
    private DefaultTableModel modelTabel;

    private JTextField txtIdPembelian;
    private JPanel pnlTanggalPembelian;
    private JTextField txtTanggalPembelian;
    private JButton btnKalender;
    private JComboBox<Pemasok> cmbPemasok;
    private JComboBox<Pengguna> cmbPengguna;
    private JComboBox<Barang> cmbBarang;
    private JTextField txtHargaBeli;
    private JSpinner spnJumlah;
    private JTextField txtTotalBiaya;
    private JTextField txtCari;

    private JButton btnSimpan;
    private JButton btnHapus;
    private JButton btnBatal;
    private JButton btnTelusuri;

    private JTable tblPembelian;

    public PnlPembelian() {
        initComponents();
        bangunTampilan();
        pasangEvent();
        muatDropdown();
        resetForm();
        tampilData("");
    }

    private void bangunTampilan() {
        removeAll();
        setLayout(new BorderLayout(16, 16));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel pnlKiri = new JPanel(new BorderLayout(0, 12));
        pnlKiri.setBackground(Color.WHITE);
        pnlKiri.setPreferredSize(new Dimension(385, 0));
        pnlKiri.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));

        JLabel lblJudulForm = new JLabel("Form Pembelian Stok Barang");
        lblJudulForm.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblJudulForm.setForeground(new Color(33, 37, 41));

        JPanel pnlInput = new JPanel(new GridBagLayout());
        pnlInput.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 4, 8);
        pnlInput.add(buatLabel("ID Pembelian (Otomatis)"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Tanggal Pembelian *"), gbc);

        txtIdPembelian = new JTextField();
        txtIdPembelian.setEditable(false);
        txtIdPembelian.setBackground(new Color(245, 246, 248));
        txtIdPembelian.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtIdPembelian.setPreferredSize(new Dimension(0, 32));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 10, 8);
        pnlInput.add(txtIdPembelian, gbc);

        pnlTanggalPembelian = new JPanel(new BorderLayout());
        pnlTanggalPembelian.setPreferredSize(new Dimension(0, 32));
        pnlTanggalPembelian.setBackground(Color.WHITE);
        pnlTanggalPembelian.setBorder(BorderFactory.createLineBorder(new Color(160, 168, 176), 1));

        txtTanggalPembelian = new JTextField();
        txtTanggalPembelian.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtTanggalPembelian.setBackground(Color.WHITE);
        txtTanggalPembelian.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 6));

        btnKalender = new JButton(buatIkonKalender()) {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(getModel().isRollover() ? new Color(210, 216, 222) : new Color(226, 230, 234));
                g.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };
        btnKalender.setPreferredSize(new Dimension(34, 30));
        btnKalender.setContentAreaFilled(false);
        btnKalender.setFocusPainted(false);
        btnKalender.setBorder(BorderFactory.createMatteBorder(0, 1, 0, 0, new Color(160, 168, 176)));
        btnKalender.setCursor(new Cursor(Cursor.HAND_CURSOR));

        pnlTanggalPembelian.add(txtTanggalPembelian, BorderLayout.CENTER);
        pnlTanggalPembelian.add(btnKalender, BorderLayout.EAST);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 10, 0);
        pnlInput.add(pnlTanggalPembelian, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 4, 8);
        pnlInput.add(buatLabel("Pemasok *"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Petugas Pencatat *"), gbc);

        cmbPemasok = new JComboBox<>();
        cmbPemasok.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbPemasok.setPreferredSize(new Dimension(0, 32));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 10, 8);
        pnlInput.add(cmbPemasok, gbc);

        cmbPengguna = new JComboBox<>();
        cmbPengguna.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbPengguna.setPreferredSize(new Dimension(0, 32));
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 10, 0);
        pnlInput.add(cmbPengguna, gbc);

        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Barang yang Dibeli (Penambah Stok) *"), gbc);

        cmbBarang = new JComboBox<>();
        cmbBarang.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbBarang.setPreferredSize(new Dimension(0, 32));
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 10, 0);
        pnlInput.add(cmbBarang, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 4, 8);
        pnlInput.add(buatLabel("Harga Beli Satuan (Rp) *"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Jumlah Beli *"), gbc);

        txtHargaBeli = new JTextField();
        txtHargaBeli.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtHargaBeli.setPreferredSize(new Dimension(0, 32));
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 10, 8);
        pnlInput.add(txtHargaBeli, gbc);

        spnJumlah = new JSpinner(new SpinnerNumberModel(1, 1, 999999, 1));
        spnJumlah.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        spnJumlah.setPreferredSize(new Dimension(0, 32));
        JSpinner.DefaultEditor editorJumlah = (JSpinner.DefaultEditor) spnJumlah.getEditor();
        editorJumlah.getTextField().setHorizontalAlignment(SwingConstants.LEFT);
        gbc.gridx = 1;
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 10, 0);
        pnlInput.add(spnJumlah, gbc);

        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.gridy = 8;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Total Biaya Pembelian (Rp) *"), gbc);

        txtTotalBiaya = new JTextField();
        txtTotalBiaya.setFont(new Font("Segoe UI", Font.BOLD, 14));
        txtTotalBiaya.setForeground(new Color(25, 111, 61));
        txtTotalBiaya.setPreferredSize(new Dimension(0, 34));
        gbc.gridy = 9;
        gbc.insets = new Insets(0, 0, 16, 0);
        pnlInput.add(txtTotalBiaya, gbc);

        JPanel pnlTombol = new JPanel(new GridLayout(2, 2, 10, 10));
        pnlTombol.setOpaque(false);

        btnSimpan = buatTombol("Simpan Pembelian", new Color(25, 111, 61));
        btnHapus = buatTombol("Hapus Riwayat", new Color(192, 57, 43));
        btnBatal = buatTombol("Batal / Reset", new Color(108, 117, 125));

        pnlTombol.add(btnSimpan);
        pnlTombol.add(btnHapus);
        pnlTombol.add(btnBatal);

        gbc.gridy = 10;
        gbc.insets = new Insets(0, 0, 0, 0);
        pnlInput.add(pnlTombol, gbc);

        JPanel pnlWadahForm = new JPanel(new BorderLayout());
        pnlWadahForm.setOpaque(false);
        pnlWadahForm.add(pnlInput, BorderLayout.NORTH);

        JLabel lblInfo = new JLabel("<html><body style='color:#6c757d;font-size:11px;'>Menyimpan transaksi pembelian akan otomatis menambah jumlah <b>stok</b> barang yang dipilih di Master Data Barang.</body></html>");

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

        JLabel lblJudulTabel = new JLabel("Riwayat Transaksi Pembelian Stok");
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
            new String[]{"ID Pembelian", "Tanggal", "Pemasok", "Petugas", "Total Biaya"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblPembelian = new JTable(modelTabel);
        tblPembelian.setRowHeight(30);
        tblPembelian.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblPembelian.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblPembelian.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        tblPembelian.getColumnModel().getColumn(0).setMinWidth(115);
        tblPembelian.getColumnModel().getColumn(0).setMaxWidth(130);
        tblPembelian.getColumnModel().getColumn(1).setMinWidth(105);
        tblPembelian.getColumnModel().getColumn(1).setMaxWidth(120);

        DefaultTableCellRenderer rataTengah = new DefaultTableCellRenderer();
        rataTengah.setHorizontalAlignment(SwingConstants.CENTER);
        tblPembelian.getColumnModel().getColumn(1).setCellRenderer(rataTengah);

        DefaultTableCellRenderer rataKanan = new DefaultTableCellRenderer();
        rataKanan.setHorizontalAlignment(SwingConstants.RIGHT);
        tblPembelian.getColumnModel().getColumn(4).setCellRenderer(rataKanan);

        JScrollPane scrollTabel = new JScrollPane(tblPembelian);
        scrollTabel.getViewport().setBackground(Color.WHITE);

        pnlKanan.add(pnlAtasTabel, BorderLayout.NORTH);
        pnlKanan.add(scrollTabel, BorderLayout.CENTER);

        add(pnlKiri, BorderLayout.WEST);
        add(pnlKanan, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    private Icon buatIkonKalender() {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fillRect(x + 1, y + 3, 14, 11);
                g2.setColor(new Color(33, 37, 41));
                g2.fillRect(x + 1, y + 1, 14, 4);
                g2.drawRect(x + 1, y + 1, 13, 13);
                g2.drawLine(x + 4, y, x + 4, y + 2);
                g2.drawLine(x + 11, y, x + 11, y + 2);
                g2.dispose();
            }

            @Override
            public int getIconWidth() {
                return 16;
            }

            @Override
            public int getIconHeight() {
                return 16;
            }
        };
    }

    private void tampilkanPopupKalender() {
        JPopupMenu popup = new JPopupMenu();
        popup.setBorder(BorderFactory.createLineBorder(new Color(180, 186, 192)));

        LocalDate awal;
        try {
            String teks = txtTanggalPembelian.getText().trim();
            awal = teks.isEmpty() ? LocalDate.now() : LocalDate.parse(teks);
        } catch (Exception e) {
            awal = LocalDate.now();
        }

        final LocalDate tanggalTerpilih = awal;
        final boolean[] sedangMuat = {false};

        JPanel pnlKalender = new JPanel(new BorderLayout(6, 6));
        pnlKalender.setBackground(Color.WHITE);
        pnlKalender.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel pnlHeader = new JPanel(new BorderLayout(4, 0));
        pnlHeader.setOpaque(false);

        JButton btnPrev = new JButton("<");
        btnPrev.setMargin(new Insets(2, 7, 2, 7));
        btnPrev.setFocusPainted(false);

        JButton btnNext = new JButton(">");
        btnNext.setMargin(new Insets(2, 7, 2, 7));
        btnNext.setFocusPainted(false);

        String[] namaBulan = {
            "Januari", "Februari", "Maret", "April", "Mei", "Juni",
            "Juli", "Agustus", "September", "Oktober", "November", "Desember"
        };
        JComboBox<String> cmbBulan = new JComboBox<>(namaBulan);
        cmbBulan.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cmbBulan.setSelectedIndex(tanggalTerpilih.getMonthValue() - 1);

        JSpinner spnTahun = new JSpinner(new SpinnerNumberModel(tanggalTerpilih.getYear(), 2000, 2100, 1));
        spnTahun.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        spnTahun.setEditor(new JSpinner.NumberEditor(spnTahun, "#"));
        spnTahun.setPreferredSize(new Dimension(68, 26));

        JPanel pnlTengahHeader = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 0));
        pnlTengahHeader.setOpaque(false);
        pnlTengahHeader.add(cmbBulan);
        pnlTengahHeader.add(spnTahun);

        pnlHeader.add(btnPrev, BorderLayout.WEST);
        pnlHeader.add(pnlTengahHeader, BorderLayout.CENTER);
        pnlHeader.add(btnNext, BorderLayout.EAST);

        JPanel pnlHari = new JPanel(new GridLayout(0, 7, 2, 2));
        pnlHari.setOpaque(false);

        Runnable perbaruiGrid = () -> {
            sedangMuat[0] = true;
            pnlHari.removeAll();
            String[] namaHari = {"Min", "Sen", "Sel", "Rab", "Kam", "Jum", "Sab"};
            for (String h : namaHari) {
                JLabel lblH = new JLabel(h, SwingConstants.CENTER);
                lblH.setFont(new Font("Segoe UI", Font.BOLD, 11));
                lblH.setForeground(new Color(108, 117, 125));
                pnlHari.add(lblH);
            }

            int bulan = cmbBulan.getSelectedIndex() + 1;
            int tahun = (Integer) spnTahun.getValue();
            YearMonth ym = YearMonth.of(tahun, bulan);
            int hariPertama = ym.atDay(1).getDayOfWeek().getValue() % 7;

            for (int i = 0; i < hariPertama; i++) {
                pnlHari.add(new JLabel(""));
            }

            LocalDate hariIni = LocalDate.now();
            for (int tgl = 1; tgl <= ym.lengthOfMonth(); tgl++) {
                LocalDate kandidat = LocalDate.of(tahun, bulan, tgl);
                JButton btnTgl = new JButton(String.valueOf(tgl));
                btnTgl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
                btnTgl.setMargin(new Insets(3, 5, 3, 5));
                btnTgl.setFocusPainted(false);
                btnTgl.setCursor(new Cursor(Cursor.HAND_CURSOR));

                if (kandidat.equals(tanggalTerpilih) && !txtTanggalPembelian.getText().trim().isEmpty()) {
                    btnTgl.setBackground(new Color(25, 111, 61));
                    btnTgl.setForeground(Color.WHITE);
                } else if (kandidat.equals(hariIni)) {
                    btnTgl.setBackground(new Color(213, 245, 227));
                    btnTgl.setForeground(new Color(25, 111, 61));
                } else {
                    btnTgl.setBackground(new Color(248, 249, 250));
                    btnTgl.setForeground(new Color(33, 37, 41));
                }

                btnTgl.addActionListener(e -> {
                    txtTanggalPembelian.setText(kandidat.toString());
                    popup.setVisible(false);
                });
                pnlHari.add(btnTgl);
            }

            pnlHari.revalidate();
            pnlHari.repaint();
            popup.pack();
            sedangMuat[0] = false;
        };

        btnPrev.addActionListener(e -> {
            int b = cmbBulan.getSelectedIndex();
            int t = (Integer) spnTahun.getValue();
            if (b == 0) {
                cmbBulan.setSelectedIndex(11);
                spnTahun.setValue(t - 1);
            } else {
                cmbBulan.setSelectedIndex(b - 1);
            }
        });

        btnNext.addActionListener(e -> {
            int b = cmbBulan.getSelectedIndex();
            int t = (Integer) spnTahun.getValue();
            if (b == 11) {
                cmbBulan.setSelectedIndex(0);
                spnTahun.setValue(t + 1);
            } else {
                cmbBulan.setSelectedIndex(b + 1);
            }
        });

        cmbBulan.addActionListener(e -> {
            if (!sedangMuat[0]) {
                perbaruiGrid.run();
            }
        });

        spnTahun.addChangeListener(e -> {
            if (!sedangMuat[0]) {
                perbaruiGrid.run();
            }
        });

        JButton btnHariIni = new JButton("Hari Ini");
        btnHariIni.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnHariIni.setBackground(new Color(25, 111, 61));
        btnHariIni.setForeground(Color.WHITE);
        btnHariIni.setFocusPainted(false);
        btnHariIni.addActionListener(e -> {
            txtTanggalPembelian.setText(LocalDate.now().toString());
            popup.setVisible(false);
        });

        pnlKalender.add(pnlHeader, BorderLayout.NORTH);
        pnlKalender.add(pnlHari, BorderLayout.CENTER);
        pnlKalender.add(btnHariIni, BorderLayout.SOUTH);

        popup.add(pnlKalender);
        perbaruiGrid.run();
        popup.show(pnlTanggalPembelian, 0, pnlTanggalPembelian.getHeight());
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

    private String formatRupiah(int nilai) {
        NumberFormat nf = NumberFormat.getInstance(Locale.forLanguageTag("id-ID"));
        return "Rp " + nf.format(nilai);
    }

    private void muatDropdown() {
        cmbPemasok.removeAllItems();
        for (Pemasok p : pemasokDAO.getAll()) {
            cmbPemasok.addItem(p);
        }

        cmbPengguna.removeAllItems();
        for (Pengguna pg : penggunaDAO.getAll()) {
            cmbPengguna.addItem(pg);
        }

        cmbBarang.removeAllItems();
        for (Barang b : barangDAO.getAll()) {
            cmbBarang.addItem(b);
        }
        pilihInfoBarang();
    }

    private void pilihInfoBarang() {
        Barang b = (Barang) cmbBarang.getSelectedItem();
        if (b != null) {
            txtHargaBeli.setText(String.valueOf(b.getHargaBeli()));
            for (int i = 0; i < cmbPemasok.getItemCount(); i++) {
                if (cmbPemasok.getItemAt(i).getIdPemasok() == b.getIdPemasok()) {
                    cmbPemasok.setSelectedIndex(i);
                    break;
                }
            }
            hitungTotalOtomatis();
        }
    }

    private void hitungTotalOtomatis() {
        try {
            int harga = Integer.parseInt(txtHargaBeli.getText().trim());
            int qty = (Integer) spnJumlah.getValue();
            if (harga >= 0 && qty > 0) {
                txtTotalBiaya.setText(String.valueOf(harga * qty));
            }
        } catch (NumberFormatException ignored) {
        }
    }

    private void pasangEvent() {
        btnKalender.addActionListener(e -> tampilkanPopupKalender());
        cmbBarang.addActionListener(e -> pilihInfoBarang());
        spnJumlah.addChangeListener(e -> hitungTotalOtomatis());

        txtHargaBeli.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                hitungTotalOtomatis();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                hitungTotalOtomatis();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                hitungTotalOtomatis();
            }
        });

        btnSimpan.addActionListener(e -> simpanData());
        btnHapus.addActionListener(e -> hapusData());
        btnBatal.addActionListener(e -> {
            muatDropdown();
            resetForm();
            tampilData("");
        });
        btnTelusuri.addActionListener(e -> tampilData(txtCari.getText().trim()));
        txtCari.addActionListener(e -> tampilData(txtCari.getText().trim()));

        tblPembelian.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                pilihBarisTabel();
            }
        });
    }

    private void tampilData(String keyword) {
        modelTabel.setRowCount(0);
        String kataKunci = keyword.toUpperCase().startsWith("PBL-")
                ? keyword.substring(4).replaceFirst("^0+(?!$)", "")
                : keyword;

        List<Pembelian> daftar = kataKunci.isEmpty() ? dao.getAll() : dao.cari(kataKunci);

        for (Pembelian pb : daftar) {
            String kodeFormat = String.format("PBL-%03d", pb.getIdPembelian());
            modelTabel.addRow(new Object[]{
                kodeFormat,
                pb.getTanggalPembelian(),
                pb.getNamaPemasok() != null ? pb.getNamaPemasok() : "-",
                pb.getNamaPengguna() != null ? pb.getNamaPengguna() : "-",
                formatRupiah(pb.getTotalBiaya())
            });
        }
    }

    private void resetForm() {
        txtIdPembelian.setText("");
        txtTanggalPembelian.setText(LocalDate.now().toString());
        if (cmbPengguna.getItemCount() > 0) {
            cmbPengguna.setSelectedIndex(0);
        }
        if (cmbBarang.getItemCount() > 0) {
            cmbBarang.setSelectedIndex(0);
            pilihInfoBarang();
        } else {
            txtHargaBeli.setText("");
            txtTotalBiaya.setText("");
        }
        spnJumlah.setValue(1);
        hitungTotalOtomatis();
        txtCari.setText("");
        tblPembelian.clearSelection();
        btnSimpan.setEnabled(true);
        btnHapus.setEnabled(false);
    }

    private void pilihBarisTabel() {
        int baris = tblPembelian.getSelectedRow();
        if (baris >= 0) {
            txtIdPembelian.setText(modelTabel.getValueAt(baris, 0).toString());
            txtTanggalPembelian.setText(modelTabel.getValueAt(baris, 1).toString());

            String namaPms = modelTabel.getValueAt(baris, 2).toString();
            for (int i = 0; i < cmbPemasok.getItemCount(); i++) {
                if (cmbPemasok.getItemAt(i).getNamaPemasok().equals(namaPms)) {
                    cmbPemasok.setSelectedIndex(i);
                    break;
                }
            }

            String namaPgn = modelTabel.getValueAt(baris, 3).toString();
            for (int i = 0; i < cmbPengguna.getItemCount(); i++) {
                if (cmbPengguna.getItemAt(i).getNamaLengkap().equals(namaPgn)) {
                    cmbPengguna.setSelectedIndex(i);
                    break;
                }
            }

            txtTotalBiaya.setText(modelTabel.getValueAt(baris, 4).toString().replaceAll("[^0-9]", ""));
            btnSimpan.setEnabled(false);
            btnHapus.setEnabled(true);
        }
    }

    private void simpanData() {
        String tgl = txtTanggalPembelian.getText().trim();
        if (tgl.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tanggal pembelian wajib diisi!");
            return;
        }
        try {
            Date.valueOf(tgl);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Format tanggal pembelian harus YYYY-MM-DD!");
            return;
        }

        Pemasok pms = (Pemasok) cmbPemasok.getSelectedItem();
        if (pms == null) {
            JOptionPane.showMessageDialog(this, "Pilih pemasok terlebih dahulu!");
            return;
        }

        Pengguna pgn = (Pengguna) cmbPengguna.getSelectedItem();
        if (pgn == null) {
            JOptionPane.showMessageDialog(this, "Pilih petugas pencatat terlebih dahulu!");
            return;
        }

        Barang brg = (Barang) cmbBarang.getSelectedItem();
        if (brg == null) {
            JOptionPane.showMessageDialog(this, "Pilih barang terlebih dahulu! (Isi Data Barang jika masih kosong)");
            return;
        }

        int hargaBeli, jumlah, totalBiaya;
        try {
            hargaBeli = Integer.parseInt(txtHargaBeli.getText().trim());
            totalBiaya = Integer.parseInt(txtTotalBiaya.getText().trim());
            if (hargaBeli < 0 || totalBiaya <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga beli dan total biaya harus berupa angka yang valid!");
            return;
        }

        try {
            spnJumlah.commitEdit();
            jumlah = (Integer) spnJumlah.getValue();
            if (jumlah <= 0) {
                throw new NumberFormatException();
            }
        } catch (ParseException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Jumlah beli minimal 1!");
            return;
        }

        Pembelian pb = new Pembelian(0, tgl, pms.getIdPemasok(), pms.getNamaPemasok(),
                pgn.getIdPengguna(), pgn.getNamaLengkap(), totalBiaya);

        if (dao.simpanTransaksi(pb, brg.getIdBarang(), jumlah, hargaBeli)) {
            JOptionPane.showMessageDialog(this,
                "Transaksi pembelian berhasil disimpan dan stok \"" + brg.getNamaBarang() + "\" bertambah +" + jumlah + ".");
            muatDropdown();
            resetForm();
            tampilData("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan transaksi pembelian.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusData() {
        if (txtIdPembelian.getText().isEmpty()) {
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus riwayat pembelian " + txtIdPembelian.getText() + "?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            int idAsli = Integer.parseInt(txtIdPembelian.getText().replaceAll("[^0-9]", ""));
            if (dao.hapus(idAsli)) {
                JOptionPane.showMessageDialog(this, "Riwayat pembelian berhasil dihapus.");
                resetForm();
                tampilData("");
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus riwayat pembelian.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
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
