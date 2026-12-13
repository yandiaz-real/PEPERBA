/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peperba.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import peperba.config.Koneksi;
import peperba.model.DetailPenjualan;
import peperba.model.Pembelian;
import peperba.model.Penjualan;

public class LaporanDAO {

    public List<Object[]> getLaporanPenjualan(String tglAwal, String tglAkhir) {
        List<Object[]> daftar = new ArrayList<>();
        String sql = "SELECT pj.id_penjualan, pj.tanggal_penjualan, pg.nama_lengkap, "
                   + "pj.total_harga, pj.bayar, pj.kembalian, "
                   + "COALESCE(SUM(dp.subtotal - (dp.jumlah_beli * b.harga_beli)), 0) AS keuntungan "
                   + "FROM penjualan pj "
                   + "LEFT JOIN pengguna pg ON pj.id_pengguna = pg.id_pengguna "
                   + "LEFT JOIN detail_penjualan dp ON pj.id_penjualan = dp.id_penjualan "
                   + "LEFT JOIN barang b ON dp.id_barang = b.id_barang "
                   + "WHERE DATE(pj.tanggal_penjualan) BETWEEN ? AND ? "
                   + "GROUP BY pj.id_penjualan, pj.tanggal_penjualan, pg.nama_lengkap, "
                   + "pj.total_harga, pj.bayar, pj.kembalian "
                   + "ORDER BY pj.id_penjualan DESC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(tglAwal));
            ps.setDate(2, Date.valueOf(tglAkhir));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Object[]{
                        rs.getInt("id_penjualan"),
                        rs.getString("tanggal_penjualan"),
                        rs.getString("nama_lengkap"),
                        rs.getInt("total_harga"),
                        rs.getInt("bayar"),
                        rs.getInt("kembalian"),
                        rs.getInt("keuntungan")
                    });
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat laporan penjualan: " + e.getMessage());
        }
        return daftar;
    }

    public List<Object[]> getDetailBarangTerjual(int idPenjualan) {
        List<Object[]> daftar = new ArrayList<>();
        String sql = "SELECT b.id_barang, b.nama_barang, b.harga_beli, "
                   + "CASE WHEN dp.jumlah_beli > 0 THEN (dp.subtotal / dp.jumlah_beli) ELSE b.harga_jual END AS harga_jual_nota, "
                   + "dp.jumlah_beli, dp.subtotal, "
                   + "(dp.subtotal - (dp.jumlah_beli * b.harga_beli)) AS keuntungan "
                   + "FROM detail_penjualan dp "
                   + "LEFT JOIN barang b ON dp.id_barang = b.id_barang "
                   + "WHERE dp.id_penjualan = ? "
                   + "ORDER BY dp.id_detail_penjualan ASC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPenjualan);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Object[]{
                        rs.getInt("id_barang"),
                        rs.getString("nama_barang"),
                        rs.getInt("harga_beli"),
                        rs.getInt("harga_jual_nota"),
                        rs.getInt("jumlah_beli"),
                        rs.getInt("subtotal"),
                        rs.getInt("keuntungan")
                    });
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat detail barang terjual: " + e.getMessage());
        }
        return daftar;
    }

    public List<Object[]> getRekapBarangTerjual(String tglAwal, String tglAkhir) {
        List<Object[]> daftar = new ArrayList<>();
        String sql = "SELECT b.id_barang, b.nama_barang, "
                   + "SUM(dp.jumlah_beli) AS total_terjual, "
                   + "SUM(dp.subtotal) AS total_omzet, "
                   + "SUM(dp.subtotal - (dp.jumlah_beli * b.harga_beli)) AS total_keuntungan "
                   + "FROM detail_penjualan dp "
                   + "INNER JOIN penjualan pj ON dp.id_penjualan = pj.id_penjualan "
                   + "INNER JOIN barang b ON dp.id_barang = b.id_barang "
                   + "WHERE DATE(pj.tanggal_penjualan) BETWEEN ? AND ? "
                   + "GROUP BY b.id_barang, b.nama_barang "
                   + "ORDER BY total_terjual DESC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(tglAwal));
            ps.setDate(2, Date.valueOf(tglAkhir));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Object[]{
                        rs.getInt("id_barang"),
                        rs.getString("nama_barang"),
                        rs.getInt("total_terjual"),
                        rs.getInt("total_omzet"),
                        rs.getInt("total_keuntungan")
                    });
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat rekap barang terjual: " + e.getMessage());
        }
        return daftar;
    }

    public List<Object[]> getLaporanStok(String keyword, int idKategori, int idPemasok) {
        List<Object[]> daftar = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT b.id_barang, b.nama_barang, k.nama_kategori, p.nama_pemasok, ");
        sql.append("b.harga_beli, b.harga_jual, b.stok, b.tanggal_kedaluwarsa ");
        sql.append("FROM barang b ");
        sql.append("LEFT JOIN kategori_barang k ON b.id_kategori = k.id_kategori ");
        sql.append("LEFT JOIN pemasok p ON b.id_pemasok = p.id_pemasok ");
        sql.append("WHERE (b.nama_barang LIKE ? OR CAST(b.id_barang AS CHAR) LIKE ?) ");

        if (idKategori > 0) {
            sql.append("AND b.id_kategori = ? ");
        }
        if (idPemasok > 0) {
            sql.append("AND b.id_pemasok = ? ");
        }
        sql.append("ORDER BY b.stok ASC, b.id_barang ASC");

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            String pola = "%" + keyword + "%";
            ps.setString(1, pola);
            ps.setString(2, pola);

            int idx = 3;
            if (idKategori > 0) {
                ps.setInt(idx++, idKategori);
            }
            if (idPemasok > 0) {
                ps.setInt(idx, idPemasok);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Object[]{
                        rs.getInt("id_barang"),
                        rs.getString("nama_barang"),
                        rs.getString("nama_kategori"),
                        rs.getString("nama_pemasok"),
                        rs.getInt("harga_beli"),
                        rs.getInt("harga_jual"),
                        rs.getInt("stok"),
                        rs.getString("tanggal_kedaluwarsa")
                    });
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat laporan stok: " + e.getMessage());
        }
        return daftar;
    }

    public List<Pembelian> getLaporanPembelian(int idPemasok, String tglAwal, String tglAkhir) {
        List<Pembelian> daftar = new ArrayList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT pb.id_pembelian, pb.tanggal_pembelian, pb.id_pemasok, pm.nama_pemasok, ");
        sql.append("pb.id_pengguna, pg.nama_lengkap, pb.total_biaya ");
        sql.append("FROM pembelian pb ");
        sql.append("LEFT JOIN pemasok pm ON pb.id_pemasok = pm.id_pemasok ");
        sql.append("LEFT JOIN pengguna pg ON pb.id_pengguna = pg.id_pengguna ");
        sql.append("WHERE DATE(pb.tanggal_pembelian) BETWEEN ? AND ? ");

        if (idPemasok > 0) {
            sql.append("AND pb.id_pemasok = ? ");
        }
        sql.append("ORDER BY pb.id_pembelian DESC");

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            ps.setDate(1, Date.valueOf(tglAwal));
            ps.setDate(2, Date.valueOf(tglAkhir));
            if (idPemasok > 0) {
                ps.setInt(3, idPemasok);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Pembelian(
                        rs.getInt("id_pembelian"),
                        rs.getString("tanggal_pembelian"),
                        rs.getInt("id_pemasok"),
                        rs.getString("nama_pemasok"),
                        rs.getInt("id_pengguna"),
                        rs.getString("nama_lengkap"),
                        rs.getInt("total_biaya")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat laporan pembelian: " + e.getMessage());
        }
        return daftar;
    }

    public List<Penjualan> getDaftarPenjualan(String tglAwal, String tglAkhir) {
        List<Penjualan> daftar = new ArrayList<>();
        String sql = "SELECT pj.id_penjualan, pj.tanggal_penjualan, pj.total_harga, pj.bayar, pj.kembalian, "
                   + "pj.id_pengguna, pg.nama_lengkap "
                   + "FROM penjualan pj "
                   + "LEFT JOIN pengguna pg ON pj.id_pengguna = pg.id_pengguna "
                   + "WHERE DATE(pj.tanggal_penjualan) BETWEEN ? AND ? "
                   + "ORDER BY pj.id_penjualan DESC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(tglAwal));
            ps.setDate(2, Date.valueOf(tglAkhir));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Penjualan(
                        rs.getInt("id_penjualan"),
                        rs.getString("tanggal_penjualan"),
                        rs.getInt("total_harga"),
                        rs.getInt("bayar"),
                        rs.getInt("kembalian"),
                        rs.getInt("id_pengguna"),
                        rs.getString("nama_lengkap")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat daftar penjualan: " + e.getMessage());
        }
        return daftar;
    }

    public List<DetailPenjualan> getDetailModel(int idPenjualan) {
        List<DetailPenjualan> daftar = new ArrayList<>();
        String sql = "SELECT dp.id_detail_penjualan, dp.id_penjualan, dp.id_barang, b.nama_barang, "
                   + "b.harga_jual, dp.jumlah_beli, dp.subtotal "
                   + "FROM detail_penjualan dp "
                   + "LEFT JOIN barang b ON dp.id_barang = b.id_barang "
                   + "WHERE dp.id_penjualan = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPenjualan);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new DetailPenjualan(
                        rs.getInt("id_detail_penjualan"),
                        rs.getInt("id_penjualan"),
                        rs.getInt("id_barang"),
                        rs.getString("nama_barang"),
                        rs.getInt("harga_jual"),
                        rs.getInt("jumlah_beli"),
                        rs.getInt("subtotal")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat detail penjualan: " + e.getMessage());
        }
        return daftar;
    }
}
