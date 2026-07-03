package koskosan;

// [NILAI PLUS: ENUM] -> Membatasi pilihan status kamar agar tidak bebas diisi teks sembarangan.
enum StatusKamar { KOSONG, TERISI }

// [RUBRIK 1 & 8: CLASS & INHERITANCE] - Menggunakan Abstract Class sebagai induk suci seluruh jenis kamar.
// Mengapa Abstract? Karena secara logika bisnis kos, kita tidak pernah membuat objek "Kamar" kosongan. 
// Yang disewakan pasti tipe spesifik (Standar/VIP/Deluxe).
public abstract class Kamar {
    // [RUBRIK 3 & 7: ATRIBUT & ENKAPSULASI] - Dipasang 'protected' supaya aman tapi bisa diwarisi langsung ke anak kelas.
    protected String nomorKamar;
    protected double ukuran;
    protected double hargaSewa;
    protected StatusKamar status;

    // [RUBRIK 4: CONSTRUCTOR] - Dipanggil otomatis untuk menginisialisasi data awal kamar baru.
    public Kamar(String nomorKamar, double ukuran, double hargaSewa) {
        this.nomorKamar = nomorKamar;
        this.ukuran = ukuran;
        this.hargaSewa = hargaSewa;
        this.status = StatusKamar.KOSONG; // Kamar baru otomatis berstatus KOSONG.
    }

    // [RUBRIK 6: ACCESSOR (GETTER)] - Pintu satu-satunya untuk mengambil data dari luar file.
    public String getNomorKamar() { return nomorKamar; }
    public double getUkuran() { return ukuran; }
    public double getHargaSewa() { return hargaSewa; }
    public StatusKamar getStatus() { return status; }

    // [RUBRIK 5 & 10: MUTATOR (SETTER) & SELEKSI] - Pintu satu-satunya untuk mengubah harga sewa secara aman.
    public void setHargaSewa(double hargaSewa) {
        if (hargaSewa > 0) { // Seleksi validasi: Harga sewa tidak boleh minus atau nol.
            this.hargaSewa = hargaSewa;
        }
    }
    public void setStatus(StatusKamar status) { this.status = status; }

    // [RUBRIK 9: POLYMORPHISM OVERRIDING] - Method bayangan tanpa bodi yang wajib diisi logikanya oleh anak kelas.
    public abstract double hitungBiayaBulanan();
    public abstract String getTipeKamar();

    public String infoSingkat() {
        return "[" + getTipeKamar() + "] Kamar " + nomorKamar + " (" + ukuran + " m2) - Rp" + String.format("%,.0f", hitungBiayaBulanan()) + "/bln [" + status + "]";
    }
}

// ==========================================
// TURUNAN INDUK (SUBCLASS) - BUKTI INHERITANCE
// ==========================================

class KamarStandar extends Kamar {
    public KamarStandar(String nomorKamar, double ukuran, double hargaSewa) {
        super(nomorKamar, ukuran, hargaSewa); // Menyodorkan data ke constructor induk.
    }
    @Override
    public double hitungBiayaBulanan() { return hargaSewa; } // Kamar standar harganya flat.
    @Override
    public String getTipeKamar() { return "Standar"; }
}

class KamarVIP extends Kamar {
    private double biayaFasilitas; // Enkapsulation private khusus VIP.

    public KamarVIP(String nomorKamar, double ukuran, double hargaSewa, double biayaFasilitas) {
        super(nomorKamar, ukuran, hargaSewa);
        this.biayaFasilitas = biayaFasilitas;
    }
    @Override
    public double hitungBiayaBulanan() { return hargaSewa + biayaFasilitas; } // Polimorfisme rumus VIP.
    @Override
    public String getTipeKamar() { return "VIP"; }
}

class KamarDeluxe extends Kamar {
    private double biayaAC;
    private double biayaWifi; // Fasilitas premium khusus deluxe.

    public KamarDeluxe(String nomorKamar, double ukuran, double hargaSewa, double biayaAC, double biayaWifi) {
        super(nomorKamar, ukuran, hargaSewa);
        this.biayaAC = biayaAC;
        this.biayaWifi = biayaWifi;
    }
    @Override
    public double hitungBiayaBulanan() { return hargaSewa + biayaAC + biayaWifi; } // Polimorfisme rumus Deluxe.
    @Override
    public String getTipeKamar() { return "Deluxe"; }
}