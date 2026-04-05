// Child class 1 - Inheritance dari cLayanan
// Layanan Sesi Pemotretan di Photo Studio
public class cSesi extends cLayanan {
    private String tema; // Formal, Casual, Wedding, Family, Wisuda

    cSesi(int k, String n, int h, int s, String t) {
        super(k, n, h, s);
        tema = t;
    }

    // setter
    public void setTema(String t) {
        tema = t;
    }

    // getter
    public String getTema() {
        return tema;
    }

    public String toString() {
        return super.toString() + " | Tema: " + tema + " [Sesi Foto]";
    }
}
