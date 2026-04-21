# 📚 EBook Reader - Immersive Reading Experience

EBook Reader adalah aplikasi pembaca buku digital berbasis Android yang dirancang untuk memberikan pengalaman membaca yang lebih mendalam (*immersive*). Aplikasi ini menggabungkan konten teks dengan fitur **Ambient Sound** yang memungkinkan pengguna mendengarkan suara latar belakang yang menenangkan sesuai dengan suasana buku yang sedang dibaca.

## ✨ Fitur Utama

*   **🎵 Ambient Sound Integration:** Dilengkapi dengan berbagai suara latar seperti Hutan, Hujan, Api Unggun, dan lainnya untuk meningkatkan fokus dan suasana saat membaca.
*   **📖 Smart Reading Progress:** Melacak progres membaca Anda secara otomatis per bab.
*   **📂 Genre Filtering:** Telusuri koleksi buku berdasarkan genre (Petualangan, Romansa, Misteri, dll).
*   **🌗 Dark Mode Support:** Mendukung tema gelap untuk kenyamanan membaca di malam hari.
*   **⚙️ Personalized Settings:** Pengaturan ukuran teks yang fleksibel dan opsi untuk menjaga layar tetap menyala (*keep screen on*).
*   **📊 Reading Statistics:** Pantau jumlah buku yang sedang dibaca, buku yang sudah selesai, dan total koleksi.
*   **👋 Dynamic Greeting:** Dashboard yang menyapa pengguna secara personal sesuai dengan waktu (Pagi/Siang/Sore/Malam).

## 🛠️ Tech Stack

*   **Language:** [Kotlin](https://kotlinlang.org/)
*   **Architecture:** MVVM (Model-View-ViewModel) Pattern
*   **UI Framework:** Material Design 3, ViewBinding
*   **Navigation:** Jetpack Navigation Component
*   **Background Processing:** Android Service (untuk Ambient Sound)
*   **Local Storage:** SharedPreferences (via AppPreferences)
*   **Build System:** Gradle Kotlin DSL (KTS)

## 📁 Struktur Proyek

```text
com.app.ebookreader/
├── data/
│   ├── model/         # Data classes (Book, Chapter, Genre, etc.)
│   └── repository/    # Local data source & Book logic
├── ui/
│   ├── library/       # Home & Library Fragments, Adapters
│   ├── reader/        # Reader Activity (Core Reading Engine)
│   ├── sounds/        # Sound Management & Foreground Service
│   └── settings/      # App Configuration
├── utils/             # Helpers & AppPreferences
└── MainActivity.kt    # Main entry point with Navigation UI
```

## 🚀 Cara Menjalankan

1.  Clone repository ini.
2.  Buka proyek menggunakan **Android Studio (Giraffe atau versi terbaru)**.
3.  Pastikan Gradle Sinkronisasi selesai.
4.  Jalankan aplikasi di Emulator atau Perangkat Fisik dengan minimal **Android 8.0 (API 26)**.

## 📸 Tampilan Aplikasi

| Beranda | Perpustakaan | Mode Pembaca | Panel Suara |
| :---: | :---: | :---: | :---: |
| Dashboard & Statistik | Filter Genre & Koleksi | Kontrol Teks & Navigasi | Seleksi Suara Ambien |

## 📝 Kontribusi

1. Fork repository ini.
2. Buat branch fitur baru (`git checkout -b fitur-keren`).
3. Commit perubahan Anda (`git commit -m 'Menambah fitur keren'`).
4. Push ke branch (`git push origin fitur-keren`).
5. Buat Pull Request.

## 📄 Lisensi

Distribusi di bawah Lisensi MIT. Lihat `LICENSE` untuk informasi lebih lanjut.

---