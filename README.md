<div align="center">

<img src="docs/icon.png" width="128" alt="Ikon ASN Unit">

# ASN Unit

Konversi satuan yang ringan, luring, dan berbahasa Indonesia. Bagian dari **ASN Suite**.

![Platform](https://img.shields.io/badge/Platform-Android-27272A)
![Bahasa](https://img.shields.io/badge/Bahasa-Java-27272A)
![Min SDK](https://img.shields.io/badge/Min_SDK-API_26%2B-27272A)
![Versi](https://img.shields.io/badge/Versi-1.3.1_Final-27272A)
[![Lisensi](https://img.shields.io/badge/Lisensi-Apache--2.0-27272A)](LICENSE)

</div>

## Tentang Aplikasi

ASN Unit mengonversi satuan sehari-hari dengan cepat tanpa iklan, izin aplikasi, maupun koneksi internet. Aplikasi ini ditujukan bagi pelajar, pekerja, dan siapa pun yang membutuhkan konverter sederhana.

ASN Unit merupakan *custom build* dari [Unit Converter Ultimate](https://github.com/physphil/unitconverterultimate) oleh Phil Shadlyn.

## Fitur Utama

- 📐 **9 kategori, 85 satuan**: Panjang, massa, suhu, luas, volume, kecepatan, waktu, tekanan, dan daya.
- 🔁 **Konversi dua arah**: Ketik di kolom masukan atau hasil.
- 🔢 **Keypad internal**: Keyboard sistem tidak muncul; nilai negatif tersedia untuk suhu.
- ✨ **Format angka otomatis**: Pemisah ribuan titik, koma desimal, maksimum 15 digit, hingga 4 desimal, dan notasi ilmiah untuk nilai ekstrem.
- 💾 **Ingat pilihan**: Satuan per kategori dan keadaan terakhir dipulihkan.
- 📋 **Salin cepat**: Tekan lama kolom untuk menyalin, tekan lama tombol hapus untuk mengosongkan.
- 🌑 **Tema gelap**: Satu tampilan gelap dengan palet netral.
- 🎞️ **Gerakan lembut**: *Masked reveal* saat aplikasi dibuka dan transisi pudar ringan; mengikuti pengaturan animasi perangkat.
- 📱 **Responsif**: Potret, lanskap, dan tablet.

## Tech Stack & Arsitektur

| Bagian | Teknologi |
|---|---|
| Bahasa | Java 8 |
| UI | XML View, AndroidX AppCompat 1.6.1 (tema gelap), font Poppins (teks) dan JetBrains Mono (angka) |
| Arsitektur | Satu *activity* dengan lapisan data terpisah |
| Penyimpanan | SharedPreferences |
| Pengujian | JUnit 4.13.2 |
| Build | Android Gradle Plugin 8.2.2, Gradle 8.5 |
| SDK | Min 26 · Target 34 · Compile 34 |

```
ConverterActivity ──► Catalog ──► Category ──► Unit    data dan rumus konversi
        ├──► KeyInput                                  aturan keypad
        ├──► NumberFormatter                           pembulatan dan format hasil
        ├──► Prefs                                     penyimpanan pilihan
        └──► Motion · AsnSnack                         animasi dan notifikasi
```

Konversi selalu `asal → dasar → tujuan`, sehingga satuan baru cukup ditambahkan di `Catalog`.

## Memulai

**Prasyarat**

- Android Studio Hedgehog (2023.1.1) atau lebih baru
- JDK 17
- Android SDK Platform 34

**Langkah**

1. Clone atau unduh repositori, lalu buka di Android Studio.
2. Pastikan lokasi SDK tersedia lewat `ANDROID_HOME` atau `local.properties` (`sdk.dir=...`). Tidak diperlukan API key.
3. Jalankan dari Android Studio, atau lewat terminal:

```bash
./gradlew clean assembleDebug     # app/build/outputs/apk/debug/app-debug.apk
./gradlew testDebugUnitTest       # uji unit
```

Varian *release* mengaktifkan R8 dan penyusutan resource, tanpa konfigurasi tanda tangan. Tanda tangan *debug* dapat berbeda antarmesin, jadi copot versi terpasang bila Android menolak pemasangan.

Workflow `Build Debug APK` menjalankan uji unit dan mengunggah artifact `asn-unit-debug`.

## Struktur Proyek

<details>
<summary>Lihat Struktur Proyek</summary>

```
.github/workflows/build.yml        build dan uji otomatis
app/src/main/java/com/asnproject/asnunit/
├── data/                          katalog satuan, keypad, format angka
├── ui/                            activity dan komponen tampilan
└── util/                          preferensi, gerak, notifikasi
app/src/main/res/                  layout, drawable, font, ikon, tema
app/src/test/                      uji unit
docs/icon.png                      ikon untuk README
```

</details>

<details>
<summary>Lihat Catatan Konversi</summary>

- Faktor memakai definisi eksak (inci = 0,0254 m; pon = 0,45359237 kg; mil = 1609,344 m).
- Tahun = 365 hari; bulan = 1/12 tahun.
- Kalori termokimia (4,184 J); BTU International Table (1055,05585262 J).
- Barel AS = 31,5 galon AS; barel Inggris = 36 galon Inggris.
- Gas mark: 1/4 = 225 °F, 1/2 = 250 °F, 1 = 275 °F, lalu naik 25 °F per tingkat; di bawah 1/4 diekstrapolasi (0 = 200 °F).

</details>

## Lisensi

[Apache License 2.0](LICENSE) · © Phil Shadlyn dan kontributor · © 2026 Alpi Sukrian Nasution, ASN Project. Rincian di [NOTICE](NOTICE) dan [LICENSES.md](LICENSES.md).
