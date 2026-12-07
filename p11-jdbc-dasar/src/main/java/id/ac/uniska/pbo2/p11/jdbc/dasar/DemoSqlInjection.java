package pbo2.p11.jdbc.dasar;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DemoSqlInjection {
    public static void main(String[] args) throws SQLException {
        String username = "admin' -- ";
        String password = "tebakan";

        System.out.println("Username yang diketik: " + username);
        System.out.println("Login dengan penggabungan String: "
                + (loginTidakAman(username, password) ? "BERHASIL" : "ditolak"));
        System.out.println("Login dengan PreparedStatement  : "
                + (loginAman(username, password) ? "BERHASIL" : "ditolak"));
    }

    // saran dari ai/llm menambahkan file simulasi sql injection
    // Simulasi login rentan sql Injection  penggabungan String langsung
    static boolean loginTidakAman(String username, String password) throws SQLException {
        String sql = "SELECT COUNT(*) FROM pengguna WHERE username = '" + username
                + "' AND password_hash = SHA2('" + password + "', 256)";
        System.out.println("SQL yang dikirim: " + sql);

        try (Connection conn = KoneksiDatabase.buka(); // Membuka koneksi database otomatis tertutup setelah blok try selesai
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            rs.next();
            return rs.getInt(1) > 0;
        }
    }

    // verifikasi proses menggunakan method untuk menerima user dan passwd dan mengembalikan boolean jika benar maka berhasil, jika salah sebaliknya
    static boolean loginAman(String username, String password) throws SQLException {
        String sql = "SELECT COUNT(*) FROM pengguna WHERE username = ? "
                + "AND password_hash = SHA2(?, 256)";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }
}
