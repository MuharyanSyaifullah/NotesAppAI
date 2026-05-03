# NotesAppAI ✨

#### Nama : Muharyan Syaifullah
#### NIM  : 123140045
#### Kelas: PAM RB

## Deskripsi
**NotesAppAI** adalah aplikasi pencatat cerdas berbasis **Kotlin Multiplatform (KMP)** dan **Compose Multiplatform** yang terintegrasi dengan **Gemini AI**. Aplikasi ini dirancang untuk mempermudah pengguna dalam mencatat ide, tugas, atau informasi penting, serta memberikan fitur perangkuman otomatis berbasis kecerdasan buatan.

Aplikasi ini mendukung penyimpanan lokal menggunakan **Room Database**, memastikan data tetap aman bahkan tanpa koneksi internet, sementara fitur AI Summary membantu pengguna mendapatkan intisari dari catatan panjang secara instan.

## Fitur Utama
- **Manajemen Catatan**: Tambah, lihat, dan hapus catatan dengan antarmuka yang bersih.
- **AI Summarization**: Integrasi dengan **Gemini 1.5 Flash** untuk merangkum catatan panjang menjadi ringkasan singkat (2-3 kalimat) dalam Bahasa Indonesia.
- **Bottom Navigation**: Navigasi intuitif dengan 3 halaman utama:
    - 📝 **Notes**: Halaman utama untuk mengelola semua catatan.
    - ❤️ **Favorites**: Halaman khusus untuk catatan favorit (dalam pengembangan).
    - 👤 **Profile**: Informasi pengembang dan pengaturan aplikasi.
- **Settings & Customization** (Terletak di halaman Profile):
    - 🌗 **Dark Mode Support**: Mendukung Mode Terang (Light), Gelap (Dark), dan mengikuti Sistem.
    - 🔃 **Flexible Sorting**: Urutkan catatan berdasarkan Terbaru, Terlama, atau berdasarkan Judul (A-Z & Z-A).
- **Offline First**: Menggunakan **Room** untuk penyimpanan data lokal yang persisten.

## Teknologi yang Digunakan
- **Kotlin Multiplatform (KMP)**: Berbagi logika bisnis di platform Android dan iOS.
- **Compose Multiplatform**: UI yang konsisten dan modern di berbagai platform.
- **Gemini AI API**: Mesin perangkum teks cerdas.
- **Room Database**: Penyimpanan data lokal yang efisien.
- **Ktor**: Networking untuk komunikasi dengan Gemini API.
- **Kotlinx DateTime**: Manajemen waktu dan tanggal untuk fitur pengurutan.

## AI Integration & Prompt Engineering
Aplikasi menggunakan prompt yang dioptimalkan untuk menghasilkan ringkasan yang akurat:
- **Prompt**: "Ringkas catatan berikut dalam 2–3 kalimat, gunakan Bahasa Indonesia yang singkat dan jelas, fokus pada poin utama."
- **Fallback**: Jika terjadi limitasi kuota atau gangguan API, aplikasi menyediakan mekanisme error handling yang informatif kepada pengguna.

## Cara Menjalankan
1. Pastikan file `local.properties` di root project sudah berisi API Key Gemini:
   ```properties
   GEMINI_API_KEY=YOUR_API_KEY_HERE
   ```
2. Buka project di Android Studio.
3. Lakukan **Gradle Sync**.
4. Jalankan pada emulator Android atau perangkat iOS.

## Screenshot
*(Tambahkan screenshot aplikasi di sini)*
