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
import java.awt.print.PrinterException;
import java.text.NumberFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import peperba.dao.BarangDAO;
import peperba.dao.PenggunaDAO;
import peperba.dao.PenjualanDAO;
import peperba.model.Barang;
import peperba.model.DetailPenjualan;
import peperba.model.Pengguna;
import peperba.model.Penjualan;

public class PnlPenjualan extends javax.swing.JPanel {

    private final PenjualanDAO dao = new PenjualanDAO();
    private final BarangDAO barangDAO = new BarangDAO();
    private final PenggunaDAO penggunaDAO = new PenggunaDAO();
    private final List<DetailPenjualan> keranjang = new ArrayList<>();
    private DefaultTableModel modelKeranjang;
    private Pengguna penggunaAktif;

    private JTextField txtNoNota;
    private JPanel pnlTanggal;
    private JTextField txtTanggal;
    private JButton btnKalender;
    private JComboBox<Pengguna> cmbKasir;
    private JComboBox<Barang> cmbBarang;
    private JTextField txtHargaBarang;
    private JTextField txtSisaStok;
    private JSpinner spnJumlah;
    private JTextField txtSubtotal;

    private JButton btnTambah;
    private JButton btnEdit;
    private JButton btnHapus;
    private JButton btnReset;

    private JTable tblKeranjang;

    private JTextField txtTotalBelanja;
    private JTextField txtBayar;
    private JTextField txtKembalian;
    private JButton btnBayar;
    private JButton btnCetakTransaksi;

    private Penjualan transaksiTerakhir;

    public PnlPenjualan() {
        this(null);
    }

    public PnlPenjualan(Pengguna pengguna) {
        this.penggunaAktif = pengguna;
        initComponents();
        bangunTampilan();
        pasangEvent();
        muatDropdown();
        resetTransaksi();
    }

    private void bangunTampilan() {
        removeAll();
        setLayout(new BorderLayout(16, 16));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));

        JPanel pnlKiri = new JPanel(new BorderLayout(0, 8));
        pnlKiri.setBackground(Color.WHITE);
        pnlKiri.setPreferredSize(new Dimension(385, 0));
        pnlKiri.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));

        JPanel pnlHeaderToko = new JPanel(new GridLayout(2, 1, 0, 2));
        pnlHeaderToko.setOpaque(false);
        pnlHeaderToko.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(0, 0, 6, 0)
        ));

        JLabel lblNamaToko = new JLabel("WARUNG BI ICIH");
        lblNamaToko.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblNamaToko.setForeground(new Color(25, 111, 61));

        JLabel lblAlamatToko = new JLabel("Dusun Wage, Desa Cidahu, Cidahu, Kuningan, Jawa Barat");
        lblAlamatToko.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblAlamatToko.setForeground(new Color(108, 117, 125));

        pnlHeaderToko.add(lblNamaToko);
        pnlHeaderToko.add(lblAlamatToko);

        JPanel pnlInput = new JPanel(new GridBagLayout());
        pnlInput.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 2, 8);
        pnlInput.add(buatLabel("No. Nota / Transaksi"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 2, 0);
        pnlInput.add(buatLabel("Tanggal Transaksi"), gbc);

        txtNoNota = new JTextField();
        txtNoNota.setEditable(false);
        txtNoNota.setBackground(new Color(245, 246, 248));
        txtNoNota.setFont(new Font("Segoe UI", Font.BOLD, 12));
        txtNoNota.setPreferredSize(new Dimension(0, 28));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 6, 8);
        pnlInput.add(txtNoNota, gbc);

        pnlTanggal = new JPanel(new BorderLayout());
        pnlTanggal.setPreferredSize(new Dimension(0, 28));
        pnlTanggal.setBackground(Color.WHITE);
        pnlTanggal.setBorder(BorderFactory.createLineBorder(new Color(160, 168, 176), 1));

        txtTanggal = new JTextField();
        txtTanggal.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtTanggal.setBackground(Color.WHITE);
        txtTanggal.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 6));

        btnKalender = new JButton(buatIkonKalender()) {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(getModel().isRollover() ? new Color(210, 216, 222) : new Color(226, 230, 234));
                g.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };
        btnKalender.setPreferredSize(new Dimension(32, 26));
        btnKalender.setContentAreaFilled(false);
        btnKalender.setFocusPainted(false);
        btnKalender.setBorder(BorderFactory.createMatteBorder(0, 1, 0, 0, new Color(160, 168, 176)));
        btnKalender.setCursor(new Cursor(Cursor.HAND_CURSOR));

        pnlTanggal.add(txtTanggal, BorderLayout.CENTER);
        pnlTanggal.add(btnKalender, BorderLayout.EAST);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 6, 0);
        pnlInput.add(pnlTanggal, gbc);

        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 2, 0);
        pnlInput.add(buatLabel("Kasir / Petugas *"), gbc);

        cmbKasir = new JComboBox<>();
        cmbKasir.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cmbKasir.setPreferredSize(new Dimension(0, 28));
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 6, 0);
        pnlInput.add(cmbKasir, gbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 2, 0);
        pnlInput.add(buatLabel("Pilih Barang *"), gbc);

        cmbBarang = new JComboBox<>();
        cmbBarang.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cmbBarang.setPreferredSize(new Dimension(0, 28));
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 6, 0);
        pnlInput.add(cmbBarang, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 2, 8);
        pnlInput.add(buatLabel("Harga Barang (Rp)"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 2, 0);
        pnlInput.add(buatLabel("Sisa Stok"), gbc);

        txtHargaBarang = new JTextField();
        txtHargaBarang.setEditable(false);
        txtHargaBarang.setBackground(new Color(245, 246, 248));
        txtHargaBarang.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtHargaBarang.setPreferredSize(new Dimension(0, 28));
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 6, 8);
        pnlInput.add(txtHargaBarang, gbc);

        txtSisaStok = new JTextField();
        txtSisaStok.setEditable(false);
        txtSisaStok.setBackground(new Color(245, 246, 248));
        txtSisaStok.setFont(new Font("Segoe UI", Font.BOLD, 12));
        txtSisaStok.setPreferredSize(new Dimension(0, 28));
        gbc.gridx = 1;
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 6, 0);
        pnlInput.add(txtSisaStok, gbc);

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.insets = new Insets(0, 0, 2, 8);
        pnlInput.add(buatLabel("Jumlah Beli *"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 8;
        gbc.insets = new Insets(0, 0, 2, 0);
        pnlInput.add(buatLabel("Subtotal (Rp)"), gbc);

        spnJumlah = new JSpinner(new SpinnerNumberModel(1, 1, 999999, 1));
        spnJumlah.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        spnJumlah.setPreferredSize(new Dimension(0, 28));
        JSpinner.DefaultEditor editorJumlah = (JSpinner.DefaultEditor) spnJumlah.getEditor();
        editorJumlah.getTextField().setHorizontalAlignment(SwingConstants.LEFT);
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.insets = new Insets(0, 0, 8, 8);
        pnlInput.add(spnJumlah, gbc);

        txtSubtotal = new JTextField();
        txtSubtotal.setEditable(false);
        txtSubtotal.setBackground(new Color(245, 246, 248));
        txtSubtotal.setFont(new Font("Segoe UI", Font.BOLD, 12));
        txtSubtotal.setForeground(new Color(25, 111, 61));
        txtSubtotal.setPreferredSize(new Dimension(0, 28));
        gbc.gridx = 1;
        gbc.gridy = 9;
        gbc.insets = new Insets(0, 0, 8, 0);
        pnlInput.add(txtSubtotal, gbc);

        JPanel pnlTombolItem = new JPanel(new GridLayout(2, 2, 8, 6));
        pnlTombolItem.setOpaque(false);

        btnTambah = buatTombol("Tambah", new Color(25, 111, 61));
        btnEdit = buatTombol("Edit", new Color(41, 128, 185));
        btnHapus = buatTombol("Hapus", new Color(192, 57, 43));
        btnReset = buatTombol("Reset", new Color(108, 117, 125));

        pnlTombolItem.add(btnTambah);
        pnlTombolItem.add(btnEdit);
        pnlTombolItem.add(btnHapus);
        pnlTombolItem.add(btnReset);

        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.gridy = 10;
        gbc.insets = new Insets(0, 0, 0, 0);
        pnlInput.add(pnlTombolItem, gbc);

        JPanel pnlWadahForm = new JPanel(new BorderLayout());
        pnlWadahForm.setBackground(Color.WHITE);
        pnlWadahForm.add(pnlInput, BorderLayout.NORTH);

        JScrollPane scrollForm = new JScrollPane(pnlWadahForm);
        scrollForm.setBorder(null);
        scrollForm.getViewport().setBackground(Color.WHITE);
        scrollForm.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        JLabel lblInfo = new JLabel("<html><body style='color:#6c757d;font-size:10px;'>Pilih barang lalu klik <b>Tambah</b> ke keranjang. Klik baris keranjang untuk <b>Edit</b>/<b>Hapus</b>.</body></html>");

        pnlKiri.add(pnlHeaderToko, BorderLayout.NORTH);
        pnlKiri.add(scrollForm, BorderLayout.CENTER);
        pnlKiri.add(lblInfo, BorderLayout.SOUTH);

        JPanel pnlKanan = new JPanel(new BorderLayout(0, 14));
        pnlKanan.setBackground(Color.WHITE);
        pnlKanan.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(16, 18, 16, 18)
        ));

        JPanel pnlHeaderKeranjang = new JPanel(new BorderLayout());
        pnlHeaderKeranjang.setOpaque(false);

        JLabel lblJudulKeranjang = new JLabel("Keranjang Belanjaan Pelanggan");
        lblJudulKeranjang.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblJudulKeranjang.setForeground(new Color(33, 37, 41));

        pnlHeaderKeranjang.add(lblJudulKeranjang, BorderLayout.WEST);

        modelKeranjang = new DefaultTableModel(
            new Object[][]{},
            new String[]{"Kode Barang", "Nama Barang", "Harga Barang", "Jumlah", "Subtotal"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblKeranjang = new JTable(modelKeranjang);
        tblKeranjang.setRowHeight(30);
        tblKeranjang.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblKeranjang.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblKeranjang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        tblKeranjang.getColumnModel().getColumn(0).setMinWidth(100);
        tblKeranjang.getColumnModel().getColumn(0).setMaxWidth(115);
        tblKeranjang.getColumnModel().getColumn(3).setMaxWidth(80);

        DefaultTableCellRenderer rataKanan = new DefaultTableCellRenderer();
        rataKanan.setHorizontalAlignment(SwingConstants.RIGHT);
        tblKeranjang.getColumnModel().getColumn(2).setCellRenderer(rataKanan);
        tblKeranjang.getColumnModel().getColumn(4).setCellRenderer(rataKanan);

        DefaultTableCellRenderer rataTengah = new DefaultTableCellRenderer();
        rataTengah.setHorizontalAlignment(SwingConstants.CENTER);
        tblKeranjang.getColumnModel().getColumn(3).setCellRenderer(rataTengah);

        JScrollPane scrollKeranjang = new JScrollPane(tblKeranjang);
        scrollKeranjang.getViewport().setBackground(Color.WHITE);

        JPanel pnlPembayaran = new JPanel(new GridBagLayout());
        pnlPembayaran.setBackground(new Color(248, 249, 250));
        pnlPembayaran.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));

        GridBagConstraints gbp = new GridBagConstraints();
        gbp.fill = GridBagConstraints.HORIZONTAL;
        gbp.insets = new Insets(4, 6, 4, 6);

        gbp.gridx = 0;
        gbp.gridy = 0;
        gbp.weightx = 0.0;
        pnlPembayaran.add(buatLabel("Total Belanja"), gbp);

        txtTotalBelanja = new JTextField("Rp 0");
        txtTotalBelanja.setEditable(false);
        txtTotalBelanja.setBackground(new Color(233, 236, 239));
        txtTotalBelanja.setFont(new Font("Segoe UI", Font.BOLD, 16));
        txtTotalBelanja.setForeground(new Color(33, 37, 41));
        txtTotalBelanja.setHorizontalAlignment(SwingConstants.RIGHT);
        txtTotalBelanja.setPreferredSize(new Dimension(180, 34));
        gbp.gridx = 1;
        gbp.gridy = 0;
        gbp.weightx = 0.5;
        pnlPembayaran.add(txtTotalBelanja, gbp);

        gbp.gridx = 2;
        gbp.gridy = 0;
        gbp.weightx = 0.0;
        pnlPembayaran.add(buatLabel("Kembalian"), gbp);

        txtKembalian = new JTextField("Rp 0");
        txtKembalian.setEditable(false);
        txtKembalian.setBackground(new Color(233, 236, 239));
        txtKembalian.setFont(new Font("Segoe UI", Font.BOLD, 16));
        txtKembalian.setForeground(new Color(25, 111, 61));
        txtKembalian.setHorizontalAlignment(SwingConstants.RIGHT);
        txtKembalian.setPreferredSize(new Dimension(180, 34));
        gbp.gridx = 3;
        gbp.gridy = 0;
        gbp.weightx = 0.5;
        pnlPembayaran.add(txtKembalian, gbp);

        gbp.gridx = 0;
        gbp.gridy = 1;
        gbp.weightx = 0.0;
        pnlPembayaran.add(buatLabel("Bayar Tunai (Rp) *"), gbp);

        txtBayar = new JTextField();
        txtBayar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        txtBayar.setHorizontalAlignment(SwingConstants.RIGHT);
        txtBayar.setPreferredSize(new Dimension(180, 34));
        gbp.gridx = 1;
        gbp.gridy = 1;
        gbp.weightx = 0.5;
        pnlPembayaran.add(txtBayar, gbp);

        JPanel pnlAksiBayar = new JPanel(new GridLayout(1, 2, 10, 0));
        pnlAksiBayar.setOpaque(false);

        btnBayar = buatTombol("Bayar & Simpan", new Color(25, 111, 61));
        btnBayar.setPreferredSize(new Dimension(0, 34));

        btnCetakTransaksi = buatTombol("Cetak Transaksi", new Color(41, 128, 185));
        btnCetakTransaksi.setPreferredSize(new Dimension(0, 34));

        pnlAksiBayar.add(btnBayar);
        pnlAksiBayar.add(btnCetakTransaksi);

        gbp.gridx = 2;
        gbp.gridwidth = 2;
        gbp.gridy = 1;
        gbp.weightx = 0.5;
        pnlPembayaran.add(pnlAksiBayar, gbp);

        pnlKanan.add(pnlHeaderKeranjang, BorderLayout.NORTH);
        pnlKanan.add(scrollKeranjang, BorderLayout.CENTER);
        pnlKanan.add(pnlPembayaran, BorderLayout.SOUTH);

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
            String teks = txtTanggal.getText().trim();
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

                if (kandidat.equals(tanggalTerpilih) && !txtTanggal.getText().trim().isEmpty()) {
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
                    txtTanggal.setText(kandidat.toString());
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
            txtTanggal.setText(LocalDate.now().toString());
            popup.setVisible(false);
        });

        pnlKalender.add(pnlHeader, BorderLayout.NORTH);
        pnlKalender.add(pnlHari, BorderLayout.CENTER);
        pnlKalender.add(btnHariIni, BorderLayout.SOUTH);

        popup.add(pnlKalender);
        perbaruiGrid.run();
        popup.show(pnlTanggal, 0, pnlTanggal.getHeight());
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
        btn.setPreferredSize(new Dimension(0, 30));
        return btn;
    }

    private String formatRupiah(int nilai) {
        NumberFormat nf = NumberFormat.getInstance(Locale.forLanguageTag("id-ID"));
        return "Rp " + nf.format(nilai);
    }

    private void muatDropdown() {
        cmbKasir.removeAllItems();
        int indexTerpilih = -1;
        List<Pengguna> daftarPengguna = penggunaDAO.getAll();
        for (int i = 0; i < daftarPengguna.size(); i++) {
            Pengguna pg = daftarPengguna.get(i);
            cmbKasir.addItem(pg);
            if (penggunaAktif != null && pg.getIdPengguna() == penggunaAktif.getIdPengguna()) {
                indexTerpilih = i;
            }
        }
        if (indexTerpilih >= 0) {
            cmbKasir.setSelectedIndex(indexTerpilih);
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
            txtHargaBarang.setText(formatRupiah(b.getHargaJual()));
            txtSisaStok.setText(String.valueOf(b.getStok()));
            if (b.getStok() <= 5) {
                txtSisaStok.setForeground(new Color(192, 57, 43));
            } else {
                txtSisaStok.setForeground(new Color(25, 111, 61));
            }
            hitungSubtotalOtomatis();
        } else {
            txtHargaBarang.setText("Rp 0");
            txtSisaStok.setText("0");
            txtSubtotal.setText("Rp 0");
        }
    }

    private void hitungSubtotalOtomatis() {
        Barang b = (Barang) cmbBarang.getSelectedItem();
        if (b != null) {
            int qty = (Integer) spnJumlah.getValue();
            int sub = b.getHargaJual() * Math.max(qty, 0);
            txtSubtotal.setText(formatRupiah(sub));
        }
    }

    private int hitungTotalBelanja() {
        int total = 0;
        for (DetailPenjualan item : keranjang) {
            total += item.getSubtotal();
        }
        return total;
    }

    private void perbaruiRingkasanBayar() {
        int total = hitungTotalBelanja();
        txtTotalBelanja.setText(formatRupiah(total));

        String teksBayar = txtBayar.getText().trim().replaceAll("[^0-9]", "");
        if (teksBayar.isEmpty()) {
            txtKembalian.setText("Rp 0");
            txtKembalian.setForeground(new Color(25, 111, 61));
            return;
        }

        try {
            int bayar = Integer.parseInt(teksBayar);
            int selisih = bayar - total;
            if (selisih < 0) {
                txtKembalian.setText("-" + formatRupiah(Math.abs(selisih)));
                txtKembalian.setForeground(new Color(192, 57, 43));
            } else {
                txtKembalian.setText(formatRupiah(selisih));
                txtKembalian.setForeground(new Color(25, 111, 61));
            }
        } catch (NumberFormatException e) {
            txtKembalian.setText("Rp 0");
        }
    }

    private void pasangEvent() {
        btnKalender.addActionListener(e -> tampilkanPopupKalender());
        cmbBarang.addActionListener(e -> pilihInfoBarang());
        spnJumlah.addChangeListener(e -> hitungSubtotalOtomatis());

        btnTambah.addActionListener(e -> tambahKeKeranjang());
        btnEdit.addActionListener(e -> editItemKeranjang());
        btnHapus.addActionListener(e -> hapusItemKeranjang());
        btnReset.addActionListener(e -> resetTransaksi());

        txtBayar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                perbaruiRingkasanBayar();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                perbaruiRingkasanBayar();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                perbaruiRingkasanBayar();
            }
        });

        btnBayar.addActionListener(e -> prosesBayarSimpan());
        btnCetakTransaksi.addActionListener(e -> cetakNotaTransaksi());

        tblKeranjang.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                pilihBarisKeranjang();
            }
        });
    }

    private void muatTabelKeranjang() {
        modelKeranjang.setRowCount(0);
        for (DetailPenjualan d : keranjang) {
            modelKeranjang.addRow(new Object[]{
                String.format("BRG-%03d", d.getIdBarang()),
                d.getNamaBarang(),
                formatRupiah(d.getHargaSatuan()),
                d.getJumlahBeli(),
                formatRupiah(d.getSubtotal())
            });
        }
        perbaruiRingkasanBayar();
    }

    private void tambahKeKeranjang() {
        Barang b = (Barang) cmbBarang.getSelectedItem();
        if (b == null) {
            JOptionPane.showMessageDialog(this, "Pilih barang terlebih dahulu!");
            return;
        }

        int qty;
        try {
            spnJumlah.commitEdit();
            qty = (Integer) spnJumlah.getValue();
        } catch (ParseException e) {
            qty = 0;
        }

        if (qty <= 0) {
            JOptionPane.showMessageDialog(this, "Jumlah beli harus lebih dari 0!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            spnJumlah.requestFocus();
            return;
        }

        int indexAda = -1;
        int qtySudahDiKeranjang = 0;
        for (int i = 0; i < keranjang.size(); i++) {
            if (keranjang.get(i).getIdBarang() == b.getIdBarang()) {
                indexAda = i;
                qtySudahDiKeranjang = keranjang.get(i).getJumlahBeli();
                break;
            }
        }

        if (qtySudahDiKeranjang + qty > b.getStok()) {
            JOptionPane.showMessageDialog(this,
                "Jumlah beli melebihi stok yang tersedia! (Sisa stok: " + b.getStok() + ")",
                "Stok Tidak Cukup", JOptionPane.WARNING_MESSAGE);
            spnJumlah.requestFocus();
            return;
        }

        if (indexAda >= 0) {
            DetailPenjualan existing = keranjang.get(indexAda);
            int qtyBaru = existing.getJumlahBeli() + qty;
            existing.setJumlahBeli(qtyBaru);
            existing.setSubtotal(qtyBaru * b.getHargaJual());
        } else {
            keranjang.add(new DetailPenjualan(
                0,
                0,
                b.getIdBarang(),
                b.getNamaBarang(),
                b.getHargaJual(),
                qty,
                qty * b.getHargaJual()
            ));
        }

        muatTabelKeranjang();
        spnJumlah.setValue(1);
        hitungSubtotalOtomatis();
        tblKeranjang.clearSelection();
        btnEdit.setEnabled(false);
        btnHapus.setEnabled(false);
    }

    private void pilihBarisKeranjang() {
        int baris = tblKeranjang.getSelectedRow();
        if (baris >= 0 && baris < keranjang.size()) {
            DetailPenjualan d = keranjang.get(baris);
            for (int i = 0; i < cmbBarang.getItemCount(); i++) {
                if (cmbBarang.getItemAt(i).getIdBarang() == d.getIdBarang()) {
                    cmbBarang.setSelectedIndex(i);
                    break;
                }
            }
            spnJumlah.setValue(d.getJumlahBeli());
            hitungSubtotalOtomatis();
            btnEdit.setEnabled(true);
            btnHapus.setEnabled(true);
        }
    }

    private void editItemKeranjang() {
        int baris = tblKeranjang.getSelectedRow();
        if (baris < 0 || baris >= keranjang.size()) {
            return;
        }

        Barang barangBaru = (Barang) cmbBarang.getSelectedItem();
        if (barangBaru == null) {
            JOptionPane.showMessageDialog(this, "Pilih barang terlebih dahulu!");
            return;
        }

        int qtyBaru;
        try {
            spnJumlah.commitEdit();
            qtyBaru = (Integer) spnJumlah.getValue();
        } catch (ParseException e) {
            qtyBaru = 0;
        }

        if (qtyBaru <= 0) {
            JOptionPane.showMessageDialog(this, "Jumlah beli harus lebih dari 0!");
            spnJumlah.requestFocus();
            return;
        }

        int indexDuplikat = -1;
        int qtyDuplikat = 0;
        for (int i = 0; i < keranjang.size(); i++) {
            if (i != baris && keranjang.get(i).getIdBarang() == barangBaru.getIdBarang()) {
                indexDuplikat = i;
                qtyDuplikat = keranjang.get(i).getJumlahBeli();
                break;
            }
        }

        int totalQtyBarangBaru = qtyBaru + qtyDuplikat;
        if (totalQtyBarangBaru > barangBaru.getStok()) {
            JOptionPane.showMessageDialog(this,
                "Jumlah beli melebihi stok yang tersedia! (Sisa stok: " + barangBaru.getStok() + ")",
                "Stok Tidak Cukup", JOptionPane.WARNING_MESSAGE);
            spnJumlah.requestFocus();
            return;
        }

        DetailPenjualan itemDiedit = keranjang.get(baris);
        if (indexDuplikat >= 0) {
            DetailPenjualan itemKembar = keranjang.get(indexDuplikat);
            itemKembar.setJumlahBeli(totalQtyBarangBaru);
            itemKembar.setHargaSatuan(barangBaru.getHargaJual());
            itemKembar.setSubtotal(totalQtyBarangBaru * barangBaru.getHargaJual());
            keranjang.remove(baris);
        } else {
            itemDiedit.setIdBarang(barangBaru.getIdBarang());
            itemDiedit.setNamaBarang(barangBaru.getNamaBarang());
            itemDiedit.setHargaSatuan(barangBaru.getHargaJual());
            itemDiedit.setJumlahBeli(qtyBaru);
            itemDiedit.setSubtotal(qtyBaru * barangBaru.getHargaJual());
        }

        muatTabelKeranjang();
        spnJumlah.setValue(1);
        hitungSubtotalOtomatis();
        tblKeranjang.clearSelection();
        btnEdit.setEnabled(false);
        btnHapus.setEnabled(false);
    }

    private void hapusItemKeranjang() {
        int baris = tblKeranjang.getSelectedRow();
        if (baris >= 0 && baris < keranjang.size()) {
            keranjang.remove(baris);
            muatTabelKeranjang();
            tblKeranjang.clearSelection();
            btnEdit.setEnabled(false);
            btnHapus.setEnabled(false);
        }
    }

    private void resetTransaksi() {
        txtNoNota.setText(String.format("PJL-%03d", dao.getNextIdPenjualan()));
        txtTanggal.setText(LocalDate.now().toString());
        keranjang.clear();
        muatDropdown();
        muatTabelKeranjang();
        spnJumlah.setValue(1);
        hitungSubtotalOtomatis();
        txtBayar.setText("");
        txtKembalian.setText("Rp 0");
        tblKeranjang.clearSelection();
        btnEdit.setEnabled(false);
        btnHapus.setEnabled(false);
    }

    private void prosesBayarSimpan() {
        if (keranjang.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keranjang belanjaan masih kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String tgl = txtTanggal.getText().trim();
        try {
            LocalDate.parse(tgl);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Format tanggal transaksi harus YYYY-MM-DD!");
            return;
        }

        Pengguna kasir = (Pengguna) cmbKasir.getSelectedItem();
        if (kasir == null) {
            JOptionPane.showMessageDialog(this, "Pilih kasir yang bertugas terlebih dahulu!");
            return;
        }

        int totalBelanja = hitungTotalBelanja();
        String teksBayar = txtBayar.getText().trim().replaceAll("[^0-9]", "");
        if (teksBayar.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan jumlah uang tunai pembayaran!");
            txtBayar.requestFocus();
            return;
        }

        int bayar;
        try {
            bayar = Integer.parseInt(teksBayar);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nominal pembayaran tidak valid!");
            txtBayar.requestFocus();
            return;
        }

        if (bayar < totalBelanja) {
            JOptionPane.showMessageDialog(this, "Pembayaran kurang!", "Peringatan Pembayaran", JOptionPane.WARNING_MESSAGE);
            txtBayar.requestFocus();
            return;
        }

        int kembalian = bayar - totalBelanja;

        Penjualan pj = new Penjualan(0, tgl, totalBelanja, bayar, kembalian, kasir.getIdPengguna(), kasir.getNamaLengkap());
        pj.setDaftarDetail(new ArrayList<>(keranjang));

        int idTersimpan = dao.simpanTransaksi(pj);
        if (idTersimpan > 0) {
            pj.setIdPenjualan(idTersimpan);
            transaksiTerakhir = pj;

            JOptionPane.showMessageDialog(this,
                "Transaksi penjualan " + String.format("PJL-%03d", idTersimpan) + " berhasil disimpan!\n"
                + "Kembalian: " + formatRupiah(kembalian));

            resetTransaksi();
        } else {
            JOptionPane.showMessageDialog(this,
                "Gagal menyimpan transaksi penjualan. Perubahan dibatalkan dan stok tidak berubah.",
                "Kesalahan Transaksi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cetakNotaTransaksi() {
        if (transaksiTerakhir == null) {
            JOptionPane.showMessageDialog(this,
                "Belum ada transaksi yang baru disimpan untuk dicetak. Silakan klik Bayar & Simpan terlebih dahulu.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("            WARUNG BI ICIH              \n");
        sb.append("  Dusun Wage, Desa Cidahu, Kuningan     \n");
        sb.append("========================================\n");
        sb.append("No. Nota : ").append(String.format("PJL-%03d", transaksiTerakhir.getIdPenjualan())).append("\n");
        sb.append("Tanggal  : ").append(transaksiTerakhir.getTanggalPenjualan()).append(" ")
          .append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm"))).append("\n");
        sb.append("Kasir    : ").append(transaksiTerakhir.getNamaPengguna()).append("\n");
        sb.append("----------------------------------------\n");

        for (DetailPenjualan d : transaksiTerakhir.getDaftarDetail()) {
            sb.append(d.getNamaBarang()).append("\n");
            sb.append(String.format("  %d x %s = %s\n",
                d.getJumlahBeli(),
                formatRupiah(d.getHargaSatuan()),
                formatRupiah(d.getSubtotal())));
        }

        sb.append("----------------------------------------\n");
        sb.append(String.format("TOTAL     : %s\n", formatRupiah(transaksiTerakhir.getTotalHarga())));
        sb.append(String.format("TUNAI     : %s\n", formatRupiah(transaksiTerakhir.getBayar())));
        sb.append(String.format("KEMBALIAN : %s\n", formatRupiah(transaksiTerakhir.getKembalian())));
        sb.append("========================================\n");
        sb.append("    Terima Kasih Atas Kunjungan Anda    \n");

        JTextArea areaStruk = new JTextArea(sb.toString());
        areaStruk.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaStruk.setEditable(false);
        areaStruk.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Nota Penjualan - Warung Bi Icih");
        dialog.setLayout(new BorderLayout(8, 8));
        dialog.add(new JScrollPane(areaStruk), BorderLayout.CENTER);

        JPanel pnlTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnPrint = new JButton("Print Nota");
        btnPrint.setBackground(new Color(25, 111, 61));
        btnPrint.setForeground(Color.WHITE);
        btnPrint.addActionListener(e -> {
            try {
                areaStruk.print();
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(dialog, "Gagal mencetak nota: " + ex.getMessage());
            }
        });

        JButton btnTutup = new JButton("Tutup");
        btnTutup.addActionListener(e -> dialog.dispose());

        pnlTombol.add(btnPrint);
        pnlTombol.add(btnTutup);
        dialog.add(pnlTombol, BorderLayout.SOUTH);

        dialog.setSize(370, 460);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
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
