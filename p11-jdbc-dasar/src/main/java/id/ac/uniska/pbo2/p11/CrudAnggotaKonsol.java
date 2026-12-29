package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Latihan mandiri: operasi CRUD tabel anggota dengan PreparedStatement dan try-with-resources.
 * Anggota uji ditambahkan lalu dihapus lagi, sehingga program dapat dijalankan berulang kali.
 */
public class CrudAnggotaKonsol {

    private static final String NPM_UJI = "2410099999";
    private static final String NPM_PUNYA_PEMINJAMAN = "2410010001";

    public static void main(String[] args) throws SQLException {
        bersihkanSisaUji(); // jaga-jaga jika proses sebelumnya berhenti sebelum penghapusan

        System.out.println("=== Daftar anggota awal ===");
        tampilkanSemua();

        System.out.println("\n=== Tambah anggota uji ===");
        int id = tambah(NPM_UJI, "Anggota Uji", "Teknik Informatika", "uji@contoh.com");
        System.out.println("Anggota baru disimpan dengan id " + id);

        System.out.println("\n=== Cari nama yang mengandung \"uji\" ===");
        cariNama("uji");

        System.out.println("\n=== Ubah email ===");
        ubahEmail(NPM_UJI, "uji.baru@contoh.com");
        cariNama("uji");

        System.out.println("\n=== Hapus anggota uji ===");
        hapusNpm(NPM_UJI);
        tampilkanSemua();

        System.out.println("\n=== Coba hapus anggota " + NPM_PUNYA_PEMINJAMAN + " ===");
        try {
            hapusNpm(NPM_PUNYA_PEMINJAMAN);
        } catch (SQLException e) {
            System.out.println("Ditolak MySQL: " + e.getMessage());
        }
    }

    /** CREATE: menyimpan anggota baru dan mengembalikan id yang dibuat MySQL. */
    static int tambah(String npm, String nama, String prodi, String email) throws SQLException {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            ps.setString(4, email);
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return kunci.getInt(1);
            }
        }
    }

    /** READ: menampilkan NPM, nama, dan prodi, diurutkan berdasarkan NPM. */
    static void tampilkanSemua() throws SQLException {
        String sql = "SELECT npm, nama, prodi FROM anggota ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.printf("%-10s %-20s %s%n", rs.getString("npm"),
                        rs.getString("nama"), rs.getString("prodi"));
            }
        }
    }

    /** READ dengan parameter: anggota yang namanya mengandung kata tertentu. */
    static void cariNama(String kata) throws SQLException {
        String sql = "SELECT npm, nama, email FROM anggota WHERE nama LIKE ? ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            try (ResultSet rs = ps.executeQuery()) {
                boolean ada = false;
                while (rs.next()) {
                    ada = true;
                    System.out.printf("%-10s %-20s %s%n", rs.getString("npm"),
                            rs.getString("nama"), rs.getString("email"));
                }
                if (!ada) {
                    System.out.println("(tidak ada anggota yang cocok)");
                }
            }
        }
    }

    /** UPDATE: mengubah email berdasarkan NPM dan mencetak jumlah baris terpengaruh. */
    static void ubahEmail(String npm, String emailBaru) throws SQLException {
        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emailBaru);
            ps.setString(2, npm);
            int baris = ps.executeUpdate();
            System.out.println("Email diubah, baris terpengaruh: " + baris);
        }
    }

    /** DELETE: menghapus anggota berdasarkan NPM dan mencetak jumlah baris terpengaruh. */
    static void hapusNpm(String npm) throws SQLException {
        String sql = "DELETE FROM anggota WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, npm);
            int baris = ps.executeUpdate();
            System.out.println("Anggota dihapus, baris terpengaruh: " + baris);
        }
    }

    /** Menghapus anggota uji yang tertinggal dari proses sebelumnya, tanpa mencetak apa pun. */
    private static void bersihkanSisaUji() throws SQLException {
        String sql = "DELETE FROM anggota WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, NPM_UJI);
            ps.executeUpdate();
        }
    }
}
