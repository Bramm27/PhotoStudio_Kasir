public class cLayanan {
    protected String nama;
    protected int harga;
    protected int stok;
    protected int kode;

    cLayanan() {
    }

    cLayanan(int k, String n, int h, int s) {
        kode = k;
        nama = n;
        harga = h;
        stok = s;
    }

    // setter
    public void setNama(String n) {
        nama = n;
    }

    public void setHarga(int h) {
        harga = h;
    }

    public void setStok(int s) {
        stok = s;
    }

    // getter
    public int getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public String toString() {
        return kode + ". " + nama + " | Rp." + harga + " | Stok: " + stok;
    }
}
