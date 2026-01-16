**DevKey Vault**

DevKey Vault adalah aplikasi mobile Android sederhana untuk menyimpan dan mengelola kunci/data API secara lokal pada perangkat. Proyek ini ditulis dalam Java dan menggunakan arsitektur ringan dengan penyimpanan lokal melalui helper database yang ada di `app/src/main/java/com/abdanio/devkeyvault/database/DatabaseHelper.java`.

**Preview**
- Tampilan utama aplikasi (ganti file di `docs/preview-main.png`):

![Tampilan Utama](preview.jpeg)

**Fitur**
- **Simpan Kunci:** Menyimpan informasi API/key lokal.
- **Daftar & Cari:** Menampilkan daftar item dengan dukungan pencarian.
- **Adapter API:** Logika presentasi daftar ada di `app/src/main/java/com/abdanio/devkeyvault/adapter/ApiAdapter.java`.
- **Penyimpanan Lokal:** Database helper di `app/src/main/java/com/abdanio/devkeyvault/database/DatabaseHelper.java`.

**Teknologi**
- **Bahasa:** Java
- **Build:** Gradle
- **Minimum:** Android SDK (sesuaikan di `app/build.gradle`)

**Struktur Proyek (singkat)**
- **Aplikasi:** [app](app)
- **Activity Utama:** [app/src/main/java/com/abdanio/devkeyvault/MainActivity.java](app/src/main/java/com/abdanio/devkeyvault/MainActivity.java)
- **Model:** [app/src/main/java/com/abdanio/devkeyvault/model/ModelApi.java](app/src/main/java/com/abdanio/devkeyvault/model/ModelApi.java)

**Persiapan & Menjalankan**

Prasyarat: JDK 11+, Android SDK, Android Studio (atau menggunakan Gradle wrapper).

Build dan instal pada perangkat/emulator yang terhubung:

```bash
./gradlew clean assembleDebug
./gradlew installDebug
```

Atau buka proyek dengan Android Studio dan tekan Run.

Jika Anda mengalami error SDK/NDK, pastikan `ANDROID_HOME`/`ANDROID_SDK_ROOT` telah dikonfigurasi.

**Menyertakan Preview**
- Untuk menampilkan preview di README, tambahkan screenshot ke folder `docs/` dengan nama `preview-main.png` dan `preview-list.png`.
- Contoh langkah cepat untuk mengambil screenshot melalui emulator: buka aplikasi pada emulator → tekan `More` → `Screenshot`, lalu simpan ke `docs/`.

**Kontribusi**
- Fork repo → buat branch feature → buka PR. Jelaskan perubahan dan sertakan screenshot bila mengubah UI.

**Lisensi**
- Lisensi default: sesuaikan dengan kebutuhan (mis. MIT). Jika ingin, saya bisa menambahkan file `LICENSE`.

---

Jika Anda mau, saya bisa: menambahkan screenshot placeholder (file PNG), menulis instruksi testing, atau menambahkan `LICENSE`.
