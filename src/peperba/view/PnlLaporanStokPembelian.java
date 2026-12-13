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
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.print.PrinterException;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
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
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import peperba.dao.KategoriDAO;
import peperba.dao.LaporanDAO;
import peperba.dao.PemasokDAO;
import peperba.model.Kategori;
import peperba.model.Pemasok;
import peperba.model.Pembelian;

public class PnlLaporanStokPembelian extends javax.swing.JPanel {
    private final LaporanDAO laporanDAO = new LaporanDAO();
    private final KategoriDAO kategoriDAO = new KategoriDAO();
    private final PemasokDAO pemasokDAO = new PemasokDAO();

    private JTextField txtCariStok;
    private JComboBox<Kategori> cmbKategoriStok;
    private JComboBox<Pemasok> cmbPemasokStok;
    private JButton btnTelusuriStok;
    private JButton btnCetakStok;
    private JLabel lblPeringatanStok;
    private DefaultTableModel modelStok;
    private JTable tblStok;

    private JComboBox<Pemasok> cmbPemasokBeli;
    private JPanel pnlTglAwal;
    private JTextField txtTglAwal;
    private JButton btnKalenderAwal;
    private JPanel pnlTglAkhir;
    private JTextField txtTglAkhir;
    private JButton btnKalenderAkhir;
    private JButton btnFilterBeli;
    private JButton btnCetakBeli;
    private JLabel lblTotalBeli;
    private DefaultTableModel modelBeli;
    private JTable tblBeli;

    public PnlLaporanStokPembelian() {
        initComponents();
        bangunTampilan();
        pasangEvent();
        muatFilterDropdown();
        setPeriodeDefault();
        muatLaporanStok();
        muatLaporanPembelian();
    }

