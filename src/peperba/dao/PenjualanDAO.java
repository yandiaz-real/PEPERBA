/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peperba.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import peperba.config.Koneksi;
import peperba.model.DetailPenjualan;
import peperba.model.Penjualan;

public class PenjualanDAO {

    public int getNextIdPenjualan() {
        String sql = "SELECT COALESCE(MAX(id_penjualan), 0) + 1 AS next_id FROM penjualan";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("next_id");
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil nomor nota berikutnya: " + e.getMessage());
        }
        return 1;
    }

    public int simpanTransaksi(Penjualan pj) {
        String sqlPenjualan = "INSERT INTO penjualan (tanggal_penjualan,"
                + "total_harga, bayar, kembalian, id_pengguna) "
                            + "VALUES (?, ?, ?, ?, ?)";
        String sqlDetail = "INSERT INTO detail_penjualan (id_penjualan, id_barang, jumlah_beli, subtotal) "
                         + "VALUES (?, ?, ?, ?)";
        String sqlStok = "UPDATE barang SET stok = stok - ? WHERE id_barang = ? AND stok >= ?";

        Connection conn = null;
        try {
            conn = Koneksi.getConnection();
            conn.setAutoCommit(false);

            LocalDate tgl = LocalDate.parse(pj.getTanggalPenjualan());
            LocalDateTime waktuTransaksi = LocalDateTime.of(tgl, LocalTime.now());

            int idPenjualanBaru = 0;
            try (PreparedStatement psPj = conn.prepareStatement(
                    sqlPenjualan, Statement.RETURN_GENERATED_KEYS)) {
                psPj.setTimestamp(1, Timestamp.valueOf(waktuTransaksi));
                psPj.setInt(2, pj.getTotalHarga());
                psPj.setInt(3, pj.getBayar());
                psPj.setInt(4, pj.getKembalian());
                psPj.setInt(5, pj.getIdPengguna());
                psPj.executeUpdate();

                try (ResultSet rsKey = psPj.getGeneratedKeys()) {
                    if (rsKey.next()) {
                        idPenjualanBaru = rsKey.getInt(1);
                    }
                }
            }

            if (idPenjualanBaru <= 0) {
                throw new SQLException("Gagal memperoleh ID transaksi penjualan.");
            }

            try (PreparedStatement psDet = conn.prepareStatement(sqlDetail);
                 PreparedStatement psStok = conn.prepareStatement(sqlStok)) {

                for (DetailPenjualan item : pj.getDaftarDetail()) {
                    psDet.setInt(1, idPenjualanBaru);
                    psDet.setInt(2, item.getIdBarang());
                    psDet.setInt(3, item.getJumlahBeli());
                    psDet.setInt(4, item.getSubtotal());
                    psDet.executeUpdate();

                    psStok.setInt(1, item.getJumlahBeli());
                    psStok.setInt(2, item.getIdBarang());
                    psStok.setInt(3, item.getJumlahBeli());
                    int barisTerubah = psStok.executeUpdate();
                    if (barisTerubah == 0) {
                        throw new SQLException(
                                "Stok barang tidak mencukupi untuk " + item.getNamaBarang());
                    }
                }
            }

            conn.commit();
            return idPenjualanBaru;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    System.err.println("Gagal rollback penjualan: " + ex.getMessage());
                }
            }
            System.err.println("Gagal menyimpan transaksi penjualan: " + e.getMessage());
            return 0;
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

    public List<Penjualan> getRiwayatHariIni() {
        List<Penjualan> daftar = new ArrayList<>();
        String sql = "SELECT pj.id_penjualan, pj.tanggal_penjualan, pj.total_harga, pj.bayar, pj.kembalian, "
                   + "pj.id_pengguna, pg.nama_lengkap "
                   + "FROM penjualan pj "
                   + "LEFT JOIN pengguna pg ON pj.id_pengguna = pg.id_pengguna "
                   + "ORDER BY pj.id_penjualan DESC LIMIT 25";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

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
        } catch (SQLException e) {
            System.err.println("Gagal memuat riwayat penjualan: " + e.getMessage());
        }
        return daftar;
    }
}
