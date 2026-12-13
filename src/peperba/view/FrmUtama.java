/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package peperba.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.MenuSelectionManager;
import javax.swing.Painter;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.UIDefaults;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import javax.swing.table.DefaultTableModel;
import peperba.config.Koneksi;
import peperba.dao.PenggunaDAO;
import peperba.model.Pengguna;

public class FrmUtama extends JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmUtama.class.getName());

    private Pengguna penggunaAktif;
    private JPanel pnlBeranda;
    private JPanel halamanAktif;
    private JLabel lblJudulHeader;
    private JLabel lblSubjudulHeader;
    private JLabel lblSelamatDatang;
    private JLabel lblInfoSesi;
    private JLabel lblJamDigital;
    private JLabel lblStatBarang;
    private JLabel lblStatStokMenipis;
    private JLabel lblStatTransaksi;
    private JLabel lblStatOmzet;
    private JTable tblStokMenipis;
    private JButton btnPintasanPenjualan;
    private JButton btnPintasanBarang;
    private JButton btnPintasanPembelian;

    public FrmUtama() {
        initComponents();
        aturHeaderDanMenu();
        aturBeranda();
        aturNavigasiMenu();
        tampilkanBeranda();
        setTitle("PEPERBA - Beranda Utama");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    public FrmUtama(Pengguna pengguna) {
        initComponents();
        aturHeaderDanMenu();
        aturBeranda();
        aturNavigasiMenu();
        tampilkanBeranda();
        this.penggunaAktif = pengguna;
        setTitle("PEPERBA - " + pengguna.getHakAkses() 
                + " (" + pengguna.getNamaLengkap() + ")");
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        lblSelamatDatang.setText("Selamat Datang, " + pengguna.getNamaLengkap());
        lblInfoSesi.setText("Hak Akses: " + pengguna.getHakAkses().toUpperCase());

        if (pengguna.getHakAkses().equalsIgnoreCase("Kasir")) {
            menuMasterData.setEnabled(false);
            itemPembelian.setEnabled(false);
            menuLaporan.setEnabled(false);
            btnPintasanBarang.setEnabled(false);
            btnPintasanPembelian.setEnabled(false);
        }
    }

    public Pengguna getPenggunaAktif() {
        return penggunaAktif;
    }

    public void tampilkanHalaman(JPanel panelBaru, String judul, String subjudul) {
        desktopPane.removeAll();
        halamanAktif = panelBaru;
        halamanAktif.setBounds(0, 0, desktopPane.getWidth(), desktopPane.getHeight());
        desktopPane.add(halamanAktif, JLayeredPane.DEFAULT_LAYER);
        setHeader(judul, subjudul);
        desktopPane.revalidate();
        desktopPane.repaint();
    }

    public void tampilkanBeranda() {
        muatStatistikBeranda();
        tampilkanHalaman(
            pnlBeranda,
            "PEPERBA - Beranda Utama",
            "Sistem Informasi Pengelolaan Persediaan & Penjualan Barang - Warung Bi Icih"
        );
    }

    private void aturHeaderDanMenu() {
        JMenuBar menuBar = getJMenuBar();
        setJMenuBar(null);

        JPanel pnlHeader = new JPanel(new GridLayout(2, 1, 0, 4));
        pnlHeader.setBackground(new Color(25, 111, 61));
        pnlHeader.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        lblJudulHeader = new JLabel("PEPERBA - Beranda Utama");
        lblJudulHeader.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblJudulHeader.setForeground(Color.WHITE);

        lblSubjudulHeader = new JLabel("Sistem Informasi Pengelolaan Persediaan & Penjualan Barang - Warung Bi Icih");
        lblSubjudulHeader.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubjudulHeader.setForeground(Color.WHITE);

        pnlHeader.add(lblJudulHeader);
        pnlHeader.add(lblSubjudulHeader);

        JPanel pnlAtas = new JPanel(new BorderLayout());
        pnlAtas.add(pnlHeader, BorderLayout.NORTH);
        if (menuBar != null) {
            JMenu menuBeranda = new JMenu("Beranda");
            menuBeranda.addMenuListener(new MenuListener() {
                @Override
                public void menuSelected(MenuEvent e) {
                    tampilkanBeranda();
                    MenuSelectionManager.defaultManager().clearSelectedPath();
                }

                @Override
                public void menuDeselected(MenuEvent e) {
                }

                @Override
                public void menuCanceled(MenuEvent e) {
                }
            });
            menuBar.add(menuBeranda, 0);

            menuBar.setBorder(BorderFactory.createEmptyBorder(4, 16, 4, 16));
            int jumlahMenu = menuBar.getMenuCount();
            for (int i = jumlahMenu - 1; i > 0; i--) {
                menuBar.add(Box.createHorizontalStrut(40), i);
            }
            pnlAtas.add(menuBar, BorderLayout.SOUTH);
        }

        Color warnaAbu = new Color(236, 240, 241);
        desktopPane.setOpaque(true);
        desktopPane.setBackground(warnaAbu);
        UIDefaults defaults = new UIDefaults();
        defaults.put("DesktopPane[Enabled].backgroundPainter", (Painter<JComponent>) (g, c, w, h) -> {
            g.setColor(warnaAbu);
            g.fillRect(0, 0, w, h);
        });
        desktopPane.putClientProperty("Nimbus.Overrides", defaults);
        desktopPane.putClientProperty("Nimbus.Overrides.InheritDefaults", false);

        desktopPane.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent evt) {
                if (halamanAktif != null) {
                    halamanAktif.setBounds(0, 0, desktopPane.getWidth(), desktopPane.getHeight());
                }
            }
        });

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(pnlAtas, BorderLayout.NORTH);
        getContentPane().add(desktopPane, BorderLayout.CENTER);

        revalidate();
        repaint();
    }

    private void aturNavigasiMenu() {
        itemKeluar.addActionListener(e -> {
            String[] opsi = {"Logout (Ganti Akun)", "Keluar Aplikasi", "Batal"};
            int pilih = JOptionPane.showOptionDialog(
                this,
                "Pilih tindakan keluar yang diinginkan:",
                "Konfirmasi",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opsi,
                opsi[0]
            );
            if (pilih == 0) {
                new FrmLogin().setVisible(true);
                this.dispose();
            } else if (pilih == 1) {
                System.exit(0);
            }
        });

        itemKategori.addActionListener(e -> bukaDataKategori());
        itemPemasok.addActionListener(e -> bukaDataPemasok());
        itemBarang.addActionListener(e -> bukaDataBarang());
        itemPengguna.addActionListener(e -> bukaDataPengguna());
        itemPembelian.addActionListener(e -> bukaPembelianStok());
        itemPenjualan.addActionListener(e -> bukaPenjualanKasir());
        itemLapStok.addActionListener(e -> bukaLaporanStokPembelian());
        itemLapPenjualan.addActionListener(e -> bukaLaporanPenjualan());
        itemPanduan.addActionListener(e -> bukaPanduanPengguna());

        itemTentang.addActionListener(e -> JOptionPane.showMessageDialog(
            this,
            "PEPERBA v1.0\n"
            + "Sistem Informasi Pengelolaan Persediaan & Penjualan Barang\n"
            + "UMKM Warung Bi Icih - Desa Cidahu, Kuningan\n\n"
            + "Dikembangkan oleh: Azril Yandi Nur'hidayat (20250810100)\n"
            + "Program Studi S1 Teknik Informatika - Universitas Kuningan",
            "Tentang Aplikasi PEPERBA",
            JOptionPane.INFORMATION_MESSAGE
        ));
    }

    private void bukaDataKategori() {
        tampilkanHalaman(
            new PnlKategori(),
            "PEPERBA - Data Kategori Barang",
            "Kelola pengelompokan jenis barang dagangan Warung Bi Icih"
        );
    }

    private void bukaDataPemasok() {
        tampilkanHalaman(
            new PnlPemasok(),
            "PEPERBA - Data Pemasok",
            "Kelola data pemasok atau agen penyedia stok barang Warung Bi Icih"
        );
    }

    private void bukaDataBarang() {
        tampilkanHalaman(
            new PnlBarang(),
            "PEPERBA - Data Barang",
            "Kelola daftar barang dagangan, harga beli, harga jual, stok, dan masa kedaluwarsa"
        );
    }

    private void bukaDataPengguna() {
        tampilkanHalaman(
            new PnlPengguna(),
            "PEPERBA - Data Pengguna",
            "Kelola akun pengguna dan hak akses Admin atau Kasir Warung Bi Icih"
        );
    }

    private void bukaPembelianStok() {
        tampilkanHalaman(
            new PnlPembelian(),
            "PEPERBA - Transaksi Pembelian Stok",
            "Catat kulakan stok barang dari pemasok dan perbarui persediaan otomatis"
        );
    }

    private void bukaPenjualanKasir() {
        tampilkanHalaman(
            new PnlPenjualan(),
            "PEPERBA - Penjualan Kasir",
            "Catat transaksi penjualan barang keluar, hitung kembalian, dan cetak nota pelanggan"
        );
    }

    private void bukaLaporanPenjualan() {
        tampilkanHalaman(
            new PnlLaporanPenjualan(),
            "PEPERBA - Laporan Penjualan & Keuntungan",
            "Pantau rincian barang terjual dari transaksi kasir dan rekapitulasi keuntungan usaha"
        );
    }

    private void bukaLaporanStokPembelian() {
        tampilkanHalaman(
            new PnlLaporanStokPembelian(),
            "PEPERBA - Laporan Stok & Riwayat Pembelian",
            "Pantau ketersediaan stok, batas kedaluwarsa barang, dan riwayat pembelian dari pemasok"
        );
    }

    private void bukaPanduanPengguna() {
        String panduan = "PANDUAN SINGKAT APLIKASI PEPERBA - WARUNG BI ICIH\n\n"
                + "1. Master Data (Admin): Kelola Kategori, Pemasok, Barang, dan Akun Pengguna.\n"
                + "2. Pembelian Stok (Admin): Catat kulakan dari agen; stok barang bertambah otomatis.\n"
                + "3. Penjualan Kasir (Admin & Kasir): Pilih barang, masukkan ke keranjang, input bayar tunai, lalu cetak nota.\n"
                + "4. Laporan (Admin): Pantau rincian barang terjual, keuntungan kotor, sisa stok, dan tanggal kedaluwarsa.";
        JOptionPane.showMessageDialog(this, panduan, "Panduan Pengguna", JOptionPane.INFORMATION_MESSAGE);
    }

    private void muatStatistikBeranda() {
        if (lblStatBarang == null) {
            return;
        }

        NumberFormat nf = NumberFormat.getInstance(Locale.forLanguageTag("id-ID"));
        String sqlBarang = "SELECT COUNT(*) AS total_item, "
                         + "COALESCE(SUM(CASE WHEN stok <= 5 THEN 1 ELSE 0 END), 0) AS stok_menipis "
                         + "FROM barang";
        String sqlPenjualan = "SELECT COUNT(*) AS jml_trx, COALESCE(SUM(total_harga), 0) AS omzet "
                            + "FROM penjualan WHERE DATE(tanggal_penjualan) = CURDATE()";
        String sqlPeringatan = "SELECT b.id_barang, b.nama_barang, k.nama_kategori, b.stok, b.tanggal_kedaluwarsa "
                             + "FROM barang b LEFT JOIN kategori_barang k ON b.id_kategori = k.id_kategori "
                             + "WHERE b.stok <= 5 OR (b.tanggal_kedaluwarsa IS NOT NULL "
                             + "AND b.tanggal_kedaluwarsa <= DATE_ADD(CURDATE(), INTERVAL 30 DAY)) "
                             + "ORDER BY b.stok ASC, b.tanggal_kedaluwarsa ASC";

        try (Connection conn = Koneksi.getConnection()) {
            try (PreparedStatement ps = conn.prepareStatement(sqlBarang);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    lblStatBarang.setText(rs.getInt("total_item") + " Item");
                    lblStatStokMenipis.setText(rs.getInt("stok_menipis") + " Item");
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(sqlPenjualan);
                 ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    lblStatTransaksi.setText(rs.getInt("jml_trx") + " Transaksi");
                    lblStatOmzet.setText("Rp " + nf.format(rs.getInt("omzet")));
                }
            }

            DefaultTableModel model = (DefaultTableModel) tblStokMenipis.getModel();
            model.setRowCount(0);
            try (PreparedStatement ps = conn.prepareStatement(sqlPeringatan);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String exp = rs.getString("tanggal_kedaluwarsa");
                    model.addRow(new Object[]{
                        String.format("BRG-%03d", rs.getInt("id_barang")),
                        rs.getString("nama_barang"),
                        rs.getString("nama_kategori") != null ? rs.getString("nama_kategori") : "-",
                        rs.getInt("stok"),
                        exp != null ? exp : "-"
                    });
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat statistik beranda: " + e.getMessage());
        }
    }

    private void aturBeranda() {
        pnlBeranda = new JPanel(new BorderLayout(0, 16));
        pnlBeranda.setBackground(new Color(236, 240, 241));
        pnlBeranda.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel pnlTopSection = new JPanel(new BorderLayout(0, 16));
        pnlTopSection.setOpaque(false);

        JPanel pnlWelcome = new JPanel(new BorderLayout(10, 0));
        pnlWelcome.setBackground(Color.WHITE);
        pnlWelcome.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(14, 18, 14, 18)
        ));

        JPanel pnlWelcomeKiri = new JPanel(new GridLayout(2, 1, 0, 4));
        pnlWelcomeKiri.setOpaque(false);
        lblSelamatDatang = new JLabel("Selamat Datang, Administrator");
        lblSelamatDatang.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblSelamatDatang.setForeground(new Color(33, 37, 41));

        JLabel lblSubWelcome = new JLabel("Pantau ringkasan persediaan barang dan aktivitas transaksi harian Warung Bi Icih.");
        lblSubWelcome.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubWelcome.setForeground(new Color(108, 117, 125));

        pnlWelcomeKiri.add(lblSelamatDatang);
        pnlWelcomeKiri.add(lblSubWelcome);

        JPanel pnlWelcomeKanan = new JPanel(new GridLayout(2, 1, 0, 4));
        pnlWelcomeKanan.setOpaque(false);
        lblInfoSesi = new JLabel("Hak Akses: ADMIN", SwingConstants.RIGHT);
        lblInfoSesi.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblInfoSesi.setForeground(new Color(25, 111, 61));

        lblJamDigital = new JLabel("", SwingConstants.RIGHT);
        lblJamDigital.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblJamDigital.setForeground(new Color(73, 80, 87));

        pnlWelcomeKanan.add(lblInfoSesi);
        pnlWelcomeKanan.add(lblJamDigital);

        pnlWelcome.add(pnlWelcomeKiri, BorderLayout.CENTER);
        pnlWelcome.add(pnlWelcomeKanan, BorderLayout.EAST);

        JPanel pnlStatistik = new JPanel(new GridLayout(1, 4, 16, 0));
        pnlStatistik.setOpaque(false);

        lblStatBarang = new JLabel("0 Item");
        lblStatStokMenipis = new JLabel("0 Item");
        lblStatTransaksi = new JLabel("0 Transaksi");
        lblStatOmzet = new JLabel("Rp 0");

        pnlStatistik.add(buatKartuStatistik("TOTAL JENIS BARANG", lblStatBarang, new Color(25, 111, 61)));
        pnlStatistik.add(buatKartuStatistik("STOK MENIPIS (<= 5)", lblStatStokMenipis, new Color(211, 84, 0)));
        pnlStatistik.add(buatKartuStatistik("TRANSAKSI HARI INI", lblStatTransaksi, new Color(41, 128, 185)));
        pnlStatistik.add(buatKartuStatistik("OMZET HARI INI", lblStatOmzet, new Color(39, 174, 96)));

        pnlTopSection.add(pnlWelcome, BorderLayout.NORTH);
        pnlTopSection.add(pnlStatistik, BorderLayout.CENTER);

        JPanel pnlTengah = new JPanel(new BorderLayout(16, 0));
        pnlTengah.setOpaque(false);

        JPanel pnlTabelStok = new JPanel(new BorderLayout(0, 10));
        pnlTabelStok.setBackground(Color.WHITE);
        pnlTabelStok.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(16, 18, 16, 18)
        ));

        JLabel lblJudulTabel = new JLabel("Peringatan Stok Menipis (<= 5) & Mendekati Kedaluwarsa");
        lblJudulTabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblJudulTabel.setForeground(new Color(33, 37, 41));

        DefaultTableModel modelStok = new DefaultTableModel(
            new Object[][]{},
            new String[]{"Kode Barang", "Nama Barang", "Kategori", "Stok Sisa", "Kedaluwarsa"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblStokMenipis = new JTable(modelStok);
        tblStokMenipis.setRowHeight(28);
        tblStokMenipis.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblStokMenipis.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        StatusBarangRenderer.terapkan(tblStokMenipis, 3, 4);

        JScrollPane scrollStok = new JScrollPane(tblStokMenipis);
        scrollStok.getViewport().setBackground(Color.WHITE);

        pnlTabelStok.add(lblJudulTabel, BorderLayout.NORTH);
        pnlTabelStok.add(scrollStok, BorderLayout.CENTER);
        pnlTabelStok.add(StatusBarangRenderer.buatKeteranganWarna(), BorderLayout.SOUTH);

        JPanel pnlPintasan = new JPanel(new BorderLayout(0, 12));
        pnlPintasan.setBackground(Color.WHITE);
        pnlPintasan.setPreferredSize(new Dimension(270, 0));
        pnlPintasan.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(16, 18, 16, 18)
        ));

        JLabel lblJudulPintasan = new JLabel("Pintasan Cepat");
        lblJudulPintasan.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblJudulPintasan.setForeground(new Color(33, 37, 41));

        JPanel pnlTombolPintasan = new JPanel(new GridLayout(3, 1, 0, 10));
        pnlTombolPintasan.setOpaque(false);

        btnPintasanPenjualan = new JButton("+ Transaksi Penjualan");
        btnPintasanPenjualan.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnPintasanPenjualan.setBackground(new Color(25, 111, 61));
        btnPintasanPenjualan.setForeground(Color.WHITE);
        btnPintasanPenjualan.setFocusPainted(false);
        btnPintasanPenjualan.setPreferredSize(new Dimension(0, 40));
        btnPintasanPenjualan.addActionListener(e -> bukaPenjualanKasir());

        btnPintasanBarang = new JButton("Kelola Data Barang");
        btnPintasanBarang.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnPintasanBarang.setFocusPainted(false);
        btnPintasanBarang.setPreferredSize(new Dimension(0, 40));
        btnPintasanBarang.addActionListener(e -> bukaDataBarang());

        btnPintasanPembelian = new JButton("+ Pembelian Stok");
        btnPintasanPembelian.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnPintasanPembelian.setFocusPainted(false);
        btnPintasanPembelian.setPreferredSize(new Dimension(0, 40));
        btnPintasanPembelian.addActionListener(e -> bukaPembelianStok());

        pnlTombolPintasan.add(btnPintasanPenjualan);
        pnlTombolPintasan.add(btnPintasanBarang);
        pnlTombolPintasan.add(btnPintasanPembelian);

        JPanel pnlWadahTombol = new JPanel(new BorderLayout());
        pnlWadahTombol.setOpaque(false);
        pnlWadahTombol.add(pnlTombolPintasan, BorderLayout.NORTH);

        JLabel lblCatatan = new JLabel("<html><body style='color:#6c757d;font-size:11px;'>Gunakan bilah menu di atas untuk mengakses seluruh fitur pengelolaan stok dan laporan.</body></html>");

        pnlPintasan.add(lblJudulPintasan, BorderLayout.NORTH);
        pnlPintasan.add(pnlWadahTombol, BorderLayout.CENTER);
        pnlPintasan.add(lblCatatan, BorderLayout.SOUTH);

        pnlTengah.add(pnlTabelStok, BorderLayout.CENTER);
        pnlTengah.add(pnlPintasan, BorderLayout.EAST);

        pnlBeranda.add(pnlTopSection, BorderLayout.NORTH);
        pnlBeranda.add(pnlTengah, BorderLayout.CENTER);

        mulaiJamDigital();
    }

    private JPanel buatKartuStatistik(String judul, JLabel lblNilai, Color warnaAksen) {
        JPanel kartu = new JPanel(new GridLayout(2, 1, 0, 6));
        kartu.setBackground(Color.WHITE);
        kartu.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(4, 0, 0, 0, warnaAksen),
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 1, 1, 1, new Color(220, 224, 226)),
                BorderFactory.createEmptyBorder(12, 16, 14, 16)
            )
        ));

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblJudul.setForeground(new Color(108, 117, 125));

        lblNilai.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblNilai.setForeground(new Color(33, 37, 41));

        kartu.add(lblJudul);
        kartu.add(lblNilai);
        return kartu;
    }

    private void mulaiJamDigital() {
        DateTimeFormatter formatWaktu = DateTimeFormatter.ofPattern(
            "EEEE, dd MMMM yyyy | HH:mm:ss",
            Locale.forLanguageTag("id-ID")
        );
        lblJamDigital.setText(LocalDateTime.now().format(formatWaktu) + " WIB");
        Timer timerJam = new Timer(1000, e -> {
            lblJamDigital.setText(LocalDateTime.now().format(formatWaktu) + " WIB");
        });
        timerJam.start();
    }

    public void setHeader(String judul, String subjudul) {
        lblJudulHeader.setText(judul);
        lblSubjudulHeader.setText(subjudul);
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        desktopPane = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        menuBerkas = new javax.swing.JMenu();
        itemGantiSandi = new javax.swing.JMenuItem();
        itemKeluar = new javax.swing.JMenuItem();
        menuMasterData = new javax.swing.JMenu();
        itemBarang = new javax.swing.JMenuItem();
        itemKategori = new javax.swing.JMenuItem();
        itemPemasok = new javax.swing.JMenuItem();
        itemPengguna = new javax.swing.JMenuItem();
        menuTransaksi = new javax.swing.JMenu();
        itemPembelian = new javax.swing.JMenuItem();
        itemPenjualan = new javax.swing.JMenuItem();
        menuLaporan = new javax.swing.JMenu();
        itemLapPenjualan = new javax.swing.JMenuItem();
        itemLapStok = new javax.swing.JMenuItem();
        menuBantuan = new javax.swing.JMenu();
        itemPanduan = new javax.swing.JMenuItem();
        itemTentang = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout desktopPaneLayout = new javax.swing.GroupLayout(desktopPane);
        desktopPane.setLayout(desktopPaneLayout);
        desktopPaneLayout.setHorizontalGroup(
            desktopPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        desktopPaneLayout.setVerticalGroup(
            desktopPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 277, Short.MAX_VALUE)
        );

        menuBerkas.setText("Berkas");

        itemGantiSandi.setText("Ganti Kata Sandi");
        itemGantiSandi.addActionListener(this::itemGantiSandiActionPerformed);
        menuBerkas.add(itemGantiSandi);

        itemKeluar.setText("Keluar Aplikasi");
        menuBerkas.add(itemKeluar);

        jMenuBar1.add(menuBerkas);

        menuMasterData.setText("Master Data");

        itemBarang.setText("Data Barang");
        menuMasterData.add(itemBarang);

        itemKategori.setText("Data Kategori Barang");
        menuMasterData.add(itemKategori);

        itemPemasok.setText("Data Pemasok");
        menuMasterData.add(itemPemasok);

        itemPengguna.setText("Data Pengguna");
        menuMasterData.add(itemPengguna);

        jMenuBar1.add(menuMasterData);

        menuTransaksi.setText("Transaksi");

        itemPembelian.setText("Pembelian Stok");
        menuTransaksi.add(itemPembelian);

        itemPenjualan.setText("Penjualan Kasir");
        menuTransaksi.add(itemPenjualan);

        jMenuBar1.add(menuTransaksi);

        menuLaporan.setText("Laporan");

        itemLapPenjualan.setText("Laporan Penjualan");
        menuLaporan.add(itemLapPenjualan);

        itemLapStok.setText("Laporan Stok Riwayat Pembelian");
        menuLaporan.add(itemLapStok);

        jMenuBar1.add(menuLaporan);

        menuBantuan.setText("Bantuan");

        itemPanduan.setText("Panduan Pengguna");
        menuBantuan.add(itemPanduan);

        itemTentang.setText("Tentang Aplikasi PEPERBA");
        menuBantuan.add(itemTentang);

        jMenuBar1.add(menuBantuan);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(desktopPane)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(desktopPane)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void itemGantiSandiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemGantiSandiActionPerformed
        if (penggunaAktif == null) {
            JOptionPane.showMessageDialog(this, "Sesi pengguna tidak ditemukan. Silakan login terlebih dahulu.");
            return;
        }

        JPasswordField txtPassBaru = new JPasswordField();
        JPasswordField txtKonfirmasi = new JPasswordField();
        Object[] pesan = {
            "Kata Sandi Baru:", txtPassBaru,
            "Konfirmasi Kata Sandi Baru:", txtKonfirmasi
        };

        int opsi = JOptionPane.showConfirmDialog(
            this,
            pesan,
            "Ganti Kata Sandi - " + penggunaAktif.getNamaLengkap(),
            JOptionPane.OK_CANCEL_OPTION
        );

        if (opsi == JOptionPane.OK_OPTION) {
            String baru = new String(txtPassBaru.getPassword()).trim();
            String konfirm = new String(txtKonfirmasi.getPassword()).trim();

            if (baru.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Kata sandi baru tidak boleh kosong!");
                return;
            }
            if (!baru.equals(konfirm)) {
                JOptionPane.showMessageDialog(this, "Konfirmasi kata sandi tidak cocok!");
                return;
            }

            penggunaAktif.setPassword(baru);
            if (new PenggunaDAO().ubahDenganPassword(penggunaAktif)) {
                JOptionPane.showMessageDialog(this, "Kata sandi berhasil diperbarui.");
            } else {
                JOptionPane.showMessageDialog(this, "Gagal memperbarui kata sandi.");
            }
        }
    }//GEN-LAST:event_itemGantiSandiActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmUtama().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JDesktopPane desktopPane;
    private javax.swing.JMenuItem itemBarang;
    private javax.swing.JMenuItem itemGantiSandi;
    private javax.swing.JMenuItem itemKategori;
    private javax.swing.JMenuItem itemKeluar;
    private javax.swing.JMenuItem itemLapPenjualan;
    private javax.swing.JMenuItem itemLapStok;
    private javax.swing.JMenuItem itemPanduan;
    private javax.swing.JMenuItem itemPemasok;
    private javax.swing.JMenuItem itemPembelian;
    private javax.swing.JMenuItem itemPengguna;
    private javax.swing.JMenuItem itemPenjualan;
    private javax.swing.JMenuItem itemTentang;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu menuBantuan;
    private javax.swing.JMenu menuBerkas;
    private javax.swing.JMenu menuLaporan;
    private javax.swing.JMenu menuMasterData;
    private javax.swing.JMenu menuTransaksi;
    // End of variables declaration//GEN-END:variables
}
