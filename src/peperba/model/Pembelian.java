/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peperba.model;

public class Pembelian {
    private int idPembelian;
    private String tanggalPembelian;
    private int idPemasok;
    private String namaPemasok;
    private int idPengguna;
    private String namaPengguna;
    private int totalBiaya;

    public Pembelian() {
    }

    public Pembelian(int idPembelian, String tanggalPembelian, int idPemasok, String namaPemasok,
                     int idPengguna, String namaPengguna, int totalBiaya) {
        this.idPembelian = idPembelian;
        this.tanggalPembelian = tanggalPembelian;
        this.idPemasok = idPemasok;
        this.namaPemasok = namaPemasok;
        this.idPengguna = idPengguna;
        this.namaPengguna = namaPengguna;
        this.totalBiaya = totalBiaya;
    }

    public int getIdPembelian() {
        return idPembelian;
    }

    public void setIdPembelian(int idPembelian) {
        this.idPembelian = idPembelian;
    }

    public String getTanggalPembelian() {
        return tanggalPembelian;
    }

    public void setTanggalPembelian(String tanggalPembelian) {
        this.tanggalPembelian = tanggalPembelian;
    }

    public int getIdPemasok() {
        return idPemasok;
    }

    public void setIdPemasok(int idPemasok) {
        this.idPemasok = idPemasok;
    }

    public String getNamaPemasok() {
        return namaPemasok;
    }

    public void setNamaPemasok(String namaPemasok) {
        this.namaPemasok = namaPemasok;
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

    public int getTotalBiaya() {
        return totalBiaya;
    }

    public void setTotalBiaya(int totalBiaya) {
        this.totalBiaya = totalBiaya;
    }
}
