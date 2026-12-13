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
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import peperba.config.Koneksi;
import peperba.model.Barang;

public class BarangDAO {

    public List<Barang> getAll() {
        List<Barang> daftar = new ArrayList<>();
        String sql = "SELECT b.id_barang, b.nama_barang, b.id_kategori, k.nama_kategori, "
                   + "b.id_pemasok, p.nama_pemasok, b.harga_beli, b.harga_jual, "
                   + "b.stok, b.tanggal_kedaluwarsa "
                   + "FROM barang b "
                   + "LEFT JOIN kategori_barang k ON b.id_kategori = k.id_kategori "
                   + "LEFT JOIN pemasok p ON b.id_pemasok = p.id_pemasok "
                   + "ORDER BY b.id_barang ASC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(new Barang(
                    rs.getInt("id_barang"),
                    rs.getString("nama_barang"),
                    rs.getInt("id_kategori"),
                    rs.getString("nama_kategori"),
                    rs.getInt("id_pemasok"),
                    rs.getString("nama_pemasok"),
                    rs.getInt("harga_beli"),
                    rs.getInt("harga_jual"),
                    rs.getInt("stok"),
                    rs.getString("tanggal_kedaluwarsa")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat data barang: " + e.getMessage());
        }
        return daftar;
    }

    public List<Barang> cari(String keyword) {
        List<Barang> daftar = new ArrayList<>();
        String sql = "SELECT b.id_barang, b.nama_barang, b.id_kategori, k.nama_kategori, "
                   + "b.id_pemasok, p.nama_pemasok, b.harga_beli, b.harga_jual, "
                   + "b.stok, b.tanggal_kedaluwarsa "
                   + "FROM barang b "
                   + "LEFT JOIN kategori_barang k ON b.id_kategori = k.id_kategori "
                   + "LEFT JOIN pemasok p ON b.id_pemasok = p.id_pemasok "
                   + "WHERE b.nama_barang LIKE ? OR k.nama_kategori LIKE ? OR p.nama_pemasok LIKE ? "
                   + "OR CAST(b.id_barang AS CHAR) LIKE ? OR CAST(b.tanggal_kedaluwarsa AS CHAR) LIKE ? "
                   + "ORDER BY b.id_barang ASC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pola = "%" + keyword + "%";
            ps.setString(1, pola);
            ps.setString(2, pola);
            ps.setString(3, pola);
            ps.setString(4, pola);
            ps.setString(5, pola);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Barang(
                        rs.getInt("id_barang"),
                        rs.getString("nama_barang"),
                        rs.getInt("id_kategori"),
                        rs.getString("nama_kategori"),
                        rs.getInt("id_pemasok"),
                        rs.getString("nama_pemasok"),
                        rs.getInt("harga_beli"),
                        rs.getInt("harga_jual"),
                        rs.getInt("stok"),
                        rs.getString("tanggal_kedaluwarsa")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal mencari data barang: " + e.getMessage());
        }
        return daftar;
    }

    public boolean tambah(Barang b) {
        String sql = "INSERT INTO barang (nama_barang, id_kategori, id_pemasok,"
                + "harga_beli, harga_jual, stok, tanggal_kedaluwarsa) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getNamaBarang());
            ps.setInt(2, b.getIdKategori());
            ps.setInt(3, b.getIdPemasok());
            ps.setInt(4, b.getHargaBeli());
            ps.setInt(5, b.getHargaJual());
            ps.setInt(6, b.getStok());

            if (b.getTanggalKedaluwarsa() == null || b.getTanggalKedaluwarsa().isEmpty()) {
                ps.setNull(7, Types.DATE);
            } else {
                ps.setDate(7, Date.valueOf(b.getTanggalKedaluwarsa()));
            }

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambah data barang: " + e.getMessage());
            return false;
        }
    }

    public boolean ubah(Barang b) {
        String sql = "UPDATE barang SET nama_barang = ?, id_kategori = ?, id_pemasok = ?, "
                   + "harga_beli = ?, harga_jual = ?, stok = ?, tanggal_kedaluwarsa = ? "
                   + "WHERE id_barang = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getNamaBarang());
            ps.setInt(2, b.getIdKategori());
            ps.setInt(3, b.getIdPemasok());
            ps.setInt(4, b.getHargaBeli());
            ps.setInt(5, b.getHargaJual());
            ps.setInt(6, b.getStok());

            if (b.getTanggalKedaluwarsa() == null || b.getTanggalKedaluwarsa().isEmpty()) {
                ps.setNull(7, Types.DATE);
            } else {
                ps.setDate(7, Date.valueOf(b.getTanggalKedaluwarsa()));
            }

            ps.setInt(8, b.getIdBarang());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengubah data barang: " + e.getMessage());
            return false;
        }
    }

    public String hapus(int idBarang) {
        String sql = "DELETE FROM barang WHERE id_barang = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idBarang);
            return ps.executeUpdate() > 0 ? "OK" : "GAGAL";
        } catch (SQLIntegrityConstraintViolationException e) {
            return "DIPAKAI";
        } catch (SQLException e) {
            System.err.println("Gagal menghapus data barang: " + e.getMessage());
            return "GAGAL";
        }
    }
}
