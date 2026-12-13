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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.print.PrinterException;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.YearMonth;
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
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import peperba.dao.LaporanDAO;

public class PnlLaporanPenjualan extends javax.swing.JPanel {
    private final LaporanDAO dao = new LaporanDAO();

    private JPanel pnlTglAwal;
    private JTextField txtTglAwal;
    private JButton btnKalenderAwal;

    private JPanel pnlTglAkhir;
    private JTextField txtTglAkhir;
    private JButton btnKalenderAkhir;

    private JButton btnTampilkan;
    private JButton btnHariIni;
    private JButton btnBulanIni;
    private JButton btnCetak;

    private JLabel lblValTransaksi;
    private JLabel lblValOmzet;
    private JLabel lblValKeuntungan;

    private DefaultTableModel modelPenjualan;
    private DefaultTableModel modelDetailNota;
    private DefaultTableModel modelRekapBarang;

    private JTable tblPenjualan;
    private JTable tblDetailNota;
    private JTable tblRekapBarang;
    private JLabel lblJudulDetail;

    public PnlLaporanPenjualan() {
        initComponents();
        bangunTampilan();
        pasangEvent();
        setPeriodeBulanIni();
        muatLaporan();
    }

    private void bangunTampilan() {
        removeAll();
        setLayout(new BorderLayout(14, 14));
        setBackground(new Color(236, 240, 241));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel pnlAtas = new JPanel(new BorderLayout(0, 12));
        pnlAtas.setOpaque(false);

        JPanel pnlFilter = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        pnlFilter.setBackground(Color.WHITE);
        pnlFilter.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));

        JLabel lblRentang = new JLabel("Rentang Tanggal:");
        lblRentang.setFont(new Font("Segoe UI", Font.BOLD, 12));

        txtTglAwal = new JTextField();
        btnKalenderAwal = buatTombolKalender();
        pnlTglAwal = buatInputTanggal(txtTglAwal, btnKalenderAwal);

        JLabel lblSampai = new JLabel("s/d");
        lblSampai.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        txtTglAkhir = new JTextField();
        btnKalenderAkhir = buatTombolKalender();
        pnlTglAkhir = buatInputTanggal(txtTglAkhir, btnKalenderAkhir);

        btnTampilkan = buatTombol("Tampilkan", new Color(25, 111, 61));
        btnHariIni = buatTombol("Hari Ini", new Color(41, 128, 185));
        btnBulanIni = buatTombol("Bulan Ini", new Color(108, 117, 125));
        btnCetak = buatTombol("Cetak Laporan Penjualan", new Color(211, 84, 0));

        pnlFilter.add(lblRentang);
        pnlFilter.add(pnlTglAwal);
        pnlFilter.add(lblSampai);
        pnlFilter.add(pnlTglAkhir);
        pnlFilter.add(btnTampilkan);
        pnlFilter.add(btnHariIni);
        pnlFilter.add(btnBulanIni);
        pnlFilter.add(btnCetak);

        JPanel pnlKartu = new JPanel(new GridLayout(1, 3, 14, 0));
        pnlKartu.setOpaque(false);

        lblValTransaksi = new JLabel("0 Transaksi");
        lblValOmzet = new JLabel("Rp 0");
        lblValKeuntungan = new JLabel("Rp 0");

        pnlKartu.add(buatKartuRingkasan("Jumlah Transaksi Penjualan", lblValTransaksi, new Color(41, 128, 185)));
        pnlKartu.add(buatKartuRingkasan("Total Omzet Penjualan", lblValOmzet, new Color(25, 111, 61)));
        pnlKartu.add(buatKartuRingkasan("Rekapitulasi Keuntungan Kotor", lblValKeuntungan, new Color(211, 84, 0)));

        pnlAtas.add(pnlFilter, BorderLayout.NORTH);
        pnlAtas.add(pnlKartu, BorderLayout.CENTER);

        JTabbedPane tabLaporan = new JTabbedPane();
        tabLaporan.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JPanel pnlTabNota = new JPanel(new BorderLayout());
        pnlTabNota.setOpaque(false);

        JPanel pnlKiriNota = new JPanel(new BorderLayout(0, 8));
        pnlKiriNota.setBackground(Color.WHITE);
        pnlKiriNota.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        JLabel lblJudulNota = new JLabel("Daftar Nota Penjualan Kasir (Klik baris nota untuk melihat barang terjual)");
        lblJudulNota.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblJudulNota.setForeground(new Color(33, 37, 41));

        modelPenjualan = new DefaultTableModel(
            new Object[][]{},
            new String[]{"No. Nota", "Tanggal & Waktu", "Kasir", "Total Belanja", "Tunai", "Kembalian", "Keuntungan"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblPenjualan = new JTable(modelPenjualan);
        tblPenjualan.setRowHeight(28);
        tblPenjualan.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblPenjualan.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblPenjualan.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer rataKanan = new DefaultTableCellRenderer();
        rataKanan.setHorizontalAlignment(SwingConstants.RIGHT);
        tblPenjualan.getColumnModel().getColumn(3).setCellRenderer(rataKanan);
        tblPenjualan.getColumnModel().getColumn(4).setCellRenderer(rataKanan);
        tblPenjualan.getColumnModel().getColumn(5).setCellRenderer(rataKanan);
        tblPenjualan.getColumnModel().getColumn(6).setCellRenderer(rataKanan);

        pnlKiriNota.add(lblJudulNota, BorderLayout.NORTH);
        pnlKiriNota.add(new JScrollPane(tblPenjualan), BorderLayout.CENTER);

        JPanel pnlBawahDetail = new JPanel(new BorderLayout(0, 8));
        pnlBawahDetail.setBackground(Color.WHITE);
        pnlBawahDetail.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        lblJudulDetail = new JLabel("Rincian Barang Terjual pada Nota Terpilih: -");
        lblJudulDetail.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblJudulDetail.setForeground(new Color(25, 111, 61));

        modelDetailNota = new DefaultTableModel(
            new Object[][]{},
            new String[]{"Kode Barang", "Nama Barang Terjual", "Harga Beli", "Harga Jual", "Qty", "Subtotal", "Keuntungan"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblDetailNota = new JTable(modelDetailNota);
        tblDetailNota.setRowHeight(28);
        tblDetailNota.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblDetailNota.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));

        DefaultTableCellRenderer rataTengah = new DefaultTableCellRenderer();
        rataTengah.setHorizontalAlignment(SwingConstants.CENTER);
        tblDetailNota.getColumnModel().getColumn(4).setCellRenderer(rataTengah);
        tblDetailNota.getColumnModel().getColumn(2).setCellRenderer(rataKanan);
        tblDetailNota.getColumnModel().getColumn(3).setCellRenderer(rataKanan);
        tblDetailNota.getColumnModel().getColumn(5).setCellRenderer(rataKanan);
        tblDetailNota.getColumnModel().getColumn(6).setCellRenderer(rataKanan);

        pnlBawahDetail.add(lblJudulDetail, BorderLayout.NORTH);
        pnlBawahDetail.add(new JScrollPane(tblDetailNota), BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, pnlKiriNota, pnlBawahDetail);
        splitPane.setResizeWeight(0.55);
        splitPane.setDividerSize(6);
        pnlTabNota.add(splitPane, BorderLayout.CENTER);

        JPanel pnlTabRekapBarang = new JPanel(new BorderLayout(0, 8));
        pnlTabRekapBarang.setBackground(Color.WHITE);
        pnlTabRekapBarang.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        JLabel lblJudulRekapBarang = new JLabel("Rekapitulasi Total Barang Terjual pada Periode Dipilih");
        lblJudulRekapBarang.setFont(new Font("Segoe UI", Font.BOLD, 13));

        modelRekapBarang = new DefaultTableModel(
            new Object[][]{},
            new String[]{"Kode Barang", "Nama Barang", "Total Terjual (Qty)", "Total Omzet", "Total Keuntungan"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblRekapBarang = new JTable(modelRekapBarang);
        tblRekapBarang.setRowHeight(28);
        tblRekapBarang.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblRekapBarang.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblRekapBarang.getColumnModel().getColumn(2).setCellRenderer(rataTengah);
        tblRekapBarang.getColumnModel().getColumn(3).setCellRenderer(rataKanan);
        tblRekapBarang.getColumnModel().getColumn(4).setCellRenderer(rataKanan);

        pnlTabRekapBarang.add(lblJudulRekapBarang, BorderLayout.NORTH);
        pnlTabRekapBarang.add(new JScrollPane(tblRekapBarang), BorderLayout.CENTER);

        tabLaporan.addTab("Riwayat Transaksi & Detail Barang Terjual", pnlTabNota);
        tabLaporan.addTab("Rekap Barang Terlaris & Keuntungan per Produk", pnlTabRekapBarang);

        add(pnlAtas, BorderLayout.NORTH);
        add(tabLaporan, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    private JPanel buatKartuRingkasan(String judul, JLabel lblNilai, Color warnaAksen) {
        JPanel kartu = new JPanel(new BorderLayout(0, 4));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 4, 0, 0, warnaAksen),
            BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblJudul.setForeground(new Color(108, 117, 125));

        lblNilai.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblNilai.setForeground(warnaAksen);

        kartu.add(lblJudul, BorderLayout.NORTH);
        kartu.add(lblNilai, BorderLayout.CENTER);
        return kartu;
    }

    private JPanel buatInputTanggal(JTextField txt, JButton btn) {
        JPanel pnl = new JPanel(new BorderLayout());
        pnl.setPreferredSize(new Dimension(135, 32));
        pnl.setBackground(Color.WHITE);
        pnl.setBorder(BorderFactory.createLineBorder(new Color(160, 168, 176), 1));

        txt.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txt.setBackground(Color.WHITE);
        txt.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 4));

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
        btn.setPreferredSize(new Dimension(32, 30));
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
        btn.setPreferredSize(new Dimension(btn.getPreferredSize().width + 18, 32));
        return btn;
    }

    private String formatRupiah(int nilai) {
        NumberFormat nf = NumberFormat.getInstance(Locale.forLanguageTag("id-ID"));
        return "Rp " + nf.format(nilai);
    }

    private void setPeriodeHariIni() {
        LocalDate hariIni = LocalDate.now();
        txtTglAwal.setText(hariIni.toString());
        txtTglAkhir.setText(hariIni.toString());
    }

    private void setPeriodeBulanIni() {
        LocalDate hariIni = LocalDate.now();
        txtTglAwal.setText(hariIni.withDayOfMonth(1).toString());
        txtTglAkhir.setText(hariIni.toString());
    }

    private void pasangEvent() {
        btnKalenderAwal.addActionListener(e -> tampilkanPopupKalender(pnlTglAwal, txtTglAwal));
        btnKalenderAkhir.addActionListener(e -> tampilkanPopupKalender(pnlTglAkhir, txtTglAkhir));

        btnTampilkan.addActionListener(e -> muatLaporan());
        btnHariIni.addActionListener(e -> {
            setPeriodeHariIni();
            muatLaporan();
        });
        btnBulanIni.addActionListener(e -> {
            setPeriodeBulanIni();
            muatLaporan();
        });
        btnCetak.addActionListener(e -> cetakLaporanPenjualan());

        tblPenjualan.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                tampilkanDetailNotaTerpilih();
            }
        });
    }

    private void muatLaporan() {
        String tglAwal = txtTglAwal.getText().trim();
        String tglAkhir = txtTglAkhir.getText().trim();

        try {
            LocalDate.parse(tglAwal);
            LocalDate.parse(tglAkhir);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Format tanggal harus YYYY-MM-DD!");
            return;
        }

        modelPenjualan.setRowCount(0);
        modelDetailNota.setRowCount(0);
        lblJudulDetail.setText("Rincian Barang Terjual pada Nota Terpilih: -");

        List<Object[]> dataNota = dao.getLaporanPenjualan(tglAwal, tglAkhir);
        int totalOmzet = 0;
        int totalKeuntungan = 0;

        for (Object[] row : dataNota) {
            int idPj = (Integer) row[0];
            String waktu = row[1] != null ? row[1].toString() : "-";
            String kasir = row[2] != null ? row[2].toString() : "-";
            int total = (Integer) row[3];
            int bayar = (Integer) row[4];
            int kembali = (Integer) row[5];
            int untung = (Integer) row[6];

            totalOmzet += total;
            totalKeuntungan += untung;

            modelPenjualan.addRow(new Object[]{
                String.format("PJL-%03d", idPj),
                waktu,
                kasir,
                formatRupiah(total),
                formatRupiah(bayar),
                formatRupiah(kembali),
                formatRupiah(untung)
            });
        }

        lblValTransaksi.setText(dataNota.size() + " Transaksi");
        lblValOmzet.setText(formatRupiah(totalOmzet));
        lblValKeuntungan.setText(formatRupiah(totalKeuntungan));

        modelRekapBarang.setRowCount(0);
        List<Object[]> dataRekap = dao.getRekapBarangTerjual(tglAwal, tglAkhir);
        for (Object[] r : dataRekap) {
            modelRekapBarang.addRow(new Object[]{
                String.format("BRG-%03d", (Integer) r[0]),
                r[1],
                r[2],
                formatRupiah((Integer) r[3]),
                formatRupiah((Integer) r[4])
            });
        }
    }

    private void tampilkanDetailNotaTerpilih() {
        int baris = tblPenjualan.getSelectedRow();
        if (baris < 0) {
            return;
        }

        String kodeNota = modelPenjualan.getValueAt(baris, 0).toString();
        int idPenjualan = Integer.parseInt(kodeNota.replaceAll("[^0-9]", ""));
        lblJudulDetail.setText("Rincian Barang Terjual pada Nota: " + kodeNota);

        modelDetailNota.setRowCount(0);
        List<Object[]> detail = dao.getDetailBarangTerjual(idPenjualan);
        for (Object[] d : detail) {
            modelDetailNota.addRow(new Object[]{
                String.format("BRG-%03d", (Integer) d[0]),
                d[1] != null ? d[1].toString() : "-",
                formatRupiah((Integer) d[2]),
                formatRupiah((Integer) d[3]),
                d[4],
                formatRupiah((Integer) d[5]),
                formatRupiah((Integer) d[6])
            });
        }
    }

    private void cetakLaporanPenjualan() {
        StringBuilder sb = new StringBuilder();
        sb.append("==================================================================\n");
        sb.append("              LAPORAN PENJUALAN & REKAPITULASI KEUNTUNGAN         \n");
        sb.append("                         WARUNG BI ICIH                           \n");
        sb.append("       Dusun Wage, Desa Cidahu, Cidahu, Kuningan, Jawa Barat      \n");
        sb.append("==================================================================\n");
        sb.append("Periode : ").append(txtTglAwal.getText()).append(" s/d ").append(txtTglAkhir.getText()).append("\n");
        sb.append("Jumlah Transaksi : ").append(lblValTransaksi.getText()).append("\n");
        sb.append("Total Omzet      : ").append(lblValOmzet.getText()).append("\n");
        sb.append("Keuntungan Kotor : ").append(lblValKeuntungan.getText()).append("\n");
        sb.append("==================================================================\n\n");
        sb.append("RINCIAN PRODUK TERJUAL:\n");
        sb.append("------------------------------------------------------------------\n");

        for (int i = 0; i < modelRekapBarang.getRowCount(); i++) {
            sb.append(String.format("%-8s | %-24s | Qty: %-4s | Untung: %s\n",
                modelRekapBarang.getValueAt(i, 0),
                modelRekapBarang.getValueAt(i, 1),
                modelRekapBarang.getValueAt(i, 2),
                modelRekapBarang.getValueAt(i, 4)));
        }

        sb.append("==================================================================\n");

        JTextArea area = new JTextArea(sb.toString());
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        area.setEditable(false);
        area.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Pratinjau Cetak Laporan Penjualan");
        dialog.setLayout(new BorderLayout(8, 8));
        dialog.add(new JScrollPane(area), BorderLayout.CENTER);

        JPanel pnlTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnPrint = new JButton("Print Laporan");
        btnPrint.setBackground(new Color(25, 111, 61));
        btnPrint.setForeground(Color.WHITE);
        btnPrint.addActionListener(e -> {
            try {
                area.print();
            } catch (PrinterException ex) {
                JOptionPane.showMessageDialog(dialog, "Gagal mencetak laporan: " + ex.getMessage());
            }
        });

        JButton btnTutup = new JButton("Tutup");
        btnTutup.addActionListener(e -> dialog.dispose());

        pnlTombol.add(btnPrint);
        pnlTombol.add(btnTutup);
        dialog.add(pnlTombol, BorderLayout.SOUTH);

        dialog.setSize(620, 480);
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
