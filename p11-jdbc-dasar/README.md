# p11-jdbc-dasar

Tugas 11 - Akses Database dengan JDBC, Pemrograman Berbasis Objek 2 (TIF1508).
Nama: Haura Nielta Azkiya | NPM: 2410010181

Proyek konsol untuk berlatih JDBC dengan MySQL (database `pbo2_perpustakaan`): koneksi terpusat, CRUD dengan `PreparedStatement`, `try-with-resources`, dan demonstrasi SQL injection.

| Kelas | Keterangan |
|---|---|
| `KoneksiDatabase` | Membuka koneksi; alamat, user, dan kata sandi dibaca dari `config.properties` |
| `UjiKoneksi` | Menguji koneksi ke MySQL |
| `CrudBukuKonsol` | CRUD tabel buku (Praktikum 5) |
| `DemoSqlInjection` | Perbandingan penggabungan String dan `PreparedStatement` (Praktikum 6) |
| `CrudAnggotaKonsol` | Latihan mandiri: CRUD tabel anggota |

## Cara menjalankan

1. Buka Laragon, klik **Start All**, lalu buka HeidiSQL dan jalankan `database/pbo2_perpustakaan.sql` (skrip ini membuat ulang database, aman dijalankan kapan saja).
2. Salin `config.example.properties` menjadi `config.properties`, lalu sesuaikan dengan MySQL di komputer masing-masing. `config.properties` tidak di-commit (tercantum di `.gitignore`).
3. Di NetBeans, klik kanan proyek, pilih **Clean and Build**, lalu jalankan `UjiKoneksi` untuk memastikan koneksi berhasil.
4. Jalankan `CrudAnggotaKonsol` (klik kanan, **Run File**).

`config.properties` dibaca dari folder kerja, jadi jalankan kelas dari NetBeans pada proyek ini (folder kerjanya adalah folder proyek).

## Tangkapan layar keluaran CrudAnggotaKonsol

![Keluaran CrudAnggotaKonsol](docs/keluaran-crud-anggota.png)

## Jawaban Eksperimen Praktikum 6

1. **Laragon di-Stop lalu `UjiKoneksi` dijalankan.** Program tidak berhenti dengan error, tetapi mencetak pesan dari blok `catch (SQLException e)`, yaitu `Koneksi gagal: Communications link failure` (disertai keterangan bahwa paket terakhir dari server tidak diterima atau koneksi ditolak). Penyebabnya MySQL tidak berjalan sehingga tidak ada yang menerima koneksi di port 3306.
2. **`config.properties` diganti nama menjadi `config.txt`.** Terjadi `java.lang.IllegalStateException` dengan pesan "File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties.". Exception dilempar oleh method `KoneksiDatabase.bacaKonfigurasi()` (dipanggil dari `KoneksiDatabase.buka()`). Karena `IllegalStateException` adalah unchecked exception, ia tidak tertangkap oleh `catch (SQLException e)` di `UjiKoneksi`, sehingga program berhenti dengan stack trace.
3. **Kode `PBO-101` diubah menjadi `PBO-001`.** INSERT ditolak karena kode `PBO-001` sudah dipakai buku lain, sedangkan kolom `kode` didefinisikan `UNIQUE`. Constraint yang bekerja adalah **UNIQUE** pada kolom `kode` tabel `buku`; MySQL melempar `SQLIntegrityConstraintViolationException` ("Duplicate entry 'PBO-001' for key ..."). Program berhenti di pemanggilan `tambah` dan langkah berikutnya tidak berjalan.
4. **Baris `ps.setString(1, "%" + kata + "%")` dihapus.** Parameter `?` pada `WHERE judul LIKE ?` tidak mendapat nilai, sehingga `executeQuery()` melempar `SQLException` dengan pesan seperti "No value specified for parameter 1". Pencarian tidak berjalan.

## Penjelasan: mengapa menghapus anggota 2410010001 ditolak

Anggota dengan NPM 2410010001 (Siti Rahmah) sudah tercatat di tabel `peminjaman` (kolom `anggota_id`). Kolom itu memiliki **FOREIGN KEY** `fk_peminjaman_anggota` yang merujuk ke `anggota (id)`. MySQL menolak `DELETE` pada baris induk yang masih dirujuk baris anak, supaya data peminjaman tidak kehilangan pemiliknya. Pesan yang muncul: "Cannot delete or update a parent row: a foreign key constraint fails". Penghapusan hanya bisa dilakukan setelah data peminjaman anggota itu dihapus, atau pada anggota yang belum pernah meminjam.

## Deklarasi Penggunaan AI

Saya menggunakan Claude (Anthropic) untuk membantu menyusun kerangka proyek p11-jdbc-dasar, kelas CrudAnggotaKonsol, dan draf README serta jawaban eksperimen. Saya menjalankan dan memeriksa hasilnya sendiri sebelum dikumpulkan.
