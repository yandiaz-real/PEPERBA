package peperba.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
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
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.MenuSelectionManager;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.WindowConstants;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import javax.swing.table.DefaultTableModel;
import peperba.config.Koneksi;
import peperba.dao.KategoriDAO;
import peperba.dao.PenggunaDAO;
import peperba.model.Kategori;
import peperba.model.Pengguna;

public class FrmKasir extends JFrame {

    private Pengguna penggunaAktif;
    private JPanel pnlKonten;
    private JLabel lblJudulHeader;
    private JLabel lblSubjudulHeader;
    private JLabel lblInfoKasir;
    private JLabel lblJamDigital;

    private JTextField txtCariBarang;
    private JComboBox<Kategori> cmbKategori;
    private DefaultTableModel modelStokBarang;

    public FrmKasir() {
        initUI();
        bukaTransaksiKasir();
        setTitle("PEPERBA - Kasir Warung Bi Icih");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    public FrmKasir(Pengguna pengguna) {
        this.penggunaAktif = pengguna;
        initUI();
        if (pengguna != null) {
            lblInfoKasir.setText("Kasir: " + pengguna.getNamaLengkap() + " (KASIR)");
            setTitle("PEPERBA - Kasir (" + pengguna.getNamaLengkap() + ")");
        }
        bukaTransaksiKasir();
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void initUI() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1200, 720);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel pnlHeader = new JPanel(new BorderLayout(12, 0));
        pnlHeader.setBackground(new Color(25, 111, 61));
        pnlHeader.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JPanel pnlHeaderKiri = new JPanel(new GridLayout(2, 1, 0, 4));
        pnlHeaderKiri.setOpaque(false);

        lblJudulHeader = new JLabel("PEPERBA - Kasir Warung Bi Icih");
        lblJudulHeader.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblJudulHeader.setForeground(Color.WHITE);

        lblSubjudulHeader = new JLabel("Dusun Wage, Desa Cidahu, Kec. Cidahu, Kab. Kuningan, Jawa Barat");
        lblSubjudulHeader.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubjudulHeader.setForeground(Color.WHITE);

        pnlHeaderKiri.add(lblJudulHeader);
        pnlHeaderKiri.add(lblSubjudulHeader);

        JPanel pnlHeaderKanan = new JPanel(new GridLayout(2, 1, 0, 4));
        pnlHeaderKanan.setOpaque(false);

        lblInfoKasir = new JLabel("Kasir: Penjaga Warung (KASIR)", SwingConstants.RIGHT);
        lblInfoKasir.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblInfoKasir.setForeground(Color.WHITE);

        lblJamDigital = new JLabel("", SwingConstants.RIGHT);
        lblJamDigital.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblJamDigital.setForeground(new Color(213, 245, 227));

        pnlHeaderKanan.add(lblInfoKasir);
        pnlHeaderKanan.add(lblJamDigital);

        pnlHeader.add(pnlHeaderKiri, BorderLayout.CENTER);
        pnlHeader.add(pnlHeaderKanan, BorderLayout.EAST);

        JMenuBar menuBar = buatMenuBarKasir();

        JPanel pnlAtas = new JPanel(new BorderLayout());
        pnlAtas.add(pnlHeader, BorderLayout.NORTH);
        pnlAtas.add(menuBar, BorderLayout.SOUTH);

        pnlKonten = new JPanel(new BorderLayout());
        pnlKonten.setBackground(new Color(236, 240, 241));

        add(pnlAtas, BorderLayout.NORTH);
        add(pnlKonten, BorderLayout.CENTER);

        mulaiJamDigital();
    }

    private JMenuBar buatMenuBarKasir() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBorder(BorderFactory.createEmptyBorder(4, 16, 4, 16));

        JMenu menuTransaksi = new JMenu("Transaksi Kasir");
        menuTransaksi.addMenuListener(new MenuListener() {
            @Override
            public void menuSelected(MenuEvent e) {
                bukaTransaksiKasir();
                MenuSelectionManager.defaultManager().clearSelectedPath();
            }

            @Override
            public void menuDeselected(MenuEvent e) {
            }

            @Override
            public void menuCanceled(MenuEvent e) {
            }
        });

        JMenu menuCekStok = new JMenu("Cek Stok & Harga Barang");
        menuCekStok.addMenuListener(new MenuListener() {
            @Override
            public void menuSelected(MenuEvent e) {
                bukaCekStokBarang();
                MenuSelectionManager.defaultManager().clearSelectedPath();
            }

            @Override
            public void menuDeselected(MenuEvent e) {
            }

            @Override
            public void menuCanceled(MenuEvent e) {
            }
        });

