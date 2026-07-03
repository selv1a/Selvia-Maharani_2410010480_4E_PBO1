package koskosan;

// [NILAI PLUS: CUSTOM EXCEPTION] -> Membuat kelas error sendiri yang mewarisi sifat Exception bawaan Java.
class KamarPenuhException extends Exception { public KamarPenuhException(String p) { super(p); } }
class DataTidakValidException extends Exception { public DataTidakValidException(String p) { super(p); } }

// DATA TRANSAKSI PEMBAYARAN SEWA
class Pembayaran {
    private String idTransaksi, tanggal;
    private double jumlahBayar;
    public Pembayaran(String id, String tgl, double jml) {
        this.idTransaksi = id; this.tanggal = tgl; this.jumlahBayar = jml;
    }
    public double getJumlahBayar() { return jumlahBayar; }
}

// DATA PENGHUNI KOS
class Penghuni {
    private String nama, ktp, noHp;
    private Kamar kamar; // Hubungan Objek: Penghuni memegang satu Objek Kamar.
    private Pembayaran[] riwayatPembayaran = new Pembayaran[12]; // Array Transaksi sewa.
    private int jumlahBayar = 0;

    public Penghuni(String nama, String ktp, String noHp, Kamar kamar) {
        this.nama = nama; this.ktp = ktp; this.noHp = noHp; this.kamar = kamar;
    }
    public String getNama() { return nama; }
    public Kamar getKamar() { return kamar; }
    
    public void bayarSewa(String id, String tgl, double jml) throws DataTidakValidException {
        if (jml <= 0) throw new DataTidakValidException("Nominal pembayaran tidak boleh nol atau negatif!");
        if (jumlahBayar >= riwayatPembayaran.length) return;
        riwayatPembayaran[jumlahBayar++] = new Pembayaran(id, tgl, jml);
    }
    public double getTotalSudahDibayar() {
        double total = 0;
        for (int i = 0; i < jumlahBayar; i++) { total += riwayatPembayaran[i].getJumlahBayar(); }
        return total;
    }
}

// CORE SYSTEM MANAGER YANG MENGIMPLEMENTASIKAN INTERFACE LAPORAN
public class KosManager implements Laporan {
    // [RUBRIK 13: ARRAY INDIKATOR 1 & 2] - Array penampung data objek.
    private Kamar[] daftarKamar; 
    private int jumlahKamar = 0;
    private Penghuni[] daftarPenghuni; 
    private int jumlahPenghuni = 0;

    public KosManager(int kapKamar, int kapPenghuni) {
        this.daftarKamar = new Kamar[kapKamar];
        this.daftarPenghuni = new Penghuni[kapPenghuni];
    }

    public void tambahKamar(Kamar k) throws KamarPenuhException {
        if (jumlahKamar >= daftarKamar.length) throw new KamarPenuhException("Slot data kamar sudah penuh!");
        daftarKamar[jumlahKamar++] = k;
    }

    // CARI DATA KAMAR (Menggunakan [RUBRIK 11: PERULANGAN FOR] dan [RUBRIK 10: SELEKSI IF])
    public Kamar cariKamar(String no) {
        for (int i = 0; i < jumlahKamar; i++) {
            if (daftarKamar[i].getNomorKamar().equalsIgnoreCase(no)) return daftarKamar[i];
        }
        return null;
    }

    public Penghuni cariPenghuni(String nama) {
        for (int i = 0; i < jumlahPenghuni; i++) {
            if (daftarPenghuni[i].getNama().equalsIgnoreCase(nama)) return daftarPenghuni[i];
        }
        return null;
    }

    public void checkinPenghuni(String nama, String ktp, String hp, String noKamar, String tgl) 
            throws KamarPenuhException, DataTidakValidException {
        if (nama.trim().isEmpty() || ktp.trim().isEmpty()) throw new DataTidakValidException("Nama dan KTP wajib diisi!");
        Kamar k = cariKamar(noKamar);
        if (k == null) throw new DataTidakValidException("Nomor kamar tidak terdaftar!");
        if (k.getStatus() == StatusKamar.TERISI) throw new KamarPenuhException("Kamar " + noKamar + " sudah dihuni orang lain!");
        
        k.setStatus(StatusKamar.TERISI);
        daftarPenghuni[jumlahPenghuni++] = new Penghuni(nama, ktp, hp, k);
    }

    // REALISASI KONTRAK INTERFACE LAPORAN
    @Override
    public void cetakLaporanKamar() {
        System.out.println("\n=========== DAFTAR KAMAR ===========");
        if (jumlahKamar == 0) { System.out.println("Belum ada data kamar."); return; }
        for (int i = 0; i < jumlahKamar; i++) System.out.println((i + 1) + ". " + daftarKamar[i].infoSingkat());
    }

    @Override
    public void cetakLaporanPendapatan() {
        System.out.println("\n========= LAPORAN PENDAPATAN =========");
        if (jumlahPenghuni == 0) { System.out.println("Belum ada transaksi sewa."); return; }
        double totalSemua = 0;
        for (int i = 0; i < jumlahPenghuni; i++) {
            Penghuni p = daftarPenghuni[i];
            totalSemua += p.getTotalSudahDibayar();
            System.out.println((i + 1) + ". " + p.getNama() + " (Kamar " + p.getKamar().getNomorKamar() + ") - Total: Rp" + String.format("%,.0f", p.getTotalSudahDibayar()));
        }
        System.out.println("--------------------------------------");
        System.out.println("TOTAL PENDAPATAN KOS: Rp" + String.format("%,.0f", totalSemua));
    }

    public int getJumlahPenghuni() { return jumlahPenghuni; }
    public Penghuni[] getDaftarPenghuni() { return daftarPenghuni; }
}