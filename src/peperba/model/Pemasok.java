/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package peperba.model;

public class Pemasok {
    private int idPemasok;
    private String namaPemasok;
    private String telepon;
    private String alamat;

    public Pemasok() {
    }

    public Pemasok(int idPemasok, String namaPemasok, String telepon, String alamat) {
        this.idPemasok = idPemasok;
        this.namaPemasok = namaPemasok;
        this.telepon = telepon;
        this.alamat = alamat;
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

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    @Override
    public String toString() {
        return namaPemasok;
    }
}
