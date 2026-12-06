package pbo2.p11.jdbc.dasar;

import java.sql.*;

public class CrudAnggotaKonsol {
    public static void main(String[] args) throws SQLException {
        tampilkanSemua();

        int id = tambah("2410099999", "Mahasiswa Uji", "Teknik Informatika", "uji@contoh.com");
        System.out.println("\nAnggota baru disimpan dengan id " + id);

        cariNama("Uji");
        ubahEmail("2410099999", "uji.baru@contoh.com");
        tampilkanSemua();

        hapusNpm("2410099999");
        tampilkanSemua();
    }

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

    static void tampilkanSemua() throws SQLException {
        String sql = "SELECT npm, nama, prodi, email FROM anggota ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            System.out.println("\nDaftar Anggota:");
            while (rs.next()) {
                System.out.printf("%-12s %-20s %-22s %s%n",
                        rs.getString("npm"),
                        rs.getString("nama"),
                        rs.getString("prodi"),
                        rs.getString("email"));
            }
        }
    }

    static void cariNama(String kata) throws SQLException {
        String sql = "SELECT npm, nama, prodi FROM anggota WHERE nama LIKE ? ORDER BY nama";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\nHasil pencarian nama \"" + kata + "\":");
                while (rs.next()) {
                    System.out.printf(" %s - %s (%s)%n",
                            rs.getString("npm"), rs.getString("nama"), rs.getString("prodi"));
                }
            }
        }
    }

    static void ubahEmail(String npm, String emailBaru) throws SQLException {
        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emailBaru);
            ps.setString(2, npm);
            int baris = ps.executeUpdate();
            System.out.println("\nEmail diubah, baris terpengaruh: " + baris);
        }
    }

    static void hapusNpm(String npm) throws SQLException {
        String sql = "DELETE FROM anggota WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, npm);
            int baris = ps.executeUpdate();
            System.out.println("\nAnggota dihapus, baris terpengaruh: " + baris);
        }
    }
}
