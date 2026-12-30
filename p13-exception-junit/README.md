# p12-dao-jdbc-siperpus

Tugas 12 - Integrasi GUI dan Database dengan DAO, Pemrograman Berbasis Objek 2 (TIF1508).
Nama: Haura Nielta Azkiya | NPM: 2410010181

Aplikasi data buku SiPerpus dari Pertemuan 10 yang kini menyimpan data di MySQL (database `pbo2_perpustakaan`) melalui `BukuDaoJdbc`. View dan controller tidak mengenal SQL; seluruh SQL tabel buku berada di `dao.jdbc.BukuDaoJdbc`.

## Perubahan dari Pertemuan 10

| File | Perubahan |
|---|---|
| `config/Database.java` | Baru: satu-satunya tempat yang membuka koneksi (membaca `config.properties`) |
| `dao/DataAksesException.java` | Baru: membungkus `SQLException` menjadi exception milik aplikasi (unchecked) |
| `dao/jdbc/BukuDaoJdbc.java` | Baru: implementasi `BukuDao` dengan `PreparedStatement` dan try-with-resources |
| `controller/BukuController.java` | Setiap aksi dibungkus `jalankan()` agar kegagalan database menjadi pesan untuk pengguna |
| `AplikasiBuku.java` | `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoJdbc()`; judul jendela diberi keterangan MySQL |
| `pom.xml`, `database/`, `config.example.properties`, `.gitignore` | Ditambahkan: Connector/J 8.4.0, skrip database, contoh konfigurasi |
| `Buku`, `BukuDao`, `PanelBuku`, `DialogBuku`, `JendelaBuku` (dan `.form`), `BukuTableModel` | Tidak berubah |

## Cara menjalankan

1. Buka Laragon, klik **Start All**, lalu buka HeidiSQL dan jalankan `database/pbo2_perpustakaan.sql`.
2. Salin `config.example.properties` menjadi `config.properties` (kredensial pribadi, tidak di-commit).
3. Di NetBeans, klik kanan proyek, pilih **Clean and Build**, lalu jalankan `AplikasiBuku`.

## Jawaban Eksperimen Praktikum 6

1. **Menambah buku, menutup aplikasi, lalu menjalankannya lagi.** Buku yang ditambahkan masih ada, karena disimpan di tabel `buku` pada MySQL. Pada aplikasi Pertemuan 10 (`BukuDaoMemori`), data hanya hidup di `List` dalam memori sehingga hilang saat aplikasi ditutup dan setiap dibuka kembali ke lima buku contoh.
2. **Menghapus buku PBO-001.** Penghapusan ditolak karena PBO-001 sudah tercatat di tabel `peminjaman` (kolom `buku_id`) dan kolom itu memiliki FOREIGN KEY `fk_peminjaman_buku` ke `buku (id)`. MySQL melempar `SQLIntegrityConstraintViolationException`. Alur pesannya: `BukuDaoJdbc.hapus()` menangkap exception itu pada blok `catch` khusus lalu melempar `DataAksesException` berisi kalimat "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman."; `BukuController.jalankan()` menangkapnya dan menyerahkannya ke `PanelBuku.tampilkanKesalahan()`, yang menampilkan dialog dengan kalimat tersebut ditambah baris "Detail" dari pesan asli MySQL. Kalimat utamanya berasal dari DAO, sedangkan detailnya dari MySQL.
3. **Laragon di-Stop lalu tombol Cari diklik.** `Database.buka()` gagal membuka koneksi (`SQLException`: Communications link failure), `BukuDaoJdbc.query()` membungkusnya menjadi `DataAksesException("Data buku gagal dibaca.")`, lalu `jalankan()` menampilkan dialog "Data buku gagal dibaca." disertai "Detail: Communications link failure ...". Aplikasi tidak berhenti; setelah MySQL dinyalakan kembali, tombol Cari berfungsi lagi.
4. **`UPDATE` di HeidiSQL lalu klik Cari.** Tabel langsung berubah karena setiap klik Cari memanggil `muatData()` yang menjalankan `SELECT` baru ke MySQL melalui DAO, lalu `BukuTableModel.setData()` mengganti seluruh isi tabel. Aplikasi tidak menyimpan salinan data (tidak ada cache), jadi perubahan dari sumber lain langsung terlihat.
5. **Kembali ke `BukuDaoMemori.denganContoh()`.** Ya, aplikasi tetap berjalan walaupun MySQL mati, karena `BukuDaoMemori` hanya memakai `List` di memori dan tidak pernah memanggil `Database.buka()`. Ini menunjukkan keuntungan interface DAO: controller dan view tidak berubah, hanya satu baris di `AplikasiBuku`.

## Deklarasi Penggunaan AI

Saya menggunakan Claude (Anthropic) untuk membantu menyusun kerangka proyek p12-dao-jdbc-siperpus (kelas Database, DataAksesException, BukuDaoJdbc, perubahan controller) serta draf README dan jawaban eksperimen. Saya menjalankan dan memeriksa hasilnya sendiri sebelum dikumpulkan.
