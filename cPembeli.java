public class cPembeli {
    private String nama;
    private int    id;
    private String alamat;
    private double totalBelanja; // Spek Tambahan: rekap belanja pelanggan

    cPembeli() {}

    cPembeli(String n, int i, String a) {
        nama         = n;
        id           = i;
        alamat       = a;
        totalBelanja = 0;
    }

    // setter
    public void setNama(String n)       { nama   = n; }
    public void setAlamat(String a)     { alamat = a; }
    public void tambahBelanja(double t) { totalBelanja += t; }

    // getter
    public String getNama()         { return nama;         }
    public int    getId()           { return id;           }
    public String getAlamat()       { return alamat;       }
    public double getTotalBelanja() { return totalBelanja; }

    public String toString() {
        return id + ". " + nama + " | " + alamat;
    }
}
