# Test Cases — HealthyCanteen

## 1. Tujuan Pengujian

Pengujian dilakukan untuk memastikan fitur utama aplikasi HealthyCanteen berjalan sesuai kebutuhan, meliputi kondisi awal aplikasi, input menu, validasi data, penyimpanan menu, ringkasan, dan fungsi Reset.

## 2. Tabel Hasil Pengujian

| No. | Skenario Pengujian | Langkah Pengujian | Hasil yang Diharapkan | Hasil Aktual | Status | Bukti |
|---|---|---|---|---|---|---|
| 1 | Kondisi awal aplikasi | Buka aplikasi HealthyCanteen. | Aplikasi terbuka dan menampilkan form serta daftar menu dalam kondisi kosong. | Aplikasi menampilkan form penambahan menu, jumlah menu 0, ringkasan kelompok pangan 0/3, dan pesan bahwa belum ada menu. | Berhasil | [Screenshot 1](screenshots/bukti-01-kasus-1-kondisi-awal.jpg) |
| 2 | Input menu valid | Isi form dengan nama Nasi ayam geprek, kategori Makanan utama, kelompok pangan Karbohidrat dan Protein, metode memasak Goreng, serta harga 15000. Kemudian tekan Simpan Menu. | Menu berhasil disimpan dan ditampilkan dalam daftar. | Screenshot memperlihatkan form yang telah diisi dan hasil penyimpanan berupa menu Nasi ayam geprek dengan harga Rp15.000. Ringkasan menunjukkan 1 menu dan 2/3 kelompok pangan. | Berhasil | [Screenshot 2](screenshots/bukti-02-kasus-2-form-menu-valid.jpg), [Screenshot 3](screenshots/bukti-03-kasus-2-menu-berhasil-disimpan.jpg) |
| 3 | Kolom wajib tidak diisi | Kosongkan kolom wajib, lalu tekan Simpan Menu. | Sistem menolak penyimpanan dan menampilkan pesan validasi. | Pesan validasi berwarna merah ditampilkan pada kolom wajib yang belum diisi atau dipilih. | Berhasil | [Screenshot 4](screenshots/bukti-04-kasus-3-validasi-kolom-wajib.jpg) |
| 4 | Format harga tidak valid | Masukkan teks `Rp2000` pada kolom harga, lalu tekan Simpan Menu. | Sistem menolak format harga yang tidak sesuai. | Sistem menampilkan pesan bahwa harga harus berupa angka bulat. | Berhasil | [Screenshot 5](screenshots/bukti-05-kasus-4-format-harga-tidak-valid.jpg) |
| 5 | Harga negatif | Masukkan harga `-2000`, lalu tekan Simpan Menu. | Sistem menolak harga yang tidak lebih besar dari nol. | Sistem menampilkan pesan bahwa harga harus lebih dari 0. | Berhasil | [Screenshot 6](screenshots/bukti-06-kasus-5-harga-tidak-valid.jpg) |
| 6 | Menambahkan beberapa menu | Tambahkan beberapa menu dengan data valid, kemudian periksa daftar menu. | Menu yang berhasil disimpan ditampilkan dalam daftar dan jumlah menu diperbarui. | Screenshot menampilkan beberapa menu pada daftar dan ringkasan menunjukkan 4 menu. | Berhasil | [Screenshot 7](screenshots/bukti-07-kasus-6-dan-7-beberapa-menu-ringkasan.jpg) |
| 7 | Ketepatan ringkasan | Periksa ringkasan jumlah menu dan kelompok pangan setelah beberapa menu ditambahkan. | Ringkasan diperbarui sesuai data yang tersimpan. | Screenshot menunjukkan 4 menu dan ringkasan kelompok pangan 3/3. | Berhasil | [Screenshot 7](screenshots/bukti-07-kasus-6-dan-7-beberapa-menu-ringkasan.jpg) |
| 8 | Fungsi Reset | Isi form dengan data menu, kemudian tekan Reset. Periksa kondisi form dan daftar menu setelahnya. | Form kembali ke kondisi awal dan menu yang telah tersimpan tetap ada. | Screenshot sebelum dan sesudah Reset memperlihatkan form kembali kosong, sementara menu nasi pecel dengan harga Rp12.000 tetap tampil pada daftar. | Berhasil | [Screenshot 8](screenshots/bukti-08-kasus-8-sebelum-reset.jpg), [Screenshot 9](screenshots/bukti-09-kasus-8-sesudah-reset.jpg) |

## 3. Catatan Pengujian

1. Pengujian dilakukan secara manual pada aplikasi HealthyCanteen.
2. Aplikasi dikembangkan menggunakan Kotlin dan Jetpack Compose.
3. Data menu disimpan dalam daftar sementara selama aplikasi berjalan.
4. Satu kasus pengujian dapat menggunakan lebih dari satu screenshot.
5. Screenshot yang sama dapat digunakan untuk lebih dari satu kasus jika mendukung hasil pengujian tersebut.

## 4. Kesimpulan

Pengujian mencakup delapan skenario utama aplikasi HealthyCanteen. Bukti screenshot digunakan untuk mendokumentasikan kondisi awal, penyimpanan menu, validasi input, tampilan beberapa menu, pembaruan ringkasan, dan fungsi Reset. Hasil pengujian menunjukkan bahwa fungsi-fungsi tersebut berjalan sesuai hasil yang diharapkan berdasarkan bukti yang didokumentasikan.