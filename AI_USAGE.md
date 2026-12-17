# AI_USAGE.md — HealthyCanteen

## 1. Riwayat Penggunaan AI

Dokumen ini mencatat penggunaan AI sebagai alat bantu selama pengembangan aplikasi HealthyCanteen pada tahap UTS dan UAS.

| Tanggal          | Alat AI | Prompt | Bagian Digunakan | Modifikasi |
|------------------|---|---|---|---|
| 28 Oktober 2026  | ChatGPT (GPT-6) | Membantu memahami instruksi UTS, wireframe, dan menentukan fitur yang diperlukan untuk aplikasi HealthyCanteen. | Analisis kebutuhan dan perencanaan fitur aplikasi. | Kebutuhan disesuaikan dengan instruksi UTS. Fitur yang diprioritaskan meliputi form menu, validasi, daftar menu, ringkasan, dan Reset. |
| 28 Oktober 2026  | ChatGPT (GPT-6) | Membantu mengembangkan dan menghubungkan form input menu dengan layar utama menggunakan Kotlin dan Jetpack Compose. | `MenuForm.kt`, `HealthyCanteenScreen.kt`, dan `MenuData.kt`. | Kode diperiksa dan disesuaikan dengan struktur project serta kebutuhan aplikasi. |
| 28 Oktober 2026  | ChatGPT (GPT-6) | Membantu memperbaiki validasi kolom wajib dan input harga yang tidak valid. | Validasi pada `MenuForm.kt`. | Validasi dicoba melalui pengujian manual. |
| 29 Oktober 2026  | ChatGPT (GPT-6) | Membantu memeriksa fungsi penambahan menu, ringkasan jumlah menu dan kelompok pangan, serta Reset. | Form menu, daftar menu, ringkasan, dan fungsi Reset. | Hasil implementasi diperiksa melalui aplikasi dan didokumentasikan dalam skenario pengujian. |
| 29 Oktober 2026  | ChatGPT (GPT-6) | Membantu menyusun dokumentasi README, test cases, dan pemetaan bukti screenshot sesuai instruksi UTS. | `README.md`, `docs/test-cases.md`, dan `docs/README-BUKTI.md`. | Dokumentasi disesuaikan dengan struktur project dan bukti yang tersedia. |
| 10 Desember 2026 | ChatGPT (GPT-6) | Membantu memahami tahapan pembuatan APK release melalui Android Studio. | Proses build dan penandatanganan APK. | Panduan diterapkan melalui Android Studio hingga APK berhasil diinstal dan dijalankan pada perangkat Android. |
| 15 Desember 2026 | ChatGPT (GPT-6) | Membantu memperbarui dokumentasi proyek dari UTS ke UAS. | `README.md`, `CONTRIBUTIONS.md`, dan `AI_USAGE.md`. | Isi dokumentasi disesuaikan dengan fitur dan implementasi aplikasi HealthyCanteen versi UAS. |

## 2. Tujuan Penggunaan AI

AI digunakan sebagai alat bantu dalam:
- Memahami instruksi dan kebutuhan proyek.
- Mempelajari konsep pemrograman Kotlin dan Jetpack Compose.
- Membantu proses debugging dan pemeriksaan implementasi.
- Memahami proses pembuatan APK.
- Membantu penyusunan dokumentasi proyek.
- Memberikan saran perbaikan struktur dan penjelasan aplikasi.

## 3. Pemeriksaan dan Modifikasi

Setiap saran atau hasil bantuan AI yang digunakan dalam proyek diperiksa dan disesuaikan dengan kebutuhan aplikasi. Implementasi diuji melalui Android Studio dan perangkat Android.

Anggota kelompok bertanggung jawab memahami kode, fungsi, serta alur kerja aplikasi yang dikembangkan.

## 4. Pernyataan

AI digunakan sebagai alat bantu pembelajaran dan pengembangan, bukan sebagai pengganti pemahaman dan tanggung jawab anggota kelompok terhadap proyek.

Seluruh penggunaan AI yang berdampak pada pengerjaan proyek dicatat dalam dokumen ini.