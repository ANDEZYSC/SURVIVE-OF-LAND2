# SURVIVAL LAND — LibGDX Android starter

Proyek awal game survival 3D pulau untuk Android, menggunakan Java + LibGDX (bukan Godot).

## Fitur prototype saat ini
- Scene 3D pulau, air laut, pepohonan, batu, dan karakter.
- Menu pilihan Survival Offline dan Multiplayer Online.
- Kontrol sentuh dasar untuk menggerakkan karakter.
- Layar Multiplayer menampilkan pilihan room publik/pribadi dan kapasitas 20 pemain.

## Build APK tanpa Termux
1. Upload seluruh isi ZIP ke repository GitHub.
2. Buka tab **Actions**.
3. Pilih workflow **Build SURVIVAL LAND APK**.
4. Tekan **Run workflow** (atau tunggu push selesai).
5. Buka hasil run dan unduh artifact `SURVIVAL-LAND-APK`.

## Catatan penting
Ini adalah starter prototype, bukan game lengkap. Multiplayer UI sudah disiapkan sebagai rancangan, tetapi room publik/pribadi 20 pemain belum terhubung ke server. Untuk online sungguhan dibutuhkan backend/server room, sinkronisasi pemain, autentikasi sederhana, dan penyimpanan dunia. Sistem crafting, inventori, hewan, combat, bangunan, dan save/load akan ditambahkan bertahap.
