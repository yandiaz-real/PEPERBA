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
import peperba.model.Pembelian;

public class PembelianDAO {

    public List<Pembelian> getAll() {
        List<Pembelian> daftar = new ArrayList<>();
        String sql = "SELECT pb.id_pembelian, pb.tanggal_pembelian, pb.id_pemasok, pm.nama_pemasok, "
                   + "pb.id_pengguna, pg.nama_lengkap, pb.total_biaya "
                   + "FROM pembelian pb "
                   + "LEFT JOIN pemasok pm ON pb.id_pemasok = pm.id_pemasok "
                   + "LEFT JOIN pengguna pg ON pb.id_pengguna = pg.id_pengguna "
                   + "ORDER BY pb.id_pembelian DESC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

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
        } catch (SQLException e) {
            System.err.println("Gagal memuat data pembelian: " + e.getMessage());
        }
        return daftar;
    }

    public List<Pembelian> cari(String keyword) {
        List<Pembelian> daftar = new ArrayList<>();
        String sql = "SELECT pb.id_pembelian, pb.tanggal_pembelian, pb.id_pemasok, pm.nama_pemasok, "
                   + "pb.id_pengguna, pg.nama_lengkap, pb.total_biaya "
                   + "FROM pembelian pb "
                   + "LEFT JOIN pemasok pm ON pb.id_pemasok = pm.id_pemasok "
                   + "LEFT JOIN pengguna pg ON pb.id_pengguna = pg.id_pengguna "
                   + "WHERE pm.nama_pemasok LIKE ? OR pg.nama_lengkap LIKE ? "
                   + "OR CAST(pb.id_pembelian AS CHAR) LIKE ? OR CAST(pb.tanggal_pembelian AS CHAR) LIKE ? "
                   + "ORDER BY pb.id_pembelian DESC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pola = "%" + keyword + "%";
            ps.setString(1, pola);
            ps.setString(2, pola);
            ps.setString(3, pola);
            ps.setString(4, pola);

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
            System.err.println("Gagal mencari data pembelian: " + e.getMessage());
        }
        return daftar;
    }

    public boolean simpanTransaksi(Pembelian pb, int idBarang, int jumlahBeli, int hargaBeliSatuan) {
        String sqlInsert = "INSERT INTO pembelian (tanggal_pembelian, id_pemasok, id_pengguna, total_biaya) "
                         + "VALUES (?, ?, ?, ?)";
        String sqlUpdateStok = "UPDATE barang SET stok = stok + ?, harga_beli = ? WHERE id_barang = ?";

        Connection conn = null;
        try {
            conn = Koneksi.getConnection();
            conn.setAutoCommit(false);

            try (PreparedStatement psInsert = conn.prepareStatement(sqlInsert)) {
                psInsert.setDate(1, Date.valueOf(pb.getTanggalPembelian()));
                psInsert.setInt(2, pb.getIdPemasok());
                psInsert.setInt(3, pb.getIdPengguna());
                psInsert.setInt(4, pb.getTotalBiaya());
                psInsert.executeUpdate();
            }

            try (PreparedStatement psStok = conn.prepareStatement(sqlUpdateStok)) {
                psStok.setInt(1, jumlahBeli);
                psStok.setInt(2, hargaBeliSatuan);
                psStok.setInt(3, idBarang);
                psStok.executeUpdate();
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    System.err.println("Gagal rollback pembelian: " + ex.getMessage());
                }
            }
            System.err.println("Gagal menyimpan transaksi pembelian: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    System.err.println("Gagal menutup koneksi: " + e.getMessage());
                }
            }
        }
    }

    public boolean hapus(int idPembelian) {
        String sql = "DELETE FROM pembelian WHERE id_pembelian = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPembelian);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menghapus riwayat pembelian: " + e.getMessage());
            return false;
        }
    }
}