    private void bangunTampilan() {
        removeAll();
        setLayout(new BorderLayout(14, 14));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel pnlAtasStok = new JPanel(new BorderLayout(0, 10));
        pnlAtasStok.setBackground(Color.WHITE);
        pnlAtasStok.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(14, 16, 14, 16)
        ));

        JPanel pnlHeaderStok = new JPanel(new BorderLayout());
        pnlHeaderStok.setOpaque(false);

        JLabel lblJudulStok = new JLabel("Laporan Ketersediaan Stok & Kedaluwarsa");
        lblJudulStok.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblJudulStok.setForeground(new Color(33, 37, 41));

        lblPeringatanStok = new JLabel("");
        lblPeringatanStok.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblPeringatanStok.setForeground(new Color(192, 57, 43));

        pnlHeaderStok.add(lblJudulStok, BorderLayout.WEST);
        pnlHeaderStok.add(lblPeringatanStok, BorderLayout.EAST);

        JPanel pnlFilterStok = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        pnlFilterStok.setOpaque(false);

        txtCariStok = new JTextField(14);
        txtCariStok.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtCariStok.setPreferredSize(new Dimension(160, 30));

        cmbKategoriStok = new JComboBox<>();
        cmbKategoriStok.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cmbKategoriStok.setPreferredSize(new Dimension(150, 30));

        cmbPemasokStok = new JComboBox<>();
        cmbPemasokStok.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cmbPemasokStok.setPreferredSize(new Dimension(150, 30));

        btnTelusuriStok = buatTombol("Telusuri", new Color(25, 111, 61));
        btnCetakStok = buatTombol("Cetak Laporan Stok", new Color(41, 128, 185));

        pnlFilterStok.add(new JLabel("Cari:"));
        pnlFilterStok.add(txtCariStok);
        pnlFilterStok.add(new JLabel("Kategori:"));
        pnlFilterStok.add(cmbKategoriStok);
        pnlFilterStok.add(new JLabel("Pemasok:"));
        pnlFilterStok.add(cmbPemasokStok);
        pnlFilterStok.add(btnTelusuriStok);
        pnlFilterStok.add(btnCetakStok);

        JPanel pnlTopWrapperStok = new JPanel(new BorderLayout(0, 8));
        pnlTopWrapperStok.setOpaque(false);
        pnlTopWrapperStok.add(pnlHeaderStok, BorderLayout.NORTH);
        pnlTopWrapperStok.add(pnlFilterStok, BorderLayout.CENTER);

        modelStok = new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID Barang", "Nama Barang", "Kategori Barang", "Pemasok", "Sisa Stok", "Tanggal Kedaluwarsa", "Status Peringatan"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblStok = new JTable(modelStok);
        tblStok.setRowHeight(26);
        tblStok.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblStok.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblStok.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer rataTengah = new DefaultTableCellRenderer();
        rataTengah.setHorizontalAlignment(SwingConstants.CENTER);
        tblStok.getColumnModel().getColumn(4).setCellRenderer(rataTengah);
        tblStok.getColumnModel().getColumn(5).setCellRenderer(rataTengah);

        pnlAtasStok.add(pnlTopWrapperStok, BorderLayout.NORTH);
        pnlAtasStok.add(new JScrollPane(tblStok), BorderLayout.CENTER);

        JPanel pnlBawahBeli = new JPanel(new BorderLayout(0, 10));
        pnlBawahBeli.setBackground(Color.WHITE);
        pnlBawahBeli.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(14, 16, 14, 16)
        ));

        JPanel pnlHeaderBeli = new JPanel(new BorderLayout());
        pnlHeaderBeli.setOpaque(false);

        JLabel lblJudulBeli = new JLabel("Laporan Riwayat Transaksi & Rekapitulasi Pembelian dari Agen");
        lblJudulBeli.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblJudulBeli.setForeground(new Color(33, 37, 41));

        lblTotalBeli = new JLabel("Total Pengeluaran Pembelian: Rp 0");
        lblTotalBeli.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTotalBeli.setForeground(new Color(25, 111, 61));

        pnlHeaderBeli.add(lblJudulBeli, BorderLayout.WEST);
        pnlHeaderBeli.add(lblTotalBeli, BorderLayout.EAST);

        JPanel pnlFilterBeli = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        pnlFilterBeli.setOpaque(false);

        cmbPemasokBeli = new JComboBox<>();
        cmbPemasokBeli.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cmbPemasokBeli.setPreferredSize(new Dimension(160, 30));

        txtTglAwal = new JTextField();
        btnKalenderAwal = buatTombolKalender();
        pnlTglAwal = buatInputTanggal(txtTglAwal, btnKalenderAwal);

        txtTglAkhir = new JTextField();
        btnKalenderAkhir = buatTombolKalender();
        pnlTglAkhir = buatInputTanggal(txtTglAkhir, btnKalenderAkhir);

        btnFilterBeli = buatTombol("Tampilkan", new Color(25, 111, 61));
        btnCetakBeli = buatTombol("Cetak Rekapitulasi Pembelian", new Color(211, 84, 0));

        pnlFilterBeli.add(new JLabel("Pemasok:"));
        pnlFilterBeli.add(cmbPemasokBeli);
        pnlFilterBeli.add(new JLabel("Rentang Tanggal:"));
        pnlFilterBeli.add(pnlTglAwal);
        pnlFilterBeli.add(new JLabel("sampai"));
        pnlFilterBeli.add(pnlTglAkhir);
        pnlFilterBeli.add(btnFilterBeli);
        pnlFilterBeli.add(btnCetakBeli);

        JPanel pnlTopWrapperBeli = new JPanel(new BorderLayout(0, 8));
        pnlTopWrapperBeli.setOpaque(false);
        pnlTopWrapperBeli.add(pnlHeaderBeli, BorderLayout.NORTH);
        pnlTopWrapperBeli.add(pnlFilterBeli, BorderLayout.CENTER);

        modelBeli = new DefaultTableModel(
            new Object[][]{},
            new String[]{"No. Transaksi", "Tanggal Pembelian", "Pemasok", "Pemilik / Petugas", "Total Biaya"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblBeli = new JTable(modelBeli);
        tblBeli.setRowHeight(26);
        tblBeli.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblBeli.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblBeli.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer rataKanan = new DefaultTableCellRenderer();
        rataKanan.setHorizontalAlignment(SwingConstants.RIGHT);
        tblBeli.getColumnModel().getColumn(4).setCellRenderer(rataKanan);

        pnlBawahBeli.add(pnlTopWrapperBeli, BorderLayout.NORTH);
        pnlBawahBeli.add(new JScrollPane(tblBeli), BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, pnlAtasStok, pnlBawahBeli);
        splitPane.setResizeWeight(0.5);
        splitPane.setDividerSize(8);

        add(splitPane, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    private JPanel buatInputTanggal(JTextField txt, JButton btn) {
        JPanel pnl = new JPanel(new BorderLayout());
        pnl.setPreferredSize(new Dimension(130, 30));
        pnl.setBackground(Color.WHITE);
        pnl.setBorder(BorderFactory.createLineBorder(new Color(160, 168, 176), 1));

        txt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txt.setBackground(Color.WHITE);
        txt.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 4));

        pnl.add(txt, BorderLayout.CENTER);
        pnl.add(btn, BorderLayout.EAST);
        return pnl;
    }

    private JButton buatTombolKalender() {
        JButton btn = new JButton(buatIkonKalender()) {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(getModel().isRollover() ? new Color(210, 216, 222) : new Color(226, 230, 234));
                g.fillRect(0, 0, getWidth(), getHeight());
                super.paintComponent(g);
            }
        };
        btn.setPreferredSize(new Dimension(30, 28));
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createMatteBorder(0, 1, 0, 0, new Color(160, 168, 176)));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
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

    private void tampilkanPopupKalender(JPanel anchor, JTextField target) {
        JPopupMenu popup = new JPopupMenu();
        popup.setBorder(BorderFactory.createLineBorder(new Color(180, 186, 192)));

        LocalDate awal;
        try {
            String teks = target.getText().trim();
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

                if (kandidat.equals(tanggalTerpilih)) {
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
                    target.setText(kandidat.toString());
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

        pnlKalender.add(pnlHeader, BorderLayout.NORTH);
        pnlKalender.add(pnlHari, BorderLayout.CENTER);

        popup.add(pnlKalender);
        perbaruiGrid.run();
        popup.show(anchor, 0, anchor.getHeight());
    }

    private JButton buatTombol(String teks, Color warnaLatar) {
        JButton btn = new JButton(teks);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(warnaLatar);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(btn.getPreferredSize().width + 16, 30));
        return btn;
    }

    private String formatRupiah(int nilai) {
        NumberFormat nf = NumberFormat.getInstance(Locale.forLanguageTag("id-ID"));
        return "Rp " + nf.format(nilai);
    }

    private void muatFilterDropdown() {
        cmbKategoriStok.removeAllItems();
        Kategori semuaKat = new Kategori();
        semuaKat.setIdKategori(0);
        semuaKat.setNamaKategori("Semua Kategori");
        cmbKategoriStok.addItem(semuaKat);
        for (Kategori k : kategoriDAO.getAll()) {
            cmbKategoriStok.addItem(k);
        }

        cmbPemasokStok.removeAllItems();
        cmbPemasokBeli.removeAllItems();
        Pemasok semuaPms = new Pemasok();
        semuaPms.setIdPemasok(0);
        semuaPms.setNamaPemasok("Semua Pemasok");
        cmbPemasokStok.addItem(semuaPms);
        cmbPemasokBeli.addItem(semuaPms);

        for (Pemasok p : pemasokDAO.getAll()) {
            cmbPemasokStok.addItem(p);
            cmbPemasokBeli.addItem(p);
        }
    }

    private void setPeriodeDefault() {
        LocalDate hariIni = LocalDate.now();
        txtTglAwal.setText(hariIni.withDayOfMonth(1).toString());
        txtTglAkhir.setText(hariIni.toString());
    }

    private void pasangEvent() {
        btnTelusuriStok.addActionListener(e -> muatLaporanStok());
        txtCariStok.addActionListener(e -> muatLaporanStok());
        btnCetakStok.addActionListener(e -> cetakLaporanStok());

        btnKalenderAwal.addActionListener(e -> tampilkanPopupKalender(pnlTglAwal, txtTglAwal));
        btnKalenderAkhir.addActionListener(e -> tampilkanPopupKalender(pnlTglAkhir, txtTglAkhir));
        btnFilterBeli.addActionListener(e -> muatLaporanPembelian());
        btnCetakBeli.addActionListener(e -> cetakLaporanPembelian());
    }

    private void muatLaporanStok() {
        String keyword = txtCariStok.getText().trim();
        if (keyword.toUpperCase().startsWith("BRG-")) {
            keyword = keyword.substring(4).replaceFirst("^0+(?!$)", "");
        }

        Kategori kat = (Kategori) cmbKategoriStok.getSelectedItem();
        Pemasok pms = (Pemasok) cmbPemasokStok.getSelectedItem();
        int idKat = kat != null ? kat.getIdKategori() : 0;
        int idPms = pms != null ? pms.getIdPemasok() : 0;

        modelStok.setRowCount(0);
        List<Object[]> daftar = laporanDAO.getLaporanStok(keyword, idKat, idPms);
        LocalDate hariIni = LocalDate.now();
        int jumlahPeringatan = 0;

        for (Object[] row : daftar) {
            int idBarang = (Integer) row[0];
            String namaBarang = row[1] != null ? row[1].toString() : "-";
            String namaKat = row[2] != null ? row[2].toString() : "-";
            String namaPms = row[3] != null ? row[3].toString() : "-";
            int stok = (Integer) row[6];
            String tglExp = row[7] != null ? row[7].toString() : "-";

            String status = "Aman";
            if (stok <= 5) {
                status = "Stok Hampir Habis";
                jumlahPeringatan++;
            }

            if (!"-".equals(tglExp) && !tglExp.isEmpty()) {
                try {
                    LocalDate expDate = LocalDate.parse(tglExp);
                    long selisihHari = ChronoUnit.DAYS.between(hariIni, expDate);
                    if (selisihHari < 0) {
                        status = "SUDAH KEDALUWARSA";
                        jumlahPeringatan++;
                    } else if (selisihHari <= 30) {
                        status = "Mendekati Kedaluwarsa (" + selisihHari + " hari)";
                        jumlahPeringatan++;
                    }
                } catch (Exception ignored) {
                }
            }

            modelStok.addRow(new Object[]{
                String.format("BRG-%03d", idBarang),
                namaBarang,
                namaKat,
                namaPms,
                stok,
                tglExp,
                status
            });
        }

        if (jumlahPeringatan > 0) {
            lblPeringatanStok.setText("Peringatan: " + jumlahPeringatan + " item stok menipis / mendekati kedaluwarsa!");
        } else {
            lblPeringatanStok.setText("Semua stok & masa kedaluwarsa dalam kondisi aman");
        }
    }

    private void muatLaporanPembelian() {
        String tglAwal = txtTglAwal.getText().trim();
        String tglAkhir = txtTglAkhir.getText().trim();

        try {
            LocalDate.parse(tglAwal);
            LocalDate.parse(tglAkhir);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Format tanggal harus YYYY-MM-DD!");
            return;
        }

        Pemasok pms = (Pemasok) cmbPemasokBeli.getSelectedItem();
        int idPms = pms != null ? pms.getIdPemasok() : 0;

        modelBeli.setRowCount(0);
        List<Pembelian> daftar = laporanDAO.getLaporanPembelian(idPms, tglAwal, tglAkhir);
        int totalPengeluaran = 0;

        for (Pembelian pb : daftar) {
            totalPengeluaran += pb.getTotalBiaya();
            modelBeli.addRow(new Object[]{
                String.format("PBL-%03d", pb.getIdPembelian()),
                pb.getTanggalPembelian(),
                pb.getNamaPemasok() != null ? pb.getNamaPemasok() : "-",
                pb.getNamaPengguna() != null ? pb.getNamaPengguna() : "-",
                formatRupiah(pb.getTotalBiaya())
            });
        }

        lblTotalBeli.setText("Total Pengeluaran Pembelian: " + formatRupiah(totalPengeluaran));
    }

    private void cetakLaporanStok() {
        StringBuilder sb = new StringBuilder();
        sb.append("=======================================================================\n");
        sb.append("               LAPORAN KETERSEDIAAN STOK & KEDALUWARSA                 \n");
        sb.append("                            WARUNG BI ICIH                             \n");
        sb.append("=======================================================================\n");
        sb.append("Tanggal Cetak : ").append(LocalDate.now()).append("\n");
        sb.append("-----------------------------------------------------------------------\n");

        for (int i = 0; i < modelStok.getRowCount(); i++) {
            sb.append(String.format("%-8s | %-22s | Stok: %-4s | Exp: %-10s | %s\n",
                modelStok.getValueAt(i, 0),
                modelStok.getValueAt(i, 1),
                modelStok.getValueAt(i, 4),
                modelStok.getValueAt(i, 5),
                modelStok.getValueAt(i, 6)));
        }
        sb.append("=======================================================================\n");
        tampilkanDialogCetak("Pratinjau Cetak Laporan Stok", sb.toString());
    }

    private void cetakLaporanPembelian() {
        StringBuilder sb = new StringBuilder();
        sb.append("=======================================================================\n");
        sb.append("             REKAPITULASI TRANSAKSI PEMBELIAN DARI AGEN                \n");
        sb.append("                            WARUNG BI ICIH                             \n");
        sb.append("=======================================================================\n");
        sb.append("Periode : ").append(txtTglAwal.getText()).append(" s/d ").append(txtTglAkhir.getText()).append("\n");
        sb.append(lblTotalBeli.getText()).append("\n");
        sb.append("-----------------------------------------------------------------------\n");

        for (int i = 0; i < modelBeli.getRowCount(); i++) {
            sb.append(String.format("%-8s | %-12s | %-20s | %s\n",
                modelBeli.getValueAt(i, 0),
                modelBeli.getValueAt(i, 1),
                modelBeli.getValueAt(i, 2),
                modelBeli.getValueAt(i, 4)));
        }
        sb.append("=======================================================================\n");
        tampilkanDialogCetak("Pratinjau Cetak Rekapitulasi Pembelian", sb.toString());
    }

    private void tampilkanDialogCetak(String judul, String isi) {
        JTextArea area = new JTextArea(isi);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        area.setEditable(false);
        area.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), judul);
        dialog.setLayout(new BorderLayout(8, 8));
        dialog.add(new JScrollPane(area), BorderLayout.CENTER);

        JPanel pnlTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnPrint = new JButton("Print");
        btnPrint.setBackground(new Color(25, 111, 61));
        btnPrint.setForeground(Color.WHITE);
        btnPrint.addActionListener(e -> {
            try {
                area.print();
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(dialog, "Gagal mencetak dokumen: " + ex.getMessage());
            }
        });

        JButton btnTutup = new JButton("Tutup");
        btnTutup.addActionListener(e -> dialog.dispose());

        pnlTombol.add(btnPrint);
        pnlTombol.add(btnTutup);
        dialog.add(pnlTombol, BorderLayout.SOUTH);

        dialog.setSize(660, 480);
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