        JMenu menuBerkas = new JMenu("Berkas");
        JMenuItem itemGantiSandi = new JMenuItem("Ganti Kata Sandi");
        JMenuItem itemKeluar = new JMenuItem("Logout / Keluar Aplikasi");
        menuBerkas.add(itemGantiSandi);
        menuBerkas.add(itemKeluar);

        JMenu menuBantuan = new JMenu("Bantuan");
        JMenuItem itemPanduan = new JMenuItem("Panduan Kasir");
        JMenuItem itemTentang = new JMenuItem("Tentang Aplikasi PEPERBA");
        menuBantuan.add(itemPanduan);
        menuBantuan.add(itemTentang);

        itemGantiSandi.addActionListener(e -> gantiKataSandi());
        itemKeluar.addActionListener(e -> keluarAplikasi());
        itemPanduan.addActionListener(e -> tampilkanPanduan());
        itemTentang.addActionListener(e -> JOptionPane.showMessageDialog(
            this,
            "PEPERBA v1.0 - Modul Kasir\n"
            + "UMKM Warung Bi Icih - Desa Cidahu, Kuningan\n\n"
            + "Dikembangkan oleh: Azril Yandi Nur'hidayat (20250810100)",
            "Tentang Aplikasi PEPERBA",
            JOptionPane.INFORMATION_MESSAGE
        ));

        menuBar.add(menuTransaksi);
        menuBar.add(Box.createHorizontalStrut(32));
        menuBar.add(menuCekStok);
        menuBar.add(Box.createHorizontalStrut(32));
        menuBar.add(menuBerkas);
        menuBar.add(Box.createHorizontalStrut(32));
        menuBar.add(menuBantuan);

