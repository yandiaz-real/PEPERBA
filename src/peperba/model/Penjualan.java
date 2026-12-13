/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peperba.model;

import java.util.ArrayList;
import java.util.List;

public class Penjualan {
    private int idPenjualan;
    private String tanggalPenjualan;
    private int totalHarga;
    private int bayar;
    private int kembalian;
    private int idPengguna;
    private String namaPengguna;
    private List<DetailPenjualan> daftarDetail = new ArrayList<>();

    public Penjualan() {
    }

    public Penjualan(int idPenjualan, String tanggalPenjualan, int totalHarga,
                     int bayar, int kembalian, int idPengguna, String namaPengguna) {
        this.idPenjualan = idPenjualan;
        this.tanggalPenjualan = tanggalPenjualan;
        this.totalHarga = totalHarga;
        this.bayar = bayar;
        this.kembalian = kembalian;
        this.idPengguna = idPengguna;
        this.namaPengguna = namaPengguna;
    }

    public int getIdPenjualan() {
        return idPenjualan;
    }

    public void setIdPenjualan(int idPenjualan) {
        this.idPenjualan = idPenjualan;
    }

    public String getTanggalPenjualan() {
        return tanggalPenjualan;
    }

    public void setTanggalPenjualan(String tanggalPenjualan) {
        this.tanggalPenjualan = tanggalPenjualan;
    }

    public int getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(int totalHarga) {
        this.totalHarga = totalHarga;
    }

    public int getBayar() {
        return bayar;
    }

    public void setBayar(int bayar) {
        this.bayar = bayar;
    }

    public int getKembalian() {
        return kembalian;
    }

    public void setKembalian(int kembalian) {
        this.kembalian = kembalian;
    }

    public int getIdPengguna() {
        return idPengguna;
    }

    public void setIdPengguna(int idPengguna) {
        this.idPengguna = idPengguna;
    }

    public String getNamaPengguna() {
        return namaPengguna;
    }

    public void setNamaPengguna(String namaPengguna) {
        this.namaPengguna = namaPengguna;
    }

    public List<DetailPenjualan> getDaftarDetail() {
        return daftarDetail;
    }

    public void setDaftarDetail(List<DetailPenjualan> daftarDetail) {
        this.daftarDetail = daftarDetail;
    }
}
