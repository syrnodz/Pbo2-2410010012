### pertanyaan refleksi

![output log](img/screenshot-2026-12-06_17.27.59.png)

1. Apa perbedaan executeQuery dan executeUpdate
executeQuery() digunakan untuk menjalankan perintah SQL yang mengembalikan kumpulan data (seperti SELECT) dan mengembalikan objek ResultSet untuk dibaca baris demi baris. Sedangkan executeUpdate() digunakan untuk menjalankan perintah yang mengubah data atau struktur tabel seperti INSERT, UPDATE, DELETE, atau DDL dan mengembalikan nilai int berupa jumlah baris yang terpengaruh.

2. Mengapa nomor parameter PreparedStatement dimulai dari 1 dan tidak mengikuti urutan kolom tabel
Nomor parameter menandakan posisi tanda tanya ? di dalam string SQL yang ditulis, bukan urutan kolom pada struktur tabel di database. Selain itu, standar JDBC memang memakai indeks berbasis 1 1-based indexing untuk parameter maupun kolom ResultSet agar selaras dengan konvensi SQL.

3. Jelaskan dengan kata-kata sendiri mengapa input admin' -- dapat membuat login tembus.
Jika input digabung langsung ke teks SQL, tanda petik tunggal (') menutup bagian username lebih awal, lalu tanda dua strip diikuti spasi membuat MySQL menganggap sisa perintah di belakangnya sebagai komentar. Akibatnya, kondisi pengecekan kata sandi ikut terabaikan dan query tetap bernilai benar walau kata sandi yang dimasukkan salah.

4. Apa akibatnya jika Connection tidak pernah ditutup pada aplikasi yang berjalan lama
Sumber daya koneksi dan memori akan terus terpakai tanpa dilepas connection leak. Jika dibiarkan, slot koneksi di server MySQL dapat penuh sehingga server menolak koneksi baru dan aplikasi berisiko mengalami error atau berhenti merespons.

5. Mengapa kredensial database tidak boleh ditulis di dalam kode
Dari sisi keamanan, kredensial yang tertulis langsung di kode berisiko terekspos jika kode dibagikan atau diunggah ke repository seperti GitHub. Dari sisi pengelolaan, menyimpan konfigurasi di file terpisah seperti config.properties memudahkan penyesuaian alamat, user, atau kata sandi di tiap lingkungan tanpa perlu mengubah dan mengompilasi ulang kode program.

### deklarasi pengguna ai/llm


 saya menggunakan ai/llm menggunakan google gemini model neon untuk memahami alur koneksi JDBC, penggunaan PreparedStatement, serta pencegahan SQL Injection dari ai/llm.
- Membantu merapikan kode, memeriksa log error dan solve masalah  
