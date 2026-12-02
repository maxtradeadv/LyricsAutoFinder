# Lyrics Auto Finder — Android 8.1+

Aplikasi ini mendeteksi lagu yang sedang diputar melalui Android MediaSession, lalu mencari lirik secara online di LRCLIB. Tidak ada fitur membuka file lirik lokal.

## Menjalankan
1. Extract ZIP dan buka folder `LyricsAutoFinder` melalui Android Studio.
2. Gunakan JDK 17 untuk Gradle Sync.
3. Jalankan pada Android 8.1/API 27 atau lebih baru.
4. Di aplikasi tekan **AKTIFKAN NOTIFICATION ACCESS**, lalu aktifkan Lyrics Auto Finder pada pengaturan Android.
5. Putar musik dari aplikasi player yang mempublikasikan metadata media. Jika memakai speaker/head unit Bluetooth, metadata AVRCP dapat diteruskan player ke MediaSession.

## Membuat APK
Android Studio → Build → Build Bundle(s) / APK(s) → Build APK(s). APK debug ada di `app/build/outputs/apk/debug/app-debug.apk`.

## Catatan teknis
- A2DP adalah transport audio Bluetooth; metadata judul/artis umumnya disalurkan melalui AVRCP dan/atau sesi media aplikasi pemutar. Aplikasi membaca MediaSession Android, bukan menganalisis audio mentah.
- Aplikasi mencari LRCLIB `/api/get`, lalu fallback ke `/api/search`. Lirik LRC bertimestamp diprioritaskan; lirik biasa ditampilkan bila timestamp tidak tersedia.
- Tidak semua player mempublikasikan metadata, dan katalog lirik tidak mencakup semua lagu.
- Source project prototype; belum diuji build pada perangkat Android 8.1 fisik di sesi ini.
