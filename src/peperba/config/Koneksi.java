package peperba.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import javax.swing.JOptionPane;

public class Koneksi {

    private static final String FILE_KONFIG = "db.properties";

    public static Connection getConnection() {
        Connection conn = null;
        Properties props = new Properties();

        try (FileInputStream fis = new FileInputStream(FILE_KONFIG)) {
            props.load(fis);

            String driver = props.getProperty("db.driver", "com.mysql.cj.jdbc.Driver");
            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String pass = props.getProperty("db.password", "");

            Class.forName(driver);
            conn = DriverManager.getConnection(url, user, pass);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                "Berkas konfigurasi '" + FILE_KONFIG + 
                        "' tidak ditemukan atau gagal dibaca:\n" + e.getMessage(),
                "Error Konfigurasi", JOptionPane.ERROR_MESSAGE);
        } catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Koneksi ke database gagal: " + e.getMessage(),
                "Error Koneksi", JOptionPane.ERROR_MESSAGE);
        }
        return conn;
    }
}