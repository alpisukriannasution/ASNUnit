# Lisensi, Atribusi, dan Asal-usul Komponen

**ASN Unit** — ASN Suite · ASN Project · Alpi Sukrian Nasution

## Lisensi proyek

Saya mengembangkan ASN Unit sebagai *custom build* (karya turunan) dari [Unit Converter Ultimate](https://github.com/physphil/unitconverterultimate) oleh Phil Shadlyn (physphil), berlisensi **Apache License 2.0** (dikonfirmasi pada halaman F-Droid proyek asal). Seluruh repositori ini dilisensikan di bawah Apache-2.0 ([LICENSE](LICENSE), [NOTICE](NOTICE)).

Sesuai Apache-2.0 §4, proyek ini menyertakan salinan lisensi, mempertahankan pemberitahuan hak cipta proyek asal, menandai berkas yang dimodifikasi pada header-nya, dan menambahkan hak cipta sendiri untuk modifikasi dan komponen baru.

- © Phil Shadlyn dan kontributor Unit Converter Ultimate: bagian yang berasal dari proyek asal.
- © 2026 Alpi Sukrian Nasution, ASN Project: modifikasi dan komponen yang saya tambahkan.

Nama, logo, dan merek ASN Unit, ASN Project, dan ASN Suite adalah milik saya / ASN Project. Nama dan merek Unit Converter Ultimate milik pemiliknya dan tidak saya pakai untuk mempromosikan produk ini (Apache-2.0 §6).

## Asal-usul komponen proyek

Arsip proyek tidak memuat riwayat Git, sehingga asal tiap berkas tidak dapat dibuktikan darinya. Komponen yang jelas saya buat khusus untuk ASN Unit saya nyatakan sebagai karya saya. Komponen inti konversi yang asalnya tidak dapat saya verifikasi saya perlakukan sebagai bagian dari proyek asal, dengan catatan modifikasi.

| Komponen | Pernyataan |
|---|---|
| `data/Catalog.java`, `Category.java`, `Unit.java` | Bagian dari proyek asal; saya modifikasi |
| `data/NumberFormatter.java`, `test/.../CatalogTest.java` | Bagian dari proyek asal; saya modifikasi |
| `ui/*`, `util/AsnSnack.java`, `util/Prefs.java` | Karya saya |
| `res/layout*`, `drawable*`, `animator`, `anim`, `interpolator`, `color`, `values*` (kecuali tiga ikon Material), ikon peluncur | Karya saya |
| `asn_ic_check.xml`, `asn_ic_expand_more.xml`, `asn_ic_backspace.xml` | Google LLC, Material Design Icons (Apache-2.0) |
| `res/font/manrope_vf.ttf` | The Manrope Project Authors (OFL 1.1) |
| `res/font/manrope*.xml`, berkas Gradle, `.github/workflows/build.yml`, `.gitignore`, dokumentasi | Karya saya |
| `gradlew`, `gradlew.bat`, `gradle/wrapper/*` | Gradle, Inc. (Apache-2.0) |

Bila riwayat Git menunjukkan asal yang berbeda untuk suatu berkas, saya akan memperbarui tabel ini dan header berkas yang bersangkutan.

## Komponen yang terdistribusi di dalam APK

| Komponen | Versi | Pemilik hak cipta | Lisensi |
|---|---|---|---|
| AndroidX AppCompat dan pustaka AndroidX turunannya | 1.6.1 | The Android Open Source Project | Apache-2.0 |
| Kotlin Standard Library (transitif) | ditentukan Gradle | JetBrains s.r.o. dan kontributor Kotlin | Apache-2.0 |
| JetBrains Annotations (transitif) | ditentukan Gradle | JetBrains s.r.o. | Apache-2.0 |
| Guava ListenableFuture (transitif) | ditentukan Gradle | Google LLC dan kontributor Guava | Apache-2.0 |
| Font Manrope (variabel) | 4.505 | The Manrope Project Authors | SIL OFL 1.1 |
| Ikon *check*, *expand_more*, *backspace* | — | Google LLC (Material Design Icons) | Apache-2.0 |

Daftar pustaka transitif bersumber dari metadata AppCompat 1.6.1; versi pastinya ditentukan Gradle saat build (`./gradlew :app:dependencies --configuration releaseRuntimeClasspath`).

**Kewajiban Apache-2.0.** Sertakan salinan lisensi (tersedia di [LICENSE](LICENSE)), pertahankan pemberitahuan hak cipta, dan tandai perubahan pada berkas yang dimodifikasi. Bila suatu artefak membawa berkas `NOTICE`, isinya harus ikut disertakan; saya belum memeriksa keberadaan `NOTICE` pada artefak di atas.

**Kewajiban OFL 1.1 (Manrope).** Hak cipta dan teks lisensi harus menyertai setiap salinan font; font tidak boleh dijual tersendiri dan tetap berlisensi OFL. Berkas `manrope_vf.ttf` tampak telah dimodifikasi dari distribusi aslinya (sumbu bobot 400–700, 385 glyph); modifikasi demikian diizinkan OFL. Metadata font tidak mencantumkan *Reserved Font Name*. Hak cipta sebagaimana tertanam pada berkas:

> Copyright 2019 The Manrope Project Authors (https://github.com/googlefonts/manrope)

**Ikon Material.** Ketiga ikon memiliki geometri identik dengan Material Icons milik Google (Apache-2.0); atribusi dicantumkan secara konservatif.

## Komponen pengembangan (tidak terdistribusi di APK)

| Komponen | Versi | Pemilik hak cipta | Lisensi |
|---|---|---|---|
| Android Gradle Plugin | 8.2.2 | Google LLC | Apache-2.0 |
| Gradle dan Gradle Wrapper | 8.5 | Gradle, Inc. | Apache-2.0 |
| JUnit (uji unit) | 4.13.2 | JUnit contributors | EPL-1.0 |
| Hamcrest Core (dependency JUnit) | 1.3 | Hamcrest contributors | BSD-3-Clause |
| `actions/checkout`, `setup-java`, `upload-artifact` | v4 | GitHub, Inc. | MIT |

Saya hanya memakai komponen ini saat build dan pengujian sehingga tidak menimbulkan kewajiban atribusi pada APK. `gradle-wrapper.jar` ikut tersimpan di repositori dan tetap berlisensi Apache-2.0.

## Teks lisensi

Teks **Apache License 2.0** ada di berkas [LICENSE](LICENSE).

### SIL Open Font License 1.1

Copyright 2019 The Manrope Project Authors (https://github.com/googlefonts/manrope)

```text
SIL OPEN FONT LICENSE Version 1.1 - 26 February 2007

PREAMBLE The goals of the Open Font License (OFL) are to stimulate
worldwide development of collaborative font projects, to support the font
creation efforts of academic and linguistic communities, and to provide
a free and open framework in which fonts may be shared and improved in
partnership with others.

The OFL allows the licensed fonts to be used, studied, modified and
redistributed freely as long as they are not sold by themselves.
The fonts, including any derivative works, can be bundled, embedded,
redistributed and/or sold with any software provided that any reserved
names are not used by derivative works.  The fonts and derivatives,
however, cannot be released under any other type of license.  The
requirement for fonts to remain under this license does not apply to
any document created using the fonts or their derivatives.

DEFINITIONS
"Font Software" refers to the set of files released by the Copyright
Holder(s) under this license and clearly marked as such.
This may include source files, build scripts and documentation.

"Reserved Font Name" refers to any names specified as such after the
copyright statement(s).

"Original Version" refers to the collection of Font Software components
as distributed by the Copyright Holder(s).

"Modified Version" refers to any derivative made by adding to, deleting,
or substituting — in part or in whole — any of the components of the Original Version, by changing formats or
by porting the Font Software to a new environment.

"Author" refers to any designer, engineer, programmer, technical writer
or other person who contributed to the Font Software.

PERMISSION & CONDITIONS

Permission is hereby granted, free of charge, to any person obtaining a
copy of the Font Software, to use, study, copy, merge, embed, modify,
redistribute, and sell modified and unmodified copies of the Font
Software, subject to the following conditions:

1) Neither the Font Software nor any of its individual components,in
   Original or Modified Versions, may be sold by itself.

2) Original or Modified Versions of the Font Software may be bundled,
   redistributed and/or sold with any software, provided that each copy
   contains the above copyright notice and this license. These can be
   included either as stand-alone text files, human-readable headers or
   in the appropriate machine-readable metadata fields within text or
   binary files as long as those fields can be easily viewed by the user.

3) No Modified Version of the Font Software may use the Reserved Font
   Name(s) unless explicit written permission is granted by the
   corresponding Copyright Holder. This restriction only applies to the
   primary font name as presented to the users.

4) The name(s) of the Copyright Holder(s) or the Author(s) of the Font
   Software shall not be used to promote, endorse or advertise any
   Modified Version, except to acknowledge the contribution(s) of the
   Copyright Holder(s) and the Author(s) or with their explicit written
   permission.

5) The Font Software, modified or unmodified, in part or in whole, must
   be distributed entirely under this license, and must not be distributed
   under any other license. The requirement for fonts to remain under
   this license does not apply to any document created using the Font
   Software.

TERMINATION
This license becomes null and void if any of the above conditions are not met.

DISCLAIMER
THE FONT SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO ANY WARRANTIES OF
MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT
OF COPYRIGHT, PATENT, TRADEMARK, OR OTHER RIGHT.  IN NO EVENT SHALL THE
COPYRIGHT HOLDER BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY,
INCLUDING ANY GENERAL, SPECIAL, INDIRECT, INCIDENTAL, OR CONSEQUENTIAL
DAMAGES, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
FROM, OUT OF THE USE OR INABILITY TO USE THE FONT SOFTWARE OR FROM OTHER
DEALINGS IN THE FONT SOFTWARE.

```
