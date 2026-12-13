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
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import peperba.dao.BarangDAO;
import peperba.dao.KategoriDAO;
import peperba.dao.PemasokDAO;
import peperba.model.Barang;
import peperba.model.Kategori;
import peperba.model.Pemasok;
/**
 *
 * @author Lenovo
 */
public class PnlBarang extends javax.swing.JPanel {
    private final BarangDAO dao = new BarangDAO();
    private final KategoriDAO kategoriDAO = new KategoriDAO();
    private final PemasokDAO pemasokDAO = new PemasokDAO();
    private DefaultTableModel modelTabel;

    private JTextField txtIdBarang;
    private JTextField txtNamaBarang;
    private JComboBox<Kategori> cmbKategori;
    private JComboBox<Pemasok> cmbPemasok;
    private JTextField txtHargaBeli;
    private JTextField txtHargaJual;
    private JSpinner spnStok;
    private JPanel pnlTanggalKedaluwarsa;
    private JTextField txtTanggalKedaluwarsa;
    private JButton btnKalender;
    private JTextField txtCari;

    private JButton btnSimpan;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBatal;
    private JButton btnTelusuri;

    private JTable tblBarang;

    public PnlBarang() {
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
        pnlKiri.setPreferredSize(new Dimension(375, 0));
        pnlKiri.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 224, 226)),
            BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));

        JLabel lblJudulForm = new JLabel("Form Data Barang");
        lblJudulForm.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblJudulForm.setForeground(new Color(33, 37, 41));

        JPanel pnlInput = new JPanel(new GridBagLayout());
        pnlInput.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("ID Barang (Otomatis)"), gbc);

        txtIdBarang = new JTextField();
        txtIdBarang.setEditable(false);
        txtIdBarang.setBackground(new Color(245, 246, 248));
        txtIdBarang.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtIdBarang.setPreferredSize(new Dimension(0, 32));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 10, 0);
        pnlInput.add(txtIdBarang, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Nama Barang *"), gbc);

        txtNamaBarang = new JTextField();
        txtNamaBarang.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtNamaBarang.setPreferredSize(new Dimension(0, 32));
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 10, 0);
        pnlInput.add(txtNamaBarang, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 4, 8);
        pnlInput.add(buatLabel("Kategori *"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Pemasok *"), gbc);

        cmbKategori = new JComboBox<>();
        cmbKategori.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbKategori.setPreferredSize(new Dimension(0, 32));
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 10, 8);
        pnlInput.add(cmbKategori, gbc);

        cmbPemasok = new JComboBox<>();
        cmbPemasok.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbPemasok.setPreferredSize(new Dimension(0, 32));
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.insets = new Insets(0, 0, 10, 0);
        pnlInput.add(cmbPemasok, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 4, 8);
        pnlInput.add(buatLabel("Harga Beli (Rp) *"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 6;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Harga Jual (Rp) *"), gbc);

        txtHargaBeli = new JTextField();
        txtHargaBeli.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtHargaBeli.setPreferredSize(new Dimension(0, 32));
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 10, 8);
        pnlInput.add(txtHargaBeli, gbc);

        txtHargaJual = new JTextField();
        txtHargaJual.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtHargaJual.setPreferredSize(new Dimension(0, 32));
        gbc.gridx = 1;
        gbc.gridy = 7;
        gbc.insets = new Insets(0, 0, 10, 0);
        pnlInput.add(txtHargaJual, gbc);

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.insets = new Insets(0, 0, 4, 8);
        pnlInput.add(buatLabel("Stok *"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 8;
        gbc.insets = new Insets(0, 0, 4, 0);
        pnlInput.add(buatLabel("Tanggal Kedaluwarsa"), gbc);

        spnStok = new JSpinner(new SpinnerNumberModel(0, 0, 999999, 1));
        spnStok.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        spnStok.setPreferredSize(new Dimension(0, 32));
        JSpinner.DefaultEditor editorStok = (JSpinner.DefaultEditor) spnStok.getEditor();
        editorStok.getTextField().setHorizontalAlignment(SwingConstants.LEFT);
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.insets = new Insets(0, 0, 16, 8);
        pnlInput.add(spnStok, gbc);

        pnlTanggalKedaluwarsa = new JPanel(new BorderLayout());
        pnlTanggalKedaluwarsa.setPreferredSize(new Dimension(0, 32));
        pnlTanggalKedaluwarsa.setBackground(Color.WHITE);
        pnlTanggalKedaluwarsa.setBorder(BorderFactory.createLineBorder(new Color(160, 168, 176), 1));

        txtTanggalKedaluwarsa = new JTextField();
        txtTanggalKedaluwarsa.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtTanggalKedaluwarsa.setBackground(Color.WHITE);
        txtTanggalKedaluwarsa.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 6));
        txtTanggalKedaluwarsa.setToolTipText("Klik ikon kalender di samping atau ketik YYYY-MM-DD");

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
        btnKalender.setToolTipText("Pilih tanggal kedaluwarsa");

        pnlTanggalKedaluwarsa.add(txtTanggalKedaluwarsa, BorderLayout.CENTER);
        pnlTanggalKedaluwarsa.add(btnKalender, BorderLayout.EAST);

        gbc.gridx = 1;
        gbc.gridy = 9;
        gbc.insets = new Insets(0, 0, 16, 0);
        pnlInput.add(pnlTanggalKedaluwarsa, gbc);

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

        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.gridy = 10;
        gbc.insets = new Insets(0, 0, 0, 0);
        pnlInput.add(pnlTombol, gbc);

        JPanel pnlWadahForm = new JPanel(new BorderLayout());
        pnlWadahForm.setOpaque(false);
        pnlWadahForm.add(pnlInput, BorderLayout.NORTH);

        JLabel lblInfo = new JLabel("<html><body style='color:#6c757d;font-size:11px;'>Gunakan panah atas/bawah untuk mengatur stok, dan klik ikon kalender untuk memilih tanggal kedaluwarsa (boleh dikosongkan).</body></html>");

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

        JLabel lblJudulTabel = new JLabel("Daftar Barang Dagangan");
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
            new String[]{"ID Barang", "Nama Barang", "Kategori", "Pemasok", "Harga Beli", "Harga Jual", "Stok", "Kedaluwarsa"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblBarang = new JTable(modelTabel);
        tblBarang.setRowHeight(30);
        tblBarang.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblBarang.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblBarang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        tblBarang.getColumnModel().getColumn(0).setMinWidth(85);
        tblBarang.getColumnModel().getColumn(0).setMaxWidth(95);
        tblBarang.getColumnModel().getColumn(6).setMaxWidth(55);
        tblBarang.getColumnModel().getColumn(7).setMinWidth(155);
        tblBarang.getColumnModel().getColumn(7).setMaxWidth(175);

        StatusBarangRenderer.terapkan(tblBarang, 6, 7);

        JScrollPane scrollTabel = new JScrollPane(tblBarang);
        scrollTabel.getViewport().setBackground(Color.WHITE);

        pnlKanan.add(pnlAtasTabel, BorderLayout.NORTH);
        pnlKanan.add(scrollTabel, BorderLayout.CENTER);
        pnlKanan.add(StatusBarangRenderer.buatKeteranganWarna(), BorderLayout.SOUTH);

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
            String teks = txtTanggalKedaluwarsa.getText().trim();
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

                if (kandidat.equals(tanggalTerpilih) && !txtTanggalKedaluwarsa.getText().trim().isEmpty()) {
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
                    txtTanggalKedaluwarsa.setText(kandidat.toString());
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

        JPanel pnlBawah = new JPanel(new GridLayout(1, 2, 6, 0));
        pnlBawah.setOpaque(false);

        JButton btnHariIni = new JButton("Hari Ini");
        btnHariIni.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnHariIni.setBackground(new Color(25, 111, 61));
        btnHariIni.setForeground(Color.WHITE);
        btnHariIni.setFocusPainted(false);
        btnHariIni.addActionListener(e -> {
            txtTanggalKedaluwarsa.setText(LocalDate.now().toString());
            popup.setVisible(false);
        });

        JButton btnKosong = new JButton("Kosongkan");
        btnKosong.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btnKosong.setBackground(new Color(108, 117, 125));
        btnKosong.setForeground(Color.WHITE);
        btnKosong.setFocusPainted(false);
        btnKosong.addActionListener(e -> {
            txtTanggalKedaluwarsa.setText("");
            popup.setVisible(false);
        });

        pnlBawah.add(btnHariIni);
        pnlBawah.add(btnKosong);

        pnlKalender.add(pnlHeader, BorderLayout.NORTH);
        pnlKalender.add(pnlHari, BorderLayout.CENTER);
        pnlKalender.add(pnlBawah, BorderLayout.SOUTH);

        popup.add(pnlKalender);
        perbaruiGrid.run();
        popup.show(pnlTanggalKedaluwarsa, 0, pnlTanggalKedaluwarsa.getHeight());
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
        cmbKategori.removeAllItems();
        for (Kategori k : kategoriDAO.getAll()) {
            cmbKategori.addItem(k);
        }

        cmbPemasok.removeAllItems();
        for (Pemasok p : pemasokDAO.getAll()) {
            cmbPemasok.addItem(p);
        }
    }

    private void pasangEvent() {
        btnKalender.addActionListener(e -> tampilkanPopupKalender());
        btnSimpan.addActionListener(e -> simpanData());
        btnUbah.addActionListener(e -> ubahData());
        btnHapus.addActionListener(e -> hapusData());
        btnBatal.addActionListener(e -> {
            muatDropdown();
            resetForm();
            tampilData("");
        });
        btnTelusuri.addActionListener(e -> tampilData(txtCari.getText().trim()));
        txtCari.addActionListener(e -> tampilData(txtCari.getText().trim()));

        tblBarang.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                pilihBarisTabel();
            }
        });
    }

    private void tampilData(String keyword) {
        modelTabel.setRowCount(0);
        String kataKunci = keyword.toUpperCase().startsWith("BRG-")
                ? keyword.substring(4).replaceFirst("^0+(?!$)", "")
                : keyword;

        List<Barang> daftar = kataKunci.isEmpty() ? dao.getAll() : dao.cari(kataKunci);

        for (Barang b : daftar) {
            String kodeFormat = String.format("BRG-%03d", b.getIdBarang());
            String tglExp = (b.getTanggalKedaluwarsa() != null && !b.getTanggalKedaluwarsa().isEmpty())
                    ? b.getTanggalKedaluwarsa()
                    : "-";

            modelTabel.addRow(new Object[]{
                kodeFormat,
                b.getNamaBarang(),
                b.getNamaKategori() != null ? b.getNamaKategori() : "-",
                b.getNamaPemasok() != null ? b.getNamaPemasok() : "-",
                formatRupiah(b.getHargaBeli()),
                formatRupiah(b.getHargaJual()),
                b.getStok(),
                tglExp
            });
        }
    }

    private void resetForm() {
        txtIdBarang.setText("");
        txtNamaBarang.setText("");
        if (cmbKategori.getItemCount() > 0) {
            cmbKategori.setSelectedIndex(0);
        }
        if (cmbPemasok.getItemCount() > 0) {
            cmbPemasok.setSelectedIndex(0);
        }
        txtHargaBeli.setText("");
        txtHargaJual.setText("");
        spnStok.setValue(0);
        txtTanggalKedaluwarsa.setText("");
        txtCari.setText("");
        tblBarang.clearSelection();
        btnSimpan.setEnabled(true);
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
        txtNamaBarang.requestFocus();
    }

    private void pilihBarisTabel() {
        int baris = tblBarang.getSelectedRow();
        if (baris >= 0) {
            txtIdBarang.setText(modelTabel.getValueAt(baris, 0).toString());
            txtNamaBarang.setText(modelTabel.getValueAt(baris, 1).toString());

            String namaKat = modelTabel.getValueAt(baris, 2).toString();
            for (int i = 0; i < cmbKategori.getItemCount(); i++) {
                if (cmbKategori.getItemAt(i).getNamaKategori().equals(namaKat)) {
                    cmbKategori.setSelectedIndex(i);
                    break;
                }
            }

            String namaPms = modelTabel.getValueAt(baris, 3).toString();
            for (int i = 0; i < cmbPemasok.getItemCount(); i++) {
                if (cmbPemasok.getItemAt(i).getNamaPemasok().equals(namaPms)) {
                    cmbPemasok.setSelectedIndex(i);
                    break;
                }
            }

            txtHargaBeli.setText(modelTabel.getValueAt(baris, 4).toString().replaceAll("[^0-9]", ""));
            txtHargaJual.setText(modelTabel.getValueAt(baris, 5).toString().replaceAll("[^0-9]", ""));
            spnStok.setValue(Integer.parseInt(modelTabel.getValueAt(baris, 6).toString()));

            String exp = modelTabel.getValueAt(baris, 7).toString();
            txtTanggalKedaluwarsa.setText("-".equals(exp) ? "" : exp);

            btnSimpan.setEnabled(false);
            btnUbah.setEnabled(true);
            btnHapus.setEnabled(true);
        }
    }

    private Barang ambilInputForm(int idBarang) {
        String nama = txtNamaBarang.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama barang wajib diisi!");
            txtNamaBarang.requestFocus();
            return null;
        }

        Kategori kat = (Kategori) cmbKategori.getSelectedItem();
        if (kat == null) {
            JOptionPane.showMessageDialog(this, 
                    "Pilih kategori terlebih dahulu! (Isi Data Kategori jika masih kosong)");
            return null;
        }

        Pemasok pms = (Pemasok) cmbPemasok.getSelectedItem();
        if (pms == null) {
            JOptionPane.showMessageDialog(this,
                    "Pilih pemasok terlebih dahulu! (Isi Data Pemasok jika masih kosong)");
            return null;
        }

        int hargaBeli, hargaJual, stok;
        try {
            hargaBeli = Integer.parseInt(txtHargaBeli.getText().trim());
            hargaJual = Integer.parseInt(txtHargaJual.getText().trim());
            if (hargaBeli < 0 || hargaJual < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga beli dan harga jual harus berupa angka bulat positif!");
            return null;
        }

        try {
            spnStok.commitEdit();
            stok = (Integer) spnStok.getValue();
            if (stok < 0) {
                throw new NumberFormatException();
            }
        } catch (ParseException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Stok harus berupa angka bulat positif!");
            return null;
        }

        String tglExp = txtTanggalKedaluwarsa.getText().trim();
        if (!tglExp.isEmpty()) {
            try {
                Date.valueOf(tglExp);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this,
                    "Format tanggal kedaluwarsa harus YYYY-MM-DD (contoh: 2027-08-15)!");
                txtTanggalKedaluwarsa.requestFocus();
                return null;
            }
        }

        return new Barang(
            idBarang,
            nama,
            kat.getIdKategori(),
            kat.getNamaKategori(),
            pms.getIdPemasok(),
            pms.getNamaPemasok(),
            hargaBeli,
            hargaJual,
            stok,
            tglExp
        );
    }

    private void simpanData() {
        Barang b = ambilInputForm(0);
        if (b == null) {
            return;
        }

        if (dao.tambah(b)) {
            JOptionPane.showMessageDialog(this, "Data barang berhasil disimpan.");
            resetForm();
            tampilData("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data barang.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ubahData() {
        if (txtIdBarang.getText().isEmpty()) {
            return;
        }
        int idAsli = Integer.parseInt(txtIdBarang.getText().replaceAll("[^0-9]", ""));
        Barang b = ambilInputForm(idAsli);
        if (b == null) {
            return;
        }

        if (dao.ubah(b)) {
            JOptionPane.showMessageDialog(this, "Data barang berhasil diperbarui.");
            resetForm();
            tampilData("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data barang.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void hapusData() {
        if (txtIdBarang.getText().isEmpty()) {
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus barang \"" + txtNamaBarang.getText() + "\"?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            int idAsli = Integer.parseInt(txtIdBarang.getText().replaceAll("[^0-9]", ""));
            String hasil = dao.hapus(idAsli);

            if ("OK".equals(hasil)) {
                JOptionPane.showMessageDialog(this, "Data barang berhasil dihapus.");
                resetForm();
                tampilData("");
            } else if ("DIPAKAI".equals(hasil)) {
                JOptionPane.showMessageDialog(this,
                    "Barang tidak dapat dihapus karena sudah tercatat pada transaksi pembelian atau penjualan!",
                    "Peringatan Relasi Data", JOptionPane.WARNING_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data barang.", "Kesalahan", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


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
