// Class Container untuk transaksi penjualan
public class cTransaksi {
    private int id;
    private cLayanan barang[];
    private cPembeli pembeli;
    private double total[], gtotal;
    private int qty[], idx;
    private boolean isPelanggan;

    cTransaksi(int n) {
        barang = new cLayanan[n];
        qty = new int[n];
        total = new double[n];
    }

    // setter
    public void setId(int i) {
        id = i;
    }

    public void setPembeli(cPembeli p) {
        pembeli = p;
    }

    public void setIsPelanggan(boolean b) {
        isPelanggan = b;
    }

    // getter
    public int getIdx() {
        return idx;
    }

    public double getGtotal() {
        return gtotal;
    }

    public boolean isFull() {
        return idx >= barang.length;
    }

    public cLayanan getBarangAt(int i) {
        return barang[i];
    }

    public int getQtyAt(int i) {
        return qty[i];
    }

    // hitung total akhir (sudah termasuk diskon jika pelanggan)
    public double getFinalTotal() {
        if (isPelanggan)
            return gtotal * 0.9;
        return gtotal;
    }

    public void tambahTransaksi(cLayanan b, int q) {
        barang[idx] = b;
        qty[idx] = q;
        total[idx] = qty[idx] * barang[idx].getHarga();
        gtotal += total[idx];
        idx++;
    }

    public boolean hapusTransaksi(int pos) {
        if (pos < 0 || pos >= idx)
            return false;
        gtotal -= total[pos];
        // geser array ke kiri
        for (int i = pos; i < idx - 1; i++) {
            barang[i] = barang[i + 1];
            qty[i] = qty[i + 1];
            total[i] = total[i + 1];
        }
        idx--;
        return true;
    }

    public void cetakTransaksi() {
        System.out.println("=================================");
        System.out.println("       DATA TRANSAKSI           ");
        System.out.println("=================================");
        System.out.println("ID Transaksi : " + id);
        System.out.println("Nama Pembeli : " + pembeli.getNama());
        System.out.println("---------------------------------");
        System.out.println("Daftar Belanjaan:");
        for (int i = 0; i < idx; i++) {
            System.out.println((i + 1) + ". " + barang[i].getNama()
                    + " | Harga: Rp." + barang[i].getHarga()
                    + " | Qty: " + qty[i]
                    + " | Total: Rp." + total[i]);
        }
        System.out.println("---------------------------------");
        if (isPelanggan) {
            System.out.println("Subtotal    : Rp." + gtotal);
            System.out.println("Diskon 10%  : -Rp." + (gtotal * 0.1));
        }
        System.out.println("Grand Total : Rp." + getFinalTotal());
        System.out.println("=================================");
    }

    public void prosesBayar(double uang) {
        double finalTotal = getFinalTotal();
        double kembalian = uang - finalTotal;
        System.out.println("Total Belanja : Rp." + finalTotal);
        System.out.println("Uang Bayar    : Rp." + uang);
        if (kembalian < 0) {
            System.out.println("Uang tidak cukup! Kurang: Rp." + (kembalian * -1));
        } else {
            System.out.println("Kembalian     : Rp." + kembalian);
        }
    }
}
