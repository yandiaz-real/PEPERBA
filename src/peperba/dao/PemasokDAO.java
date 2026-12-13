/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peperba.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;
import peperba.config.Koneksi;
import peperba.model.Pemasok;

public class PemasokDAO {

    public List<Pemasok> getAll() {
        List<Pemasok> daftar = new ArrayList<>();
        String sql = "SELECT id_pemasok, nama_pemasok, telepon, alamat FROM pemasok ORDER BY id_pemasok ASC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(new Pemasok(
                    rs.getInt("id_pemasok"),
                    rs.getString("nama_pemasok"),
                    rs.getString("telepon"),
                    rs.getString("alamat")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat pemasok: " + e.getMessage());
        }
        return daftar;
    }

    public List<Pemasok> cari(String keyword) {
        List<Pemasok> daftar = new ArrayList<>();
        String sql = "SELECT id_pemasok, nama_pemasok, telepon, alamat FROM pemasok "
                   + "WHERE nama_pemasok LIKE ? OR telepon LIKE ? OR alamat LIKE ? OR CAST(id_pemasok AS CHAR) LIKE ? "
                   + "ORDER BY id_pemasok ASC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pola = "%" + keyword + "%";
            ps.setString(1, pola);
            ps.setString(2, pola);
            ps.setString(3, pola);
            ps.setString(4, pola);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Pemasok(
                        rs.getInt("id_pemasok"),
                        rs.getString("nama_pemasok"),
                        rs.getString("telepon"),
                        rs.getString("alamat")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal mencari pemasok: " + e.getMessage());
        }
        return daftar;
    }

    public boolean tambah(Pemasok p) {
        String sql = "INSERT INTO pemasok (nama_pemasok, telepon, alamat) VALUES (?, ?, ?)";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNamaPemasok());
            ps.setString(2, p.getTelepon());
            ps.setString(3, p.getAlamat());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambah pemasok: " + e.getMessage());
            return false;
        }
    }

    public boolean ubah(Pemasok p) {
        String sql = "UPDATE pemasok SET nama_pemasok = ?, telepon = ?, alamat = ? WHERE id_pemasok = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNamaPemasok());
            ps.setString(2, p.getTelepon());
            ps.setString(3, p.getAlamat());
            ps.setInt(4, p.getIdPemasok());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengubah pemasok: " + e.getMessage());
            return false;
        }
    }

    public String hapus(int idPemasok) {
        String sql = "DELETE FROM pemasok WHERE id_pemasok = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPemasok);
            return ps.executeUpdate() > 0 ? "OK" : "GAGAL";
        } catch (SQLIntegrityConstraintViolationException e) {
            return "DIPAKAI";
        } catch (SQLException e) {
            System.err.println("Gagal menghapus pemasok: " + e.getMessage());
            return "GAGAL";
        }
    }
}
