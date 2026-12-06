# Panduan Pemindaian Proyek Android (Hasil Dekompilasi APK)

Gunakan instruksi ini untuk memindai seluruh isi folder proyek Android hasil dekompilasi secara menyeluruh terlebih dahulu. Output harus bersifat faktual berdasarkan file yang benar-benar ditemukan, lalu sajikan dalam format terstruktur (JSON / Markdown) agar dapat difilter secara manual.

## 1. Target File yang Harus Diperiksa
- `app/src/main/AndroidManifest.xml`
- `app/build.gradle` & `build.gradle`
- `app/src/main/assets/` (misalnya `config.json`, file `.js`, `.html`, dll.)
- `app/src/main/res/values/strings.xml` (dan file XML konfigurasi lain)
- `app/src/main/java/` (utamakan package aplikasi utama, bukan hanya library `androidx`/`kotlin`)

## 2. Informasi yang Harus Diekstrak
1. **Identitas Aplikasi**
   - Nama aplikasi (`app_name`), `package` / `applicationId`, `versionName`, `versionCode`
   - `minSdkVersion`, `targetSdkVersion`, `compileSdkVersion`
   - Deep link (`<data android:scheme=... android:host=... />`)
2. **Endpoint & Jaringan**
   - Base URL, daftar domain di `assets/` atau konstanta Java/Kotlin
   - Endpoint API (`/api/...`, anotasi Retrofit `@GET`/`@POST`/dll., `HttpURLConnection`, `OkHttp`)
   - Parameter query/header yang dikirim aplikasi
3. **Layanan Pihak Ketiga & Konfigurasi SDK**
   - **Firebase**: `project_id`, `google_app_id`, `gcm_defaultSenderId`, `google_api_key`, `google_storage_bucket`, `firebase_database_url`
   - **Analytics / Attribution** (mis. Adjust, AppsFlyer, Branch): App Token, event token, environment
   - **Push Notification** (mis. EngageLab/MTPush, OneSignal, JPush): AppKey, channel
   - **Cloud / Storage Lain** (AWS S3, Aliyun OSS, dll.)
4. **Cek Kebocoran / File Sensitif**
   - Apakah ada file backend/server-side, `.env`, private key, IP internal (`127.0.0.1`, `192.168.x.x`, `10.x.x.x`), atau URL staging/dev/admin.

## 3. Aturan Output
- **Jangan menebak atau mengarang** data yang tidak terlihat di file.
- Cantumkan **nama file dan nomor baris** untuk setiap temuan penting.
- Sajikan hasil akhir dalam format **JSON** yang rapi agar mudah difilter secara manual.
