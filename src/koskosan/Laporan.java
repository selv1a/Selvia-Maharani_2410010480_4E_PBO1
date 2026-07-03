package koskosan;

// [NILAI PLUS: INTERFACE]
// Mengapa pakai ini? Sebagai kontrak suci yang menjamin class apa pun 
// yang mengimplementasikannya PASTI memiliki kedua fungsi cetak laporan ini.
public interface Laporan {
    void cetakLaporanKamar();
    void cetakLaporanPendapatan();
}