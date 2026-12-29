# p10-mvc-siperpus

Tugas 10 - Class Diagram dan MVC, Pemrograman Berbasis Objek 2 (TIF1508).
Nama: Haura Nielta Azkiya | NPM: 2410010181

Aplikasi data buku SiPerpus dengan pola MVC. Penyimpanan data memakai DAO di memori, sehingga data kembali ke data contoh saat aplikasi ditutup.

## Struktur paket

Paket dasar: `id.ac.uniska.pbo2.siperpus`

| Paket | Isi |
|---|---|
| `model` | `Buku` (record) |
| `dao` | `BukuDao` (interface) |
| `dao.memori` | `BukuDaoMemori`, penyimpanan di memori beserta data contoh |
| `view` | `PanelBuku` (JPanel Form), `DialogBuku` (JDialog Form), `JendelaBuku` (JFrame Form), `BukuTableModel`; file `.java` dan `.form` |
| `controller` | `BukuController` |
| (akar) | `AplikasiBuku`, merakit model, view, dan controller |

## Cara menjalankan

1. Pasang JDK 21 atau lebih baru dan Apache NetBeans.
2. Buka proyek di NetBeans (**File > Open Project**), lalu klik kanan proyek dan pilih **Clean and Build**.
3. Jalankan kelas `AplikasiBuku` (klik kanan, **Run File**).

## Jawaban Eksperimen Praktikum 6

1. **`BukuDaoMemori.denganContoh()` diganti `new BukuDaoMemori()`.** Aplikasi terbuka dengan tabel kosong dan status "Menampilkan 0 buku"; tombol Ubah dan Hapus nonaktif karena tidak ada baris yang dipilih. Yang perlu diubah hanya `AplikasiBuku` (satu baris). `BukuController` dan `PanelBuku` tidak berubah karena hanya mengenal interface `BukuDao`, bukan cara DAO mengisi datanya.
2. **Menambah buku berkode PBO-001.** Kode itu sudah dipakai, sehingga muncul pesan "Kode PBO-001 sudah dipakai buku lain.". Setelah pesan ditutup, dialog muncul kembali dengan isian sebelumnya (kode, judul, penulis, tahun, dan stok) sehingga tidak perlu mengetik ulang. Hal ini terjadi karena controller memakai perulangan `while (true)` dan memanggil `tampilkanDialog` dengan isian terakhir sebagai buku awal.
3. **`dao.hapus` dipindahkan ke `PanelBuku`.** `PanelBuku` harus mengimpor `BukuDao` (dan `PanelBuku` perlu memegang objek DAO). Ini melanggar MVC karena view jadi mengetahui dan memanggil lapisan data secara langsung, padahal tugas view hanya menampilkan data dan meneruskan aksi pengguna. Akibatnya, aturan bisnis dan penyimpanan tercampur dengan tampilan, controller kehilangan perannya, dan mengganti penyimpanan (misalnya ke MySQL) berarti ikut mengubah kode tampilan.
4. **Menambah `List<Buku> stokHabis();` pada `BukuDao`.** `BukuDaoMemori` langsung gagal dikompilasi karena kelas itu `implements BukuDao` tetapi belum menulis method `stokHabis()` (pesan: kelas harus menjadi abstract atau mengimplementasikan method tersebut). `BukuController` dan view tidak terpengaruh karena hanya memakai interface. Nantinya `BukuDaoJdbc` juga harus menambahkan method yang sama.
5. **Tombol Cetak ditambahkan di tab Design tanpa event.** Kelas yang perlu diubah adalah `BukuController`: pasang `addActionListener` pada tombol itu dan tulis method `cetak()` di sana. `PanelBuku` hanya perlu menambah getter (misalnya `getCetakButton()`) agar controller dapat memasang listener. Aksinya tidak ditulis di `PanelBuku` karena view hanya menyusun komponen dan menampilkan data; menanggapi aksi pengguna dan memanggil model adalah tugas controller.

## Deklarasi Penggunaan AI

Saya menggunakan Claude (Anthropic) untuk membantu menyusun kerangka proyek p10-mvc-siperpus (kelas, file .form, dan draf README) serta menjelaskan jawaban eksperimen. Saya menjalankan dan memeriksa hasilnya sendiri sebelum dikumpulkan.
