# Sistem Manajemen Kos-Kosan 

## Identitas 

| | |
|---|---|
| **Nama** | Selvia Maharani |
| **NPM** | 2410010480 |
| **Kelas** | 4E REG BJM |
| **Mata Kuliah** | Pemrograman Berbasis Objek 1 |
| **Dosen** | Muhammad Edya Rosadi, S.Kom., M.Kom. |
| **Universitas** | Universitas Islam Kalimantan Muhammad Arsyad Al Banjari Banjarmasin |

---

## Deskripsi Program

Program ini adalah aplikasi manajemen kos-kosan berbasis konsol (CLI) 
menggunakan bahasa pemrograman Java. Program dapat digunakan untuk:

- Menambah data kamar kos (Standar, VIP, Deluxe)
- Melihat daftar seluruh kamar beserta statusnya
- Melakukan check-in penghuni baru ke kamar yang tersedia
- Melihat daftar penghuni yang sedang menempati kamar
- Mencatat pembayaran sewa bulanan penghuni
- Melihat laporan total pendapatan kos

---

## Struktur File Program
SistemKosKosan/
└── src/
└── koskosan/
├── Laporan.java      → Interface kontrak cetak laporan
├── Kamar.java        → Enum, Abstract Class induk, dan 3 turunan kamar
├── KosManager.java   → Custom Exception, Pembayaran, Penghuni, KosManager
└── Main.java         → Program utama, menu interaktif

---

## Penjelasan Singkat Setiap File

### Laporan.java
Berisi **interface Laporan** — kontrak yang mewajibkan siapapun 
yang menggunakannya untuk membuat method `cetakLaporanKamar()` 
dan `cetakLaporanPendapatan()`.

### Kamar.java
Berisi 5 entitas:
- `enum StatusKamar` → membatasi status kamar hanya KOSONG atau TERISI
- `abstract class Kamar` → induk/blueprint semua jenis kamar, berisi atribut, 
constructor, getter, setter, dan method abstract
- `class KamarStandar extends Kamar` → kamar biasa, biaya = harga sewa saja
- `class KamarVIP extends Kamar` → biaya = harga sewa + biaya fasilitas
- `class KamarDeluxe extends Kamar` → biaya = harga sewa + biaya AC + biaya WiFi

### KosManager.java
Berisi 5 entitas:
- `class KamarPenuhException` → custom exception saat kamar sudah terisi
- `class DataTidakValidException` → custom exception saat data tidak valid
- `class Pembayaran` → menyimpan data 1 transaksi bayar sewa
- `class Penghuni` → data penyewa kos, memiliki array riwayat pembayaran
- `class KosManager implements Laporan` → otak utama program, 
menyimpan array kamar dan penghuni

### Main.java
Berisi program utama dengan menu interaktif menggunakan Scanner (IO), 
perulangan do-while, seleksi switch-case, dan error handling try-catch.

---

## Tabel Perhitungan Nilai (Self-Assessment)

| No | Materi | Bobot | Ada di Kode? | Bukti Lokasi | Nilai Saya |
|---|---|:---:|:---:|---|:---:|
| 1 | Class | 5 | ✅ | `Kamar`, `Penghuni`, `Pembayaran`, `KosManager`, `Main`, dll di semua file | 5 |
| 2 | Object | 5 | ✅ | `Main.java` baris `new KosManager(20,20)`, `new KamarStandar(...)`, `new Scanner(...)` | 5 |
| 3 | Atribut | 5 | ✅ | `Kamar.java` → `nomorKamar`, `ukuran`, `hargaSewa`, `status` | 5 |
| 4 | Constructor | 5 | ✅ | `Kamar.java` → `public Kamar(String, double, double)`, semua anak kelas punya constructor sendiri | 5 |
| 5 | Mutator (Setter) | 5 | ✅ | `Kamar.java` → `setHargaSewa()`, `setStatus()` | 5 |
| 6 | Accessor (Getter) | 5 | ✅ | `Kamar.java` → `getNomorKamar()`, `getHargaSewa()`, `getStatus()`, dll | 5 |
| 7 | Encapsulation | 5 | ✅ | Semua atribut di `Kamar.java` bersifat `protected`, di `Penghuni` dan `Pembayaran` bersifat `private` | 5 |
| 8 | Inheritance | 5 | ✅ | `Kamar.java` → `KamarStandar extends Kamar`, `KamarVIP extends Kamar`, `KamarDeluxe extends Kamar` | 5 |
| 9 | Polymorphism | 10 | ✅ | Method `hitungBiayaBulanan()` di-override berbeda di KamarStandar/VIP/Deluxe. Dipanggil lewat array `Kamar[]` di `KosManager.cetakLaporanKamar()` | 10 |
| 10 | Seleksi | 5 | ✅ | `Main.java` → `switch-case` menu utama, `if-else` pilih tipe kamar. `KosManager.java` → `if` validasi data check-in | 5 |
| 11 | Perulangan | 5 | ✅ | `Main.java` → `do-while` menu utama. `KosManager.java` → `for` di `cariKamar()`, `cetakLaporanKamar()`, `cetakLaporanPendapatan()`. `Penghuni.java` → `for` di `getTotalSudahDibayar()` | 5 |
| 12 | IO Sederhana | 10 | ✅ | `Main.java` → `Scanner sc = new Scanner(System.in)` untuk input keyboard, `System.out.println()` untuk output ke layar | 10 |
| 13 | Array | 15 | ✅ | `KosManager.java` → `Kamar[] daftarKamar` dan `Penghuni[] daftarPenghuni`. `Penghuni` → `Pembayaran[] riwayatPembayaran` | 15 |
| 14 | Error Handling | 15 | ✅ | Custom exception `KamarPenuhException` dan `DataTidakValidException`. `try-catch` di `Main.java` method `prosesCheckIn()`, `prosesPembayaran()`, `tambahKamarBaru()` | 15 |
| | **TOTAL** | **100** | | | **100** |

---

## Materi Tambahan 

Berikut materi yang saya tambahkan di luar daftar syarat UAS:

| No | Materi | Lokasi | Penjelasan |
|---|---|---|---|
| 1 | Interface | `Laporan.java` | Kontrak method yang wajib diimplementasikan oleh KosManager |
| 2 | Abstract Class | `Kamar.java` | Class induk yang tidak bisa dibuat objeknya langsung |
| 3 | Enum | `Kamar.java` | Membatasi nilai status kamar agar tidak bisa diisi sembarangan |
| 4 | Custom Exception | `KosManager.java` | Exception buatan sendiri sesuai konteks kos-kosan, bukan pakai exception bawaan Java |
| 5 | Multi-catch | `Main.java` | Satu blok catch menangkap dua jenis exception sekaligus menggunakan operator `\|` |

---

## Link Video Penjelasan

▶️ [https://youtu.be/xm2x-BlQhDs]
