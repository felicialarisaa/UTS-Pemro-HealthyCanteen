# Healthy Canteen

## 1. Deskripsi Aplikasi

Healthy Canteen adalah aplikasi berbasis Android yang dikembangkan untuk membantu pencatatan, pengelolaan, dan penyajian informasi menu kantin beserta kelompok pangan penyusunnya. Aplikasi ini dikembangkan menggunakan Kotlin, Jetpack Compose, Material 3, Navigation Compose, dan Room Database.

Aplikasi merupakan pengembangan dari proyek UTS dengan penambahan penyimpanan data permanen serta pengelolaan data menu menggunakan fitur CRUD.

## 2. Tujuan Aplikasi

Aplikasi ini bertujuan menyediakan sarana untuk memasukkan, menyimpan, mengubah, menghapus, dan melihat informasi menu kantin serta menampilkan ringkasan data menu yang telah tersimpan.

## 3. Pengguna Aplikasi

Pengguna aplikasi adalah orang yang bertugas memasukkan dan mengelola informasi menu kantin melalui aplikasi Healthy Canteen.

## 4. Fitur Utama

- Menambahkan data menu kantin.
- Menampilkan daftar menu kantin.
- Melihat detail informasi menu.
- Mengubah data menu yang telah disimpan.
- Menghapus data menu dengan konfirmasi.
- Memilih kategori menu.
- Memilih kelompok pangan.
- Memilih metode memasak.
- Memasukkan harga dan catatan menu.
- Melakukan validasi input sebelum data disimpan.
- Mencari menu berdasarkan nama.
- Melakukan filter berdasarkan kategori.
- Menampilkan ringkasan jumlah menu dan informasi kategori serta kelompok pangan.
- Menyimpan data secara permanen menggunakan Room Database.

## 5. Teknologi yang Digunakan

- Bahasa pemrograman: Kotlin.
- Antarmuka: Jetpack Compose.
- Komponen desain: Material 3.
- Navigasi: Navigation Compose.
- Database lokal: Room Database.
- Arsitektur penyimpanan data: Entity, DAO, dan Database.

## 6. Model Data

Data menu disimpan menggunakan Entity `CanteenMenuEntity` dengan informasi sebagai berikut:

| Properti | Keterangan |
|---|---|
| ID | Identitas unik menu |
| Nama menu | Nama menu kantin |
| Kategori | Kategori menu |
| Sumber karbohidrat | Komponen pangan karbohidrat |
| Sumber protein | Komponen pangan protein |
| Sayur atau buah | Komponen sayur atau buah |
| Jenis pengolahan | Metode pengolahan menu |
| Harga | Harga menu |
| Catatan | Informasi tambahan |

Data dikelola melalui `CanteenMenuDao` dan disimpan menggunakan `CanteenDatabase`.

## 7. Validasi Input

Aplikasi melakukan validasi terhadap beberapa kondisi berikut:

- Nama menu wajib diisi.
- Kategori wajib dipilih.
- Komponen menu diisi sesuai ketentuan formulir.
- Metode pengolahan wajib dipilih.
- Harga harus berupa angka yang valid dan lebih besar dari 0.
- Data yang tidak valid tidak boleh disimpan.
- Kesalahan input ditampilkan tanpa menyebabkan aplikasi berhenti.

## 8. Cara Menjalankan Aplikasi

1. Clone repository Healthy Canteen dari GitHub.
2. Buka project menggunakan Android Studio.
3. Tunggu proses Gradle Sync selesai.
4. Jalankan emulator Android atau hubungkan perangkat Android.
5. Klik tombol Run untuk menjalankan aplikasi.

## 9. Dokumentasi dan Pengujian

Dokumentasi pengujian dan bukti pelaksanaan pengujian tersedia pada folder `docs`.

Dokumentasi mencakup:
- Test cases dan hasil pengujian.
- Screenshot halaman aplikasi.
- Bukti implementasi Entity, DAO, dan Database.
- Bukti pelaksanaan fitur CRUD dan validasi.

## 10. Pengembangan dari UTS ke UAS

Pada versi UTS, aplikasi menggunakan penyimpanan data sementara selama aplikasi berjalan.

Pada versi UAS, aplikasi dikembangkan dengan beberapa peningkatan, yaitu:

- Implementasi Room Database untuk penyimpanan permanen.
- Implementasi operasi Create, Read, Update, dan Delete.
- Penambahan halaman daftar, detail, dan formulir pengelolaan menu.
- Penambahan fitur pencarian dan filter kategori.
- Pengembangan dashboard untuk menampilkan ringkasan data.
- Penyempurnaan validasi input dan navigasi aplikasi.

## 11. Batasan Aplikasi

- Data disimpan secara lokal pada perangkat menggunakan Room Database.
- Aplikasi berfokus pada pencatatan dan pengelolaan informasi menu kantin.
- Klasifikasi kelompok pangan bersifat edukatif dan bukan klaim kandungan gizi atau penilaian klinis.
- Aplikasi tidak dimaksudkan sebagai alat diagnosis maupun rekomendasi medis.

## 12. Dokumentasi Tambahan

- [CONTRIBUTIONS.md](CONTRIBUTIONS.md) — kontribusi anggota kelompok.
- [AI_USAGE.md](AI_USAGE.md) — dokumentasi penggunaan AI.
- [CHANGELOG.md](CHANGELOG.md) — riwayat perubahan aplikasi.