# Tugas LKP Pemrograman Base Platform — JavaFX (LKP 5A, 5B, 5C Bonus)

Kumpulan tugas Pertemuan 9 & 10 (Event-Driven Programming & JavaFX), lengkap dengan
project Maven siap jalankan, tangkapan layar hasil pengujian, dan laporan praktikum.

## Isi Paket

```
tugas-javafx/
├── lpk-5a-javafx/          LKP 5A - Aplikasi JavaFX "Halo, JavaFX!" (form sapaan + validasi)
├── lpk-5b-kalkulator/      LKP 5B - Kalkulator 4 operasi + C, %, backspace, bagi-nol
├── lpk-5c-luas/            LKP 5C (Bonus) - Hitung luas segitiga & persegi
├── screenshots/            7 tangkapan layar hasil pengujian tiap skenario
├── laporan/                Laporan LKP 5A, 5B, 5C (docx + pdf)
└── README.md
```

## Cara Menjalankan (per project)

Prasyarat: JDK 21 dan Maven terpasang (atau gunakan IntelliJ IDEA yang sudah membawa Maven).

```bash
cd lpk-5a-javafx
mvn clean javafx:run        # aplikasi "Halo JavaFX" muncul
```

Lakukan hal yang sama untuk `lpk-5b-kalkulator` dan `lpk-5c-luas`.

Buka di IntelliJ IDEA: File → Open → pilih folder project (pom.xml otomatis dikenali),
lalu jalankan melalui panel Maven (`Plugins > javafx > javafx:run`).

## Skenario Uji yang Sudah Diverifikasi

| Project | Skenario | Hasil |
|---|---|---|
| lpk-5a-javafx | Input kosong + klik Sapa | "Nama tidak boleh kosong!" (merah) |
| lpk-5a-javafx | Input "Budi" + klik Sapa | "Halo, Budi! Selamat datang di JavaFX." (biru) |
| lpk-5b-kalkulator | 1 2 x 8 = | 96 |
| lpk-5b-kalkulator | 9 / 0 = | Error: bagi nol |
| lpk-5c-luas | Segitiga alas 10, tinggi 6 | Luas segitiga = 30.00 m2 |
| lpk-5c-luas | Input kosong | Pesan validasi merah |
| lpk-5c-luas | Persegi sisi 8 | Luas persegi = 64.00 m2 |

## Laporan Praktikum

Berkas di `laporan/`:
- `LKP_5A_Laporan.docx` — Laporan LKP 5A
- `LKP_5B_Laporan.docx` — Laporan LKP 5B
- `LKP_5C_Laporan_Bonus.docx` — Laporan LKP 5C (Bonus)
- versi PDF untuk masing-masing laporan

Sebelum dikumpulkan, ganti placeholder `【Nama Mahasiswa】`, `【NIM】`, `【Kelas】`, dan
`【Tanggal praktikum】` pada halaman identitas di tiap laporan (Find & Replace di Word).

## Commit Git (sesuai Langkah 5 modul)

```bash
git add lpk-5a/ lpk-5b/ lpk-5c/
git commit -m "LKP 5A: Aplikasi JavaFX form sapaan"
git commit -m "LKP 5B: Aplikasi kalkulator multiple event handler"
git commit -m "LKP 5C: Bonus aplikasi hitung luas"
git push
```
