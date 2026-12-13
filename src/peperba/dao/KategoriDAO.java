package peperba.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;
import peperba.config.Koneksi;
import peperba.model.Kategori;

public class KategoriDAO {

    public List<Kategori> getAll() {
        List<Kategori> daftar = new ArrayList<>();
        String sql = "SELECT id_kategori, nama_kategori FROM kategori_barang ORDER BY id_kategori ASC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(new Kategori(
                    rs.getInt("id_kategori"),
                    rs.getString("nama_kategori")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat kategori: " + e.getMessage());
        }
        return daftar;
    }

    public List<Kategori> cari(String keyword) {
        List<Kategori> daftar = new ArrayList<>();
        String sql = "SELECT id_kategori, nama_kategori FROM kategori_barang "
                   + "WHERE nama_kategori LIKE ? OR CAST(id_kategori AS CHAR) LIKE ? "
                   + "ORDER BY id_kategori ASC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pola = "%" + keyword + "%";
            ps.setString(1, pola);
            ps.setString(2, pola);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Kategori(
                        rs.getInt("id_kategori"),
                        rs.getString("nama_kategori")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal mencari kategori: " + e.getMessage());
        }
        return daftar;
    }

    public boolean tambah(Kategori k) {
        String sql = "INSERT INTO kategori_barang (nama_kategori) VALUES (?)";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, k.getNamaKategori());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambah kategori: " + e.getMessage());
            return false;
        }
    }

    public boolean ubah(Kategori k) {
        String sql = "UPDATE kategori_barang SET nama_kategori = ? WHERE id_kategori = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, k.getNamaKategori());
            ps.setInt(2, k.getIdKategori());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengubah kategori: " + e.getMessage());
            return false;
        }
    }

    public String hapus(int idKategori) {
        String sql = "DELETE FROM kategori_barang WHERE id_kategori = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKategori);
            return ps.executeUpdate() > 0 ? "OK" : "GAGAL";
        } catch (SQLIntegrityConstraintViolationException e) {
            return "DIPAKAI";
        } catch (SQLException e) {
            System.err.println("Gagal menghapus kategori: " + e.getMessage());
            return "GAGAL";
        }
    }
}