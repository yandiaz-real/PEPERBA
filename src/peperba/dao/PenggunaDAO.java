package peperba.dao;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;
import peperba.config.Koneksi;
import peperba.model.Pengguna;

public class PenggunaDAO {

    private String hashSha256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public Pengguna login(String username, String password) {
        String sql = "SELECT id_pengguna, nama_lengkap, username, password, hak_akses "
                   + "FROM pengguna WHERE username = ? AND password = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, hashSha256(password));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Pengguna(
                        rs.getInt("id_pengguna"),
                        rs.getString("nama_lengkap"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("hak_akses")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal melakukan login: " + e.getMessage());
        }
        return null;
    }

    public List<Pengguna> getAll() {
        List<Pengguna> daftar = new ArrayList<>();
        String sql = "SELECT id_pengguna, nama_lengkap, username, password, hak_akses "
                   + "FROM pengguna ORDER BY id_pengguna ASC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(new Pengguna(
                    rs.getInt("id_pengguna"),
                    rs.getString("nama_lengkap"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("hak_akses")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Gagal memuat data pengguna: " + e.getMessage());
        }
        return daftar;
    }

    public List<Pengguna> cari(String keyword) {
        List<Pengguna> daftar = new ArrayList<>();
        String sql = "SELECT id_pengguna, nama_lengkap, username, password, hak_akses "
                   + "FROM pengguna "
                   + "WHERE nama_lengkap LIKE ? OR username LIKE ? OR hak_akses LIKE ? OR CAST(id_pengguna AS CHAR) LIKE ? "
                   + "ORDER BY id_pengguna ASC";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pola = "%" + keyword + "%";
            ps.setString(1, pola);
            ps.setString(2, pola);
            ps.setString(3, pola);
            ps.setString(4, pola);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Pengguna(
                        rs.getInt("id_pengguna"),
                        rs.getString("nama_lengkap"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("hak_akses")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal mencari data pengguna: " + e.getMessage());
        }
        return daftar;
    }

    public boolean cekUsernameAda(String username, int idKecuali) {
        String sql = "SELECT COUNT(*) FROM pengguna WHERE username = ? AND id_pengguna <> ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setInt(2, idKecuali);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal memeriksa username: " + e.getMessage());
        }
        return false;
    }

    public boolean tambah(Pengguna p) {
        String sql = "INSERT INTO pengguna (nama_lengkap, username, password, hak_akses) VALUES (?, ?, ?, ?)";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNamaLengkap());
            ps.setString(2, p.getUsername());
            ps.setString(3, hashSha256(p.getPassword()));
            ps.setString(4, p.getHakAkses());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambah data pengguna: " + e.getMessage());
            return false;
        }
    }

    public boolean ubahDenganPassword(Pengguna p) {
        String sql = "UPDATE pengguna SET nama_lengkap = ?, username = ?, password = ?, hak_akses = ? WHERE id_pengguna = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNamaLengkap());
            ps.setString(2, p.getUsername());
            ps.setString(3, hashSha256(p.getPassword()));
            ps.setString(4, p.getHakAkses());
            ps.setInt(5, p.getIdPengguna());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengubah data pengguna: " + e.getMessage());
            return false;
        }
    }

    public boolean ubahTanpaPassword(Pengguna p) {
        String sql = "UPDATE pengguna SET nama_lengkap = ?, username = ?, hak_akses = ? WHERE id_pengguna = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNamaLengkap());
            ps.setString(2, p.getUsername());
            ps.setString(3, p.getHakAkses());
            ps.setInt(4, p.getIdPengguna());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengubah data pengguna: " + e.getMessage());
            return false;
        }
    }

    public String hapus(int idPengguna) {
        String sql = "DELETE FROM pengguna WHERE id_pengguna = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idPengguna);
            return ps.executeUpdate() > 0 ? "OK" : "GAGAL";
        } catch (SQLIntegrityConstraintViolationException e) {
            return "DIPAKAI";
        } catch (SQLException e) {
            System.err.println("Gagal menghapus data pengguna: " + e.getMessage());
            return "GAGAL";
        }
    }
}