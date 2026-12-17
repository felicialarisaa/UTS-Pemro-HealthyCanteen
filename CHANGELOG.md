# CHANGELOG — HealthyCanteen

Dokumen ini berisi riwayat perubahan dan pengembangan aplikasi HealthyCanteen dari tahap UTS hingga UAS.

## [1.0.0] — UAS

### Added
- Implementasi Room Database untuk penyimpanan data secara permanen.
- Implementasi `CanteenMenuEntity` sebagai model data menu.
- Implementasi `CanteenMenuDao` untuk operasi database.
- Implementasi `CanteenDatabase` sebagai penghubung Entity dan DAO.
- Fitur Create untuk menambahkan menu.
- Fitur Read untuk menampilkan daftar dan detail menu.
- Fitur Update untuk mengubah data menu.
- Fitur Delete untuk menghapus data menu.
- Dashboard untuk menampilkan ringkasan data menu.
- Fitur pencarian menu.
- Fitur filter kategori.
- Validasi input pada formulir menu.

### Improved
- Penyempurnaan antarmuka menggunakan Jetpack Compose dan Material 3.
- Penyempurnaan navigasi antarhalaman menggunakan Navigation Compose.
- Penyempurnaan pengelolaan data menu.
- Penyempurnaan validasi input dan penanganan kesalahan.
- Penyempurnaan dokumentasi proyek.

### Build
- Pembuatan APK release untuk instalasi pada perangkat Android.
- Pengujian instalasi dan penggunaan aplikasi pada perangkat Android.

## [0.1.0] — UTS

### Added
- Implementasi awal aplikasi HealthyCanteen.
- Form input data menu kantin.
- Pemilihan kategori menu.
- Pemilihan kelompok pangan.
- Pemilihan metode memasak.
- Input harga dan catatan menu.
- Validasi data sebelum disimpan.
- Penampilan daftar menu.
- Ringkasan jumlah menu dan kelompok pangan.
- Fitur Reset pada formulir.

### Notes
- Data menu masih disimpan sementara selama aplikasi berjalan.
- Belum menggunakan database permanen.
- Menjadi dasar pengembangan aplikasi pada tahap UAS.