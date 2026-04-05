import java.util.Scanner;

public class PhotoStudioApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ====== DATA MASTER LAYANAN ======
        cLayanan mBarang[] = new cLayanan[20];
        int jmlBarang = 0;
        int kodeBarang = 101;

        // ====== DATA MASTER PELANGGAN (Spek Tambahan) ======
        cPembeli mPembeli[] = new cPembeli[10];
        int jmlPembeli = 0;
        int kodePelanggan = 201;

        // ====== DATA TRANSAKSI ======
        int kodeTransaksi = 1;
        double totalPemasukan = 0; // Spek Tambahan: laporan harian

        // Pre-load contoh data layanan photo studio
        mBarang[jmlBarang++] = new cSesi(kodeBarang++, "Sesi Foto Formal", 150000, 10, "Formal");
        mBarang[jmlBarang++] = new cSesi(kodeBarang++, "Sesi Foto Wisuda", 200000, 8, "Wisuda");
        mBarang[jmlBarang++] = new cSesi(kodeBarang++, "Sesi Foto Pre-Wedding", 500000, 5, "Wedding");
        mBarang[jmlBarang++] = new cCetak(kodeBarang++, "Cetak Foto 4R", 5000, 100, "4R");
        mBarang[jmlBarang++] = new cCetak(kodeBarang++, "Cetak Foto A4", 15000, 50, "A4");
        mBarang[jmlBarang++] = new cCetak(kodeBarang++, "Cetak Foto A3", 25000, 30, "A3");

        // ==================== LOGIN ====================
        // FIX: Semua input teks kini menggunakan sc.nextLine()
        boolean loginBerhasil = false;
        do {
            System.out.println("================================");
            System.out.println("   LOGIN APLIKASI PHOTO STUDIO ");
            System.out.println("================================");
            System.out.print("Username : ");
            String username = sc.nextLine();
            System.out.print("Password : ");
            String password = sc.nextLine();

            if (username.equals("admin") && password.equals("1234")) {
                loginBerhasil = true;
                System.out.println("Login Berhasil! Selamat datang, " + username);
            } else {
                System.out.println("Username atau Password salah! Silakan coba lagi.\n");
            }
        } while (!loginBerhasil);

        // ==================== MENU UTAMA ====================
        // FIX: Semua angka dibaca dengan Integer.parseInt(sc.nextLine().trim())
        // agar tidak meninggalkan sisa '\n' di buffer Scanner
        int pilih = 0;
        do {
            System.out.println("\n================================");
            System.out.println("      APLIKASI PHOTO STUDIO    ");
            System.out.println("================================");
            System.out.println("1. Master Layanan");
            System.out.println("2. Master Pelanggan");
            System.out.println("3. Transaksi Penjualan");
            System.out.println("4. Selesai");
            System.out.print("Pilih = ");
            pilih = Integer.parseInt(sc.nextLine().trim());

            switch (pilih) {

                // ==================== MASTER LAYANAN ====================
                case 1:
                    int pilihBarang = 0;
                    do {
                        System.out.println("\n--- Menu Master Layanan ---");
                        System.out.println("1. Tambah");
                        System.out.println("2. Ubah");
                        System.out.println("3. Hapus");
                        System.out.println("4. Lihat");
                        System.out.println("5. Kembali");
                        System.out.print("Pilih = ");
                        pilihBarang = Integer.parseInt(sc.nextLine().trim());

                        switch (pilihBarang) {
                            case 1: // Tambah Layanan
                                if (jmlBarang >= mBarang.length) {
                                    System.out.println("Data layanan sudah penuh!");
                                    break;
                                }
                                System.out.println("Jenis Layanan:");
                                System.out.println("1. Sesi Foto");
                                System.out.println("2. Cetak Foto");
                                System.out.print("Pilih = ");
                                int jenis = Integer.parseInt(sc.nextLine().trim());

                                // FIX: sc.nextLine() langsung bisa menerima spasi
                                System.out.print("Nama Layanan : ");
                                String nb = sc.nextLine();
                                System.out.print("Harga        : ");
                                int hb = Integer.parseInt(sc.nextLine().trim());
                                System.out.print("Stok/Kuota   : ");
                                int sb = Integer.parseInt(sc.nextLine().trim());
                                if (jenis == 1) {
                                    System.out.print("Tema (Formal/Casual/Wedding/Wisuda/Family) : ");
                                    String tema = sc.nextLine(); // FIX: bisa input spasi
                                    mBarang[jmlBarang++] = new cSesi(kodeBarang++, nb, hb, sb, tema);
                                } else {
                                    System.out.print("Ukuran (4R/A4/A3/A2/10R) : ");
                                    String ukuran = sc.nextLine(); // FIX: bisa input spasi
                                    mBarang[jmlBarang++] = new cCetak(kodeBarang++, nb, hb, sb, ukuran);
                                }
                                System.out.println("Layanan berhasil ditambahkan!");
                                break;

                            case 2: // Ubah Layanan
                                if (jmlBarang == 0) {
                                    System.out.println("Data layanan kosong!");
                                    break;
                                }
                                for (int i = 0; i < jmlBarang; i++) {
                                    System.out.println((i + 1) + ". " + mBarang[i].toString());
                                }
                                System.out.print("Pilih nomor layanan yang diubah : ");
                                int noUbah = Integer.parseInt(sc.nextLine().trim()) - 1;
                                if (noUbah < 0 || noUbah >= jmlBarang) {
                                    System.out.println("Nomor tidak valid!");
                                    break;
                                }
                                System.out.print("Yakin ubah? (1.Ya / 2.Tidak) : ");
                                int konfUbah = Integer.parseInt(sc.nextLine().trim());
                                if (konfUbah != 1) {
                                    System.out.println("Ubah dibatalkan.");
                                    break;
                                }
                                System.out.print("Nama Baru  : ");
                                mBarang[noUbah].setNama(sc.nextLine()); // FIX: bisa input spasi
                                System.out.print("Harga Baru : ");
                                mBarang[noUbah].setHarga(Integer.parseInt(sc.nextLine().trim()));
                                System.out.print("Stok Baru  : ");
                                mBarang[noUbah].setStok(Integer.parseInt(sc.nextLine().trim()));
                                System.out.println("Layanan berhasil diubah!");
                                break;

                            case 3: // Hapus Layanan
                                if (jmlBarang == 0) {
                                    System.out.println("Data layanan kosong!");
                                    break;
                                }
                                for (int i = 0; i < jmlBarang; i++) {
                                    System.out.println((i + 1) + ". " + mBarang[i].toString());
                                }
                                System.out.print("Pilih nomor layanan yang dihapus : ");
                                int noHapus = Integer.parseInt(sc.nextLine().trim()) - 1;
                                if (noHapus < 0 || noHapus >= jmlBarang) {
                                    System.out.println("Nomor tidak valid!");
                                    break;
                                }
                                System.out.print("Yakin hapus? (1.Ya / 2.Tidak) : ");
                                int konfHapus = Integer.parseInt(sc.nextLine().trim());
                                if (konfHapus != 1) {
                                    System.out.println("Hapus dibatalkan.");
                                    break;
                                }
                                for (int i = noHapus; i < jmlBarang - 1; i++) {
                                    mBarang[i] = mBarang[i + 1];
                                }
                                mBarang[--jmlBarang] = null;
                                System.out.println("Layanan berhasil dihapus!");
                                break;

                            case 4: // Lihat Layanan
                                if (jmlBarang == 0) {
                                    System.out.println("Data layanan kosong!");
                                } else {
                                    System.out.println("=== Daftar Layanan Photo Studio ===");
                                    for (int i = 0; i < jmlBarang; i++) {
                                        System.out.println((i + 1) + ". " + mBarang[i].toString());
                                    }
                                }
                                break;

                            case 5:
                                System.out.println("Kembali ke menu utama.");
                                break;

                            default:
                                System.out.println("Pilihan tidak valid!");
                        }
                    } while (pilihBarang != 5);
                    break;

                // ==================== MASTER PELANGGAN ====================
                case 2:
                    int pilihPembeli = 0;
                    do {
                        System.out.println("\n--- Menu Master Pelanggan ---");
                        System.out.println("1. Tambah");
                        System.out.println("2. Ubah");
                        System.out.println("3. Hapus");
                        System.out.println("4. Lihat");
                        System.out.println("5. Kembali");
                        System.out.print("Pilih = ");
                        pilihPembeli = Integer.parseInt(sc.nextLine().trim());

                        switch (pilihPembeli) {
                            case 1: // Tambah Pelanggan
                                if (jmlPembeli >= mPembeli.length) {
                                    System.out.println("Data pelanggan sudah penuh!");
                                    break;
                                }
                                System.out.print("Nama   : ");
                                String np = sc.nextLine(); // FIX: bisa input spasi
                                System.out.print("Alamat : ");
                                String ap = sc.nextLine(); // FIX: bisa input spasi
                                mPembeli[jmlPembeli++] = new cPembeli(np, kodePelanggan++, ap);
                                System.out.println("Pelanggan berhasil ditambahkan!");
                                break;

                            case 2: // Ubah Pelanggan
                                if (jmlPembeli == 0) {
                                    System.out.println("Data pelanggan kosong!");
                                    break;
                                }
                                for (int i = 0; i < jmlPembeli; i++) {
                                    System.out.println((i + 1) + ". " + mPembeli[i].toString());
                                }
                                System.out.print("Pilih nomor pelanggan : ");
                                int noPU = Integer.parseInt(sc.nextLine().trim()) - 1;
                                if (noPU < 0 || noPU >= jmlPembeli) {
                                    System.out.println("Nomor tidak valid!");
                                    break;
                                }
                                System.out.print("Yakin ubah? (1.Ya / 2.Tidak) : ");
                                int konfPU = Integer.parseInt(sc.nextLine().trim());
                                if (konfPU != 1) {
                                    System.out.println("Ubah dibatalkan.");
                                    break;
                                }
                                System.out.print("Nama Baru   : ");
                                mPembeli[noPU].setNama(sc.nextLine()); // FIX: bisa input spasi
                                System.out.print("Alamat Baru : ");
                                mPembeli[noPU].setAlamat(sc.nextLine()); // FIX: bisa input spasi
                                System.out.println("Pelanggan berhasil diubah!");
                                break;

                            case 3: // Hapus Pelanggan
                                if (jmlPembeli == 0) {
                                    System.out.println("Data pelanggan kosong!");
                                    break;
                                }
                                for (int i = 0; i < jmlPembeli; i++) {
                                    System.out.println((i + 1) + ". " + mPembeli[i].toString());
                                }
                                System.out.print("Pilih nomor pelanggan : ");
                                int noPH = Integer.parseInt(sc.nextLine().trim()) - 1;
                                if (noPH < 0 || noPH >= jmlPembeli) {
                                    System.out.println("Nomor tidak valid!");
                                    break;
                                }
                                System.out.print("Yakin hapus? (1.Ya / 2.Tidak) : ");
                                int konfPH = Integer.parseInt(sc.nextLine().trim());
                                if (konfPH != 1) {
                                    System.out.println("Hapus dibatalkan.");
                                    break;
                                }
                                for (int i = noPH; i < jmlPembeli - 1; i++) {
                                    mPembeli[i] = mPembeli[i + 1];
                                }
                                mPembeli[--jmlPembeli] = null;
                                System.out.println("Pelanggan berhasil dihapus!");
                                break;

                            case 4: // Lihat Pelanggan
                                if (jmlPembeli == 0) {
                                    System.out.println("Data pelanggan kosong!");
                                } else {
                                    System.out.println("=== Daftar Pelanggan ===");
                                    for (int i = 0; i < jmlPembeli; i++) {
                                        System.out.println((i + 1) + ". " + mPembeli[i].toString());
                                    }
                                }
                                break;

                            case 5:
                                System.out.println("Kembali ke menu utama.");
                                break;

                            default:
                                System.out.println("Pilihan tidak valid!");
                        }
                    } while (pilihPembeli != 5);
                    break;

                // ==================== TRANSAKSI PENJUALAN ====================
                case 3:
                    if (jmlBarang == 0) {
                        System.out.println("Data layanan kosong! Tambah layanan terlebih dahulu.");
                        break;
                    }

                    System.out.println("\n--- Transaksi Penjualan ---");
                    System.out.print("Nama Pelanggan/Pembeli : ");
                    String namaPembeli = sc.nextLine(); // FIX: bisa input nama dengan spasi

                    // Cek apakah pembeli adalah pelanggan terdaftar
                    cPembeli pembeliTrx = null;
                    boolean isPelanggan = false;
                    for (int i = 0; i < jmlPembeli; i++) {
                        if (mPembeli[i].getNama().equalsIgnoreCase(namaPembeli)) {
                            pembeliTrx = mPembeli[i];
                            isPelanggan = true;
                            break;
                        }
                    }
                    if (pembeliTrx == null) {
                        pembeliTrx = new cPembeli(namaPembeli, 0, "-");
                    }
                    if (isPelanggan) {
                        System.out.println("Selamat datang pelanggan setia! Diskon 10% aktif.");
                    }

                    // Buat objek transaksi baru
                    cTransaksi Trx = new cTransaksi(10);
                    Trx.setId(kodeTransaksi++);
                    Trx.setPembeli(pembeliTrx);
                    Trx.setIsPelanggan(isPelanggan);

                    int pilihTrx = 0;
                    boolean sudahBayar = false;
                    do {
                        System.out.println("\n--- Menu Transaksi ---");
                        System.out.println("1. Tambah Layanan");
                        System.out.println("2. Hapus Layanan");
                        System.out.println("3. Bayar");
                        System.out.println("4. Kembali");
                        System.out.print("Pilih = ");
                        pilihTrx = Integer.parseInt(sc.nextLine().trim());

                        switch (pilihTrx) {

                            case 1: // Tambah layanan ke belanja
                                if (Trx.isFull()) {
                                    System.out.println("Daftar pesanan sudah penuh!");
                                    break;
                                }
                                int pilihBrg = 0;
                                do {
                                    System.out.println("\n=== Daftar Layanan Photo Studio ===");
                                    for (int i = 0; i < jmlBarang; i++) {
                                        System.out.println((i + 1) + ". "
                                                + mBarang[i].getNama()
                                                + " | Rp." + mBarang[i].getHarga()
                                                + " | Kuota: " + mBarang[i].getStok());
                                    }
                                    System.out.println("0. Selesai Pilih");
                                    System.out.print("Pilih Layanan = ");
                                    pilihBrg = Integer.parseInt(sc.nextLine().trim());

                                    if (pilihBrg != 0) {
                                        int idxBrg = pilihBrg - 1;
                                        if (idxBrg < 0 || idxBrg >= jmlBarang) {
                                            System.out.println("Nomor tidak valid!");
                                        } else if (mBarang[idxBrg].getStok() <= 0) {
                                            System.out.println("Kuota habis!");
                                        } else {
                                            System.out.print("Jumlah = ");
                                            int qty = Integer.parseInt(sc.nextLine().trim());
                                            if (qty > mBarang[idxBrg].getStok()) {
                                                System.out.println("Jumlah melebihi kuota! Tersedia: "
                                                        + mBarang[idxBrg].getStok());
                                            } else {
                                                mBarang[idxBrg].setStok(mBarang[idxBrg].getStok() - qty);
                                                Trx.tambahTransaksi(mBarang[idxBrg], qty);
                                                System.out.println("Layanan ditambahkan ke pesanan!");
                                                Trx.cetakTransaksi();
                                            }
                                        }
                                    }
                                } while (pilihBrg != 0);
                                break;

                            case 2: // Hapus layanan dari belanja
                                if (Trx.getIdx() == 0) {
                                    System.out.println("Daftar pesanan kosong!");
                                    break;
                                }
                                Trx.cetakTransaksi();
                                System.out.print("Nomor layanan yang dihapus : ");
                                int noHapusTrx = Integer.parseInt(sc.nextLine().trim()) - 1;
                                if (noHapusTrx < 0 || noHapusTrx >= Trx.getIdx()) {
                                    System.out.println("Nomor tidak valid!");
                                    break;
                                }
                                System.out.print("Yakin hapus? (1.Ya / 2.Tidak) : ");
                                int konfHapusTrx = Integer.parseInt(sc.nextLine().trim());
                                if (konfHapusTrx == 1) {
                                    cLayanan brgHapus = Trx.getBarangAt(noHapusTrx);
                                    int qtyHapus = Trx.getQtyAt(noHapusTrx);
                                    Trx.hapusTransaksi(noHapusTrx);
                                    brgHapus.setStok(brgHapus.getStok() + qtyHapus);
                                    System.out.println("Layanan berhasil dihapus dari pesanan!");
                                } else {
                                    System.out.println("Hapus dibatalkan.");
                                }
                                break;

                            case 3: // Bayar
                                if (Trx.getIdx() == 0) {
                                    System.out.println("Daftar pesanan kosong!");
                                    break;
                                }
                                Trx.cetakTransaksi();
                                System.out.print("Uang Pembayaran : Rp.");
                                double uang = Double.parseDouble(sc.nextLine().trim());
                                if (uang < Trx.getFinalTotal()) {
                                    System.out.println("Uang tidak cukup! Kurang: Rp."
                                            + (Trx.getFinalTotal() - uang));
                                } else {
                                    Trx.prosesBayar(uang);
                                    totalPemasukan += Trx.getFinalTotal();
                                    if (isPelanggan) {
                                        pembeliTrx.tambahBelanja(Trx.getFinalTotal());
                                    }
                                    System.out.println("Pembayaran berhasil! Terima kasih.");
                                    sudahBayar = true;
                                    pilihTrx = 4;
                                }
                                break;

                            case 4: // Kembali
                                if (!sudahBayar && Trx.getIdx() > 0) {
                                    System.out.println("Transaksi dibatalkan. Kuota dikembalikan.");
                                    for (int i = 0; i < Trx.getIdx(); i++) {
                                        Trx.getBarangAt(i).setStok(
                                                Trx.getBarangAt(i).getStok() + Trx.getQtyAt(i));
                                    }
                                } else {
                                    System.out.println("Kembali ke menu utama.");
                                }
                                break;

                            default:
                                System.out.println("Pilihan tidak valid!");
                        }
                    } while (pilihTrx != 4);
                    break;

                // ==================== SELESAI ====================
                case 4:
                    System.out.println("\n=================================");
                    System.out.println("   LAPORAN HARIAN PHOTO STUDIO   ");
                    System.out.println("=================================");
                    System.out.println("Total Pemasukan : Rp." + totalPemasukan);

                    // Spek Tambahan: daftar belanja pelanggan (diurutkan terbesar)
                    if (jmlPembeli > 0) {
                        System.out.println("\n--- Total Belanja Pelanggan ---");
                        // bubble sort descending berdasarkan totalBelanja
                        for (int i = 0; i < jmlPembeli - 1; i++) {
                            for (int j = 0; j < jmlPembeli - i - 1; j++) {
                                if (mPembeli[j].getTotalBelanja() < mPembeli[j + 1].getTotalBelanja()) {
                                    cPembeli tmp = mPembeli[j];
                                    mPembeli[j] = mPembeli[j + 1];
                                    mPembeli[j + 1] = tmp;
                                }
                            }
                        }
                        for (int i = 0; i < jmlPembeli; i++) {
                            System.out.println((i + 1) + ". " + mPembeli[i].getNama()
                                    + " : Rp." + mPembeli[i].getTotalBelanja());
                        }
                    }
                    System.out.println("=================================");
                    System.out.println("Terima kasih! Aplikasi ditutup.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 4);

        sc.close();
    }
}
