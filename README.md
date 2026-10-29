# HealthyCanteen

## 1. Deskripsi Aplikasi

HealthyCanteen adalah aplikasi berbasis Android yang dikembangkan untuk membantu pencatatan menu kantin dan penyajian informasi mengenai menu serta kelompok pangan. Aplikasi dibuat menggunakan Kotlin dan Jetpack Compose dengan Material 3.

## 2. Tujuan Aplikasi

Aplikasi ini bertujuan menyediakan antarmuka sederhana untuk memasukkan data menu, melihat daftar menu, dan mengetahui ringkasan data menu yang telah ditambahkan.

## 3. Pengguna Aplikasi

Pengguna aplikasi adalah orang yang bertugas memasukkan dan mengelola informasi menu kantin melalui aplikasi.

## 4. Fitur Utama

- Menambahkan data menu kantin.
- Memilih kategori menu.
- Memilih kelompok pangan.
- Memilih metode memasak.
- Memasukkan harga dan catatan menu.
- Memvalidasi data sebelum disimpan.
- Menampilkan menu dalam bentuk daftar.
- Menampilkan ringkasan jumlah menu dan kelompok pangan.
- Mengosongkan form menggunakan tombol Reset.

## 5. Teknologi yang Digunakan

- Bahasa pemrograman: Kotlin.
- Antarmuka: Jetpack Compose.
- Komponen desain: Material 3.
- Penyimpanan data: daftar sementara selama aplikasi berjalan.

## 6. Model Data

Data menu disimpan menggunakan data class `MenuKantin` dengan properti berikut:

| Properti       | Tipe Data | Keterangan |
|----------------|---|---|
| Nama           | String | Nama menu |
| Kategori       | String | Kategori menu |
| KelompokPangan | Set<String> | Kelompok pangan yang dipilih |
| MetodeMemasak  | String | Metode memasak menu |
| Harga          | Int | Harga menu |
| Catatan        | String | Catatan tambahan |

Aplikasi juga memiliki nilai `skorEdukatif` yang dihitung berdasarkan jumlah kelompok pangan yang dipilih, dengan nilai dibatasi pada rentang 1 sampai 3.

## 7. Validasi Input

Aplikasi melakukan validasi terhadap beberapa kondisi berikut:

- Nama menu wajib diisi.
- Kategori wajib dipilih.
- Minimal satu kelompok pangan harus dipilih.
- Metode memasak wajib dipilih.
- Harga harus berupa angka bulat yang lebih besar dari 0.
- Data yang tidak valid tidak boleh disimpan.

## 8. Cara Menjalankan Aplikasi

1. Buka project HealthyCanteen melalui Android Studio.
2. Tunggu proses Gradle Sync selesai.
3. Jalankan emulator Android atau hubungkan perangkat Android yang telah mengaktifkan USB debugging.
4. Klik tombol Run untuk menjalankan aplikasi.

## 9. Dokumentasi Pengujian

Dokumentasi pengujian dan bukti screenshot tersedia pada folder `docs`.

- [Test Cases](docs/test-cases.md)
- [Dokumentasi Bukti Pengujian](docs/README-BUKTI.md)

Folder screenshot berisi bukti pelaksanaan pengujian aplikasi.

## 10. Batasan Aplikasi pada UTS

- Data menu disimpan sementara selama aplikasi berjalan.
- Aplikasi belum menggunakan database permanen.
- Data yang disimpan belum ditujukan untuk penggunaan multi-pengguna.
- Aplikasi berfokus pada pencatatan menu dan ringkasan sederhana.

## 11. Rencana Pengembangan UAS

Pengembangan lanjutan dapat mencakup penyimpanan data secara permanen, pengelolaan data menu yang lebih lengkap, serta peningkatan fungsi aplikasi sesuai kebutuhan dan arahan dosen.