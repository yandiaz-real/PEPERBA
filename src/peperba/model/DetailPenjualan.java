/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peperba.model;

public class DetailPenjualan {
    private int idDetailPenjualan;
    private int idPenjualan;
    private int idBarang;
    private String namaBarang;
    private int hargaSatuan;
    private int jumlahBeli;
    private int subtotal;

    public DetailPenjualan() {
    }

    public DetailPenjualan(int idDetailPenjualan, int idPenjualan, int idBarang,
                           String namaBarang, int hargaSatuan, int jumlahBeli, int subtotal) {
        this.idDetailPenjualan = idDetailPenjualan;
        this.idPenjualan = idPenjualan;
        this.idBarang = idBarang;
        this.namaBarang = namaBarang;
        this.hargaSatuan = hargaSatuan;
        this.jumlahBeli = jumlahBeli;
        this.subtotal = subtotal;
    }

    public int getIdDetailPenjualan() {
        return idDetailPenjualan;
    }

    public void setIdDetailPenjualan(int idDetailPenjualan) {
        this.idDetailPenjualan = idDetailPenjualan;
    }

    public int getIdPenjualan() {
        return idPenjualan;
    }

    public void setIdPenjualan(int idPenjualan) {
        this.idPenjualan = idPenjualan;
    }

    public int getIdBarang() {
        return idBarang;
    }

    public void setIdBarang(int idBarang) {
        this.idBarang = idBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public int getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(int hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
    }

    public int getJumlahBeli() {
        return jumlahBeli;
    }

    public void setJumlahBeli(int jumlahBeli) {
        this.jumlahBeli = jumlahBeli;
    }

    public int getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(int subtotal) {
        this.subtotal = subtotal;
    }
}
