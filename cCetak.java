// Child class 2 - Inheritance dari cLayanan
// Layanan Cetak Foto di Photo Studio
public class cCetak extends cLayanan {
    private String ukuran; // 4R, A4, A3, A2, 10R

    cCetak(int k, String n, int h, int s, String u) {
        super(k, n, h, s);
        ukuran = u;
    }

    // setter
    public void setUkuran(String u) {
        ukuran = u;
    }

    // getter
    public String getUkuran() {
        return ukuran;
    }

    public String toString() {
        return super.toString() + " | Ukuran: " + ukuran + " [Cetak Foto]";
    }
}
