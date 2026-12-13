package peperba.model;

public class Pengguna {
    private int idPengguna;
    private String namaLengkap;
    private String username;
    private String password;
    private String hakAkses;

    public Pengguna() {
    }

    public Pengguna(int idPengguna, String namaLengkap, String username, String password, String hakAkses) {
        this.idPengguna = idPengguna;
        this.namaLengkap = namaLengkap;
        this.username = username;
        this.password = password;
        this.hakAkses = hakAkses;
    }

    public int getIdPengguna() {
        return idPengguna;
    }

    public void setIdPengguna(int idPengguna) {
        this.idPengguna = idPengguna;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getHakAkses() {
        return hakAkses;
    }

    public void setHakAkses(String hakAkses) {
        this.hakAkses = hakAkses;
    }

    @Override
    public String toString() {
        return namaLengkap + " (" + hakAkses + ")";
    }
}