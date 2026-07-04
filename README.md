# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah aplikasi manajemen kos-kosan menggunakan Java sebagai tugas akhir dari mata kuliah Pemrograman Berbasis Objek 1.

## Deskripsi

Aplikasi ini menerima input berupa data kamar kos dan data penghuni, dan memberikan output berupa informasi kamar yang tersedia, status hunian, riwayat pembayaran sewa, serta laporan total pendapatan kos.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Polymorphism, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Kamar`, `KamarStandar`, `KamarVIP`, `KamarDeluxe`, `Penghuni`, `Pembayaran`, dan `KosManager` adalah contoh dari class.

```bash
public abstract class Kamar {
    ...
}

public class KamarStandar extends Kamar {
    ...
}

public class KosManager implements Laporan {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `new KosManager(20, 20)`, `new KamarStandar(...)`, dan `new Scanner(System.in)` adalah contoh pembuatan object.

```bash
static KosManager manager = new KosManager(20, 20);
manager.tambahKamar(new KamarStandar("A1", 12, 600000));
manager.tambahKamar(new KamarVIP("B1", 16, 800000, 200000));
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `nomorKamar`, `ukuran`, `hargaSewa`, dan `status` adalah contoh atribut.

```bash
protected String nomorKamar;
protected double ukuran;
protected double hargaSewa;
protected StatusKamar status;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `Kamar` dan semua anak kelasnya.

```bash
public Kamar(String nomorKamar, double ukuran, double hargaSewa) {
    this.nomorKamar = nomorKamar;
    this.ukuran = ukuran;
    this.hargaSewa = hargaSewa;
    this.status = StatusKamar.KOSONG;
}

public KamarStandar(String nomorKamar, double ukuran, double hargaSewa) {
    super(nomorKamar, ukuran, hargaSewa);
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setHargaSewa` dan `setStatus` adalah contoh method mutator.

```bash
public void setHargaSewa(double hargaSewa) {
    if (hargaSewa > 0) {
        this.hargaSewa = hargaSewa;
    }
}

public void setStatus(StatusKamar status) {
    this.status = status;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getNomorKamar`, `getUkuran`, `getHargaSewa`, dan `getStatus` adalah contoh method accessor.

```bash
public String getNomorKamar() { return nomorKamar; }
public double getUkuran()     { return ukuran; }
public double getHargaSewa()  { return hargaSewa; }
public StatusKamar getStatus(){ return status; }
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi protected atau private dan hanya bisa diakses melalui method. Pada kode ini, atribut di `Kamar` bersifat `protected` dan atribut di `Penghuni` serta `Pembayaran` bersifat `private`.

```bash
protected String nomorKamar;
protected double hargaSewa;

private String nama;
private String ktp;
private Pembayaran[] riwayatPembayaran;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `KamarStandar`, `KamarVIP`, dan `KamarDeluxe` mewarisi `Kamar` dengan sintaks `extends`.

```bash
public class KamarStandar extends Kamar { ... }
public class KamarVIP extends Kamar { ... }
public class KamarDeluxe extends Kamar { ... }
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Ini memungkinkan metode-metode dengan nama yang sama untuk berperilaku berbeda tergantung pada tipe objek yang mereka manipulasi. Pada kode ini, method `hitungBiayaBulanan()` di-override dengan logika berbeda di setiap anak kelas.

```bash
// KamarStandar: biaya flat
@Override
public double hitungBiayaBulanan() { return hargaSewa; }

// KamarVIP: biaya + fasilitas
@Override
public double hitungBiayaBulanan() { return hargaSewa + biayaFasilitas; }

// KamarDeluxe: biaya + AC + WiFi
@Override
public double hitungBiayaBulanan() { return hargaSewa + biayaAC + biayaWifi; }
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `switch` pada menu utama di `Main.java` dan seleksi `if else` untuk validasi data di `KosManager.java`.

```bash
switch (pilihan) {
    case 1: tambahKamarBaru(); break;
    case 2: manager.cetakLaporanKamar(); break;
    case 3: prosesCheckIn(); break;
    default: System.out.println("Pilihan menu salah, coba lagi!");
}

if (k.getStatus() == StatusKamar.TERISI) {
    throw new KamarPenuhException("Kamar sudah dihuni orang lain!");
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan `do-while` untuk menu utama dan `for` untuk mencari data serta menampilkan laporan.

```bash
do {
    // tampilkan menu dan baca pilihan
} while (pilihan != 0);

for (int i = 0; i < jumlahKamar; i++) {
    System.out.println((i + 1) + ". " + daftarKamar[i].infoSingkat());
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input keyboard dan `System.out.println` untuk menampilkan output.

```bash
Scanner sc = new Scanner(System.in);
System.out.print("Nama Penghuni : ");
String nama = sc.nextLine();

System.out.println("Proses Check-in Berhasil!");
manager.cetakLaporanKamar();
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `Kamar[] daftarKamar`, `Penghuni[] daftarPenghuni`, dan `Pembayaran[] riwayatPembayaran` adalah contoh penggunaan array.

```bash
private Kamar[]    daftarKamar    = new Kamar[20];
private Penghuni[] daftarPenghuni = new Penghuni[20];
private Pembayaran[] riwayatPembayaran = new Pembayaran[12];
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan custom exception `KamarPenuhException` dan `DataTidakValidException`, serta `try catch` untuk menangani error agar program tidak crash.

```bash
try {
    manager.checkinPenghuni(nama, ktp, hp, no, tgl);
    System.out.println("Proses Check-in Berhasil!");
} catch (KamarPenuhException | DataTidakValidException e) {
    System.out.println("Gagal Check-In: " + e.getMessage());
}
```

## Usulan Nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Selvia Maharani  
NPM: 2410010480