        return menuBar;
    }

    private void tampilkanPanel(JPanel panelBaru, String judul, String subjudul) {
        pnlKonten.removeAll();
        pnlKonten.add(panelBaru, BorderLayout.CENTER);
        lblJudulHeader.setText(judul);
        lblSubjudulHeader.setText(subjudul);
        pnlKonten.revalidate();
        pnlKonten.repaint();
    }

    private void bukaTransaksiKasir() {
        tampilkanPanel(
            new PnlPenjualan(penggunaAktif),
            "PEPERBA - Kasir Warung Bi Icih",
            "Dusun Wage, Desa Cidahu, Kec. Cidahu, Kab. Kuningan, Jawa Barat"
        );
    }

    private void bukaCekStokBarang() {
        JPanel pnlStok = new JPanel(new BorderLayout(0, 14));
        pnlStok.setBackground(new Color(236, 240, 241));
        pnlStok.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel pnlKartu = new JPanel(new BorderLayout(0, 14));
        pnlKartu.setBackground(Color.WHITE);
        pnlKartu.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));

        JPanel pnlAtas = new JPanel(new BorderLayout(10, 0));
        pnlAtas.setOpaque(false);

        JLabel lblJudul = new JLabel("Daftar Ketersediaan Stok & Harga Barang (Real-Time)");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblJudul.setForeground(new Color(33, 37, 41));

        JPanel pnlCari = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        pnlCari.setOpaque(false);

        cmbKategori = new JComboBox<>();
        cmbKategori.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbKategori.setPreferredSize(new Dimension(170, 32));

        Kategori semua = new Kategori();
        semua.setIdKategori(0);
        semua.setNamaKategori("Semua Kategori");
        cmbKategori.addItem(semua);
        for (Kategori k : new KategoriDAO().getAll()) {
            cmbKategori.addItem(k);
        }

        txtCariBarang = new JTextField(18);
        txtCariBarang.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCariBarang.setPreferredSize(new Dimension(200, 32));

        JButton btnTelusuri = new JButton("Telusuri");
        btnTelusuri.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnTelusuri.setBackground(new Color(25, 111, 61));
        btnTelusuri.setForeground(Color.WHITE);
        btnTelusuri.setFocusPainted(false);
        btnTelusuri.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnTelusuri.setPreferredSize(new Dimension(95, 32));

        pnlCari.add(new JLabel("Kategori:"));
        pnlCari.add(cmbKategori);
        pnlCari.add(new JLabel("Cari:"));
        pnlCari.add(txtCariBarang);
        pnlCari.add(btnTelusuri);

        pnlAtas.add(lblJudul, BorderLayout.WEST);
        pnlAtas.add(pnlCari, BorderLayout.EAST);

        modelStokBarang = new DefaultTableModel(
            new Object[][]{},
            new String[]{"Kode Barang", "Nama Barang", "Kategori", "Harga Jual", "Sisa Stok", "Kedaluwarsa"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable tblBarang = new JTable(modelStokBarang);
        tblBarang.setRowHeight(30);
        tblBarang.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblBarang.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblBarang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        StatusBarangRenderer.terapkan(tblBarang, 4, 5);

        btnTelusuri.addActionListener(e -> muatDataStokKasir());
        txtCariBarang.addActionListener(e -> muatDataStokKasir());
        cmbKategori.addActionListener(e -> muatDataStokKasir());

        pnlKartu.add(pnlAtas, BorderLayout.NORTH);
        pnlKartu.add(new JScrollPane(tblBarang), BorderLayout.CENTER);
        pnlKartu.add(StatusBarangRenderer.buatKeteranganWarna(), BorderLayout.SOUTH);
        pnlStok.add(pnlKartu, BorderLayout.CENTER);

        muatDataStokKasir();

        tampilkanPanel(
            pnlStok,
            "PEPERBA - Cek Ketersediaan Stok Barang",
            "Cari harga jual dan sisa stok barang yang tersedia di Warung Bi Icih"
        );
    }

    private void muatDataStokKasir() {
        if (modelStokBarang == null) {
            return;
        }
        modelStokBarang.setRowCount(0);

        String keyword = txtCariBarang.getText().trim();
        if (keyword.toUpperCase().startsWith("BRG-")) {
            keyword = keyword.substring(4).replaceFirst("^0+(?!$)", "");
        }
        Kategori kat = (Kategori) cmbKategori.getSelectedItem();
        int idKat = kat != null ? kat.getIdKategori() : 0;

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT b.id_barang, b.nama_barang, k.nama_kategori, b.harga_jual, b.stok, b.tanggal_kedaluwarsa ");
        sql.append("FROM barang b LEFT JOIN kategori_barang k ON b.id_kategori = k.id_kategori ");
        sql.append("WHERE (b.nama_barang LIKE ? OR CAST(b.id_barang AS CHAR) LIKE ?) ");
        if (idKat > 0) {
            sql.append("AND b.id_kategori = ? ");
        }
        sql.append("ORDER BY b.nama_barang ASC");

        NumberFormat nf = NumberFormat.getInstance(Locale.forLanguageTag("id-ID"));

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            String pola = "%" + keyword + "%";
            ps.setString(1, pola);
            ps.setString(2, pola);
            if (idKat > 0) {
                ps.setInt(3, idKat);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String exp = rs.getString("tanggal_kedaluwarsa");
                    modelStokBarang.addRow(new Object[]{
                        String.format("BRG-%03d", rs.getInt("id_barang")),
                        rs.getString("nama_barang"),
                        rs.getString("nama_kategori") != null ? rs.getString("nama_kategori") : "-",
                        "Rp " + nf.format(rs.getInt("harga_jual")),
                        rs.getInt("stok"),
                        exp != null ? exp : "-"
                    });
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat data stok kasir: " + e.getMessage());
        }
    }

    private void gantiKataSandi() {
        if (penggunaAktif == null) {
            JOptionPane.showMessageDialog(this, "Sesi kasir tidak ditemukan. Silakan login ulang.");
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
    }

    private void keluarAplikasi() {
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
    }

    private void tampilkanPanduan() {
        String panduan = "PANDUAN KASIR - WARUNG BI ICIH\n\n"
                + "1. Transaksi Kasir: Pilih barang yang dibeli pelanggan, atur jumlah beli, lalu klik Tambah.\n"
                + "2. Ubah / Hapus Item: Klik baris barang pada keranjang belanjaan jika ingin mengubah jumlah atau menghapus.\n"
                + "3. Pembayaran: Masukkan nominal uang tunai pada kolom Bayar Tunai, lalu klik Bayar & Simpan.\n"
                + "4. Cetak Nota: Klik Cetak Transaksi untuk menampilkan dan mencetak struk belanja pelanggan.\n"
                + "5. Cek Stok & Harga Barang: Gunakan menu Cek Stok untuk melihat harga jual dan sisa stok barang.";
        JOptionPane.showMessageDialog(this, panduan, "Panduan Kasir", JOptionPane.INFORMATION_MESSAGE);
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

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FrmKasir().setVisible(true));
    }
}