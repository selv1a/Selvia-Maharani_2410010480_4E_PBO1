package koskosan;

// [RUBRIK 12: IO SEDERHANA] - Mengimpor Scanner untuk membaca input keyboard.
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    
    // [RUBRIK 2: OBJECT] - Instansiasi objek utama 'manager' dari class KosManager.
    static KosManager manager = new KosManager(20, 20); 

    public static void main(String[] args) {
        isiDataAwal(); // Mengisi data contoh otomatis agar program tidak kosong melompong saat dijalankan.
        int pilihan;
        
        // [RUBRIK 11: PERULANGAN DO-WHILE] - Menjaga agar aplikasi menu interaktif terus berputar.
        do {
            System.out.println("\n=== SISTEM INTERAKTIF KOS BERKAH ===");
            System.out.println("1. Tambah Kamar Baru");
            System.out.println("2. Lihat Daftar Kamar");
            System.out.println("3. Check-In Penghuni Baru");
            System.out.println("4. Lihat Daftar Penghuni");
            System.out.println("5. Catat Pembayaran Sewa");
            System.out.println("6. Laporan Pendapatan Kos");
            System.out.println("0. Keluar Aplikasi");
            System.out.print("Pilih Menu: ");
            pilihan = sc.nextInt();
            sc.nextLine(); // Pembersih sisa enter keyboard.

            // [RUBRIK 10: SELEKSI SWITCH-CASE] - Membaca angka menu pilihan user.
            switch (pilihan) {
                case 1: tambahKamarBaru(); break;
                case 2: manager.cetakLaporanKamar(); break;
                case 3: prosesCheckIn(); break;
                case 4: tampilkanDaftarPenghuni(); break;
                case 5: prosesPembayaran(); break;
                case 6: manager.cetakLaporanPendapatan(); break;
                case 0: System.out.println("Terima kasih! Aplikasi ditutup."); break;
                default: System.out.println("Pilihan menu salah, coba lagi!");
            }
        } while (pilihan != 0);
    }

    static void tambahKamarBaru() {
        try {
            System.out.print("Nomor Kamar: "); String no = sc.nextLine();
            System.out.print("Ukuran (m2): "); double uk = sc.nextDouble();
            System.out.print("Harga Sewa : "); double hg = sc.nextDouble();
            System.out.println("Tipe: 1. Standar | 2. VIP | 3. Deluxe");
            System.out.print("Pilihan Tipe: "); int tipe = sc.nextInt(); sc.nextLine();

            // Seleksi pembuatan Objek Kamar asli berdasarkan tipenya (Instansiasi Objek)
            if (tipe == 1) manager.tambahKamar(new KamarStandar(no, uk, hg));
            else if (tipe == 2) {
                System.out.print("Biaya Fasilitas VIP: "); double f = sc.nextDouble(); sc.nextLine();
                manager.tambahKamar(new KamarVIP(no, uk, hg, f));
            } else {
                System.out.print("Biaya AC: "); double ac = sc.nextDouble();
                System.out.print("Biaya Wifi: "); double wf = sc.nextDouble(); sc.nextLine();
                manager.tambahKamar(new KamarDeluxe(no, uk, hg, ac, wf));
            }
            System.out.println("Kamar baru sukses terdaftar!");
        } catch (Exception e) {
            System.out.println("Gagal input data kamar!"); sc.nextLine();
        }
    }

    static void prosesCheckIn() {
        // [RUBRIK 14: ERROR HANDLING TRY-CATCH] - Menjaga program dari kehancuran runtime crash.
        try {
            System.out.print("Nama Penghuni : "); String nama = sc.nextLine();
            System.out.print("Nomor KTP     : "); String ktp = sc.nextLine();
            System.out.print("Nomor HP      : "); String hp = sc.nextLine();
            System.out.print("Pilih No Kamar: "); String no = sc.nextLine();
            System.out.print("Tanggal Masuk : "); String tgl = sc.nextLine();
            
            manager.checkinPenghuni(nama, ktp, hp, no, tgl);
            System.out.println("Proses Check-in Berhasil!");
            
        // [NILAI PLUS: MULTI-CATCH EXCEPTION] -> Menangkap dua jenis custom exception sekaligus dalam satu blok catch.
        } catch (KamarPenuhException | DataTidakValidException e) {
            System.out.println("Gagal Check-In: " + e.getMessage()); // Menampilkan pesan error kustom kita.
        }
    }

    static void tampilkanDaftarPenghuni() {
        System.out.println("\n========= DAFTAR PENGHUNI =========");
        int jumlah = manager.getJumlahPenghuni();
        if (jumlah == 0) { System.out.println("Belum ada penghuni."); return; }
        Penghuni[] daftar = manager.getDaftarPenghuni();
        for (int i = 0; i < jumlah; i++) {
            System.out.println((i + 1) + ". " + daftar[i].getNama() + " - Kamar " + 
                    daftar[i].getKamar().getNomorKamar() + " (" + daftar[i].getKamar().getTipeKamar() + ")");
        }
    }

    static void prosesPembayaran() {
        try {
            System.out.print("Nama Penghuni: "); String nama = sc.nextLine();
            Penghuni p = manager.cariPenghuni(nama);
            if (p == null) { System.out.println("Penghuni tidak ditemukan!"); return; }

            System.out.print("ID Transaksi : "); String id = sc.nextLine();
            System.out.print("Tanggal Bayar: "); String tgl = sc.nextLine();
            System.out.print("Jumlah Uang  : "); double jml = sc.nextDouble(); sc.nextLine();

            p.bayarSewa(id, tgl, jml);
            System.out.println("Pembayaran berhasil dicatat!");
        } catch (Exception e) {
            System.out.println("Gagal mencatat transaksi!");
        }
    }

    // DATA INSTAN AWAL (Membuat OBJECT secara langsung di kode agar program tidak kosong saat di-Run)
    static void isiDataAwal() {
        try {
            manager.tambahKamar(new KamarStandar("A1", 12, 600000));
            manager.tambahKamar(new KamarVIP("B1", 16, 800000, 200000));
            manager.checkinPenghuni("Ahmad Fauzi", "6371xxx", "0812xxx", "A1", "01-01-2026");
            Penghuni ahmad = manager.cariPenghuni("Ahmad Fauzi");
            ahmad.bayarSewa("TRX001", "01-01-2026", 600000);
        } catch (Exception e) {}
    }
}