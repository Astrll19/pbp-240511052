# PENGEMBANGAN SIPEDES
## Sistem Informasi Manajemen Pemerintahan Desa

**Repository GitHub:**  
https://github.com/teguhdwyna14-lgtm/sipedes.git

## 1. Tujuan Pengembangan

Bertindaklah sebagai Senior Full-Stack Developer, System Analyst, UI/UX Designer, Database Architect, dan Software Engineer.

Saya memiliki proyek bernama **SIPEDES (Sistem Informasi Desa)** yang merupakan proyek kelompok mata kuliah Pemrograman Berbasis Platform (PBP).

Saya ingin mengembangkan SIPEDES dari website informasi desa menjadi sistem informasi manajemen pemerintahan desa yang lebih lengkap, profesional, dan terintegrasi.

Sistem harus dapat digunakan oleh perangkat desa sesuai jabatan dan tanggung jawab masing-masing, serta dapat diakses masyarakat melalui akun warga.

Pengembangan harus dilakukan dari proyek yang sudah ada, bukan membangun ulang dari nol.

## 2. Audit Proyek Sebelum Coding

Sebelum melakukan perubahan:

1. Periksa seluruh struktur repository dan source code.
2. Identifikasi teknologi, database, fitur, halaman, autentikasi, dan struktur tabel yang sudah tersedia.
3. Identifikasi fitur yang sudah berfungsi, belum selesai, dan masih berupa tampilan.
4. Periksa sistem surat yang sudah ada dan jelaskan alur kerjanya.
5. Buat daftar perubahan yang diperlukan.
6. Jangan menghapus fitur lama yang masih berfungsi.
7. Jangan mengganti framework atau database tanpa alasan teknis yang kuat.
8. Pertahankan desain dan identitas visual SIPEDES yang sudah ada.

Teknologi pada repository saat ini diduga menggunakan Python Flask dan SQLite. Verifikasi kembali sebelum melakukan pengembangan.

## 3. Sistem Role dan Hak Akses

Implementasikan **Role-Based Access Control (RBAC)**.

Buat pembagian akun sebagai berikut:

### A. Super Admin
- Mengelola seluruh akun.
- Mengatur role dan permission.
- Mengelola data master.
- Mengakses seluruh modul.
- Mengelola konfigurasi sistem.

### B. Kepala Desa
- Dashboard keseluruhan desa.
- Melihat laporan keuangan.
- Memantau bansos.
- Memantau pembangunan.
- Menyetujui dokumen atau pengajuan sesuai kewenangan.
- Melihat laporan aktivitas perangkat desa.

### C. Sekretaris Desa
- Mengelola administrasi surat.
- Mengelola surat masuk dan keluar.
- Mengelola arsip dokumen.
- Mengelola agenda desa.
- Mengelola administrasi umum.

### D. Kasi Pemerintahan
- Mengelola administrasi kependudukan sesuai kewenangan.
- Memverifikasi data warga.
- Mengelola data mutasi penduduk.
- Mengelola administrasi pemerintahan.

### E. Kasi Kesejahteraan
- Mengelola data calon penerima bansos.
- Memverifikasi penerima bantuan.
- Mengelola program kesejahteraan masyarakat.
- Memantau penyaluran bantuan.

### F. Kaur Keuangan
- Mengelola APBDes.
- Mengelola pendapatan dan belanja.
- Mengelola realisasi anggaran.
- Membuat laporan keuangan.
- Mengelola data transaksi dan pembukuan.

### G. Kaur Perencanaan
- Mengelola program kerja desa.
- Mengelola rencana pembangunan.
- Mengelola proyek dan progres pembangunan.
- Mengelola dokumentasi kegiatan.

### H. Operator Desa
- Menginput dan memperbarui data sesuai izin.
- Membantu pekerjaan administrasi.

### I. Warga
- Melihat profil dan informasi desa.
- Mengajukan surat.
- Melihat status pengajuan.
- Mengirim pengaduan.
- Melihat informasi bansos yang dipublikasikan.
- Mengunduh dokumen milik sendiri yang sudah diterbitkan.

Setiap role harus mempunyai dashboard dan menu yang berbeda sesuai hak akses.

**Penting:** Jangan hanya menyembunyikan menu di frontend. Validasi permission wajib dilakukan di backend pada setiap endpoint.

Sediakan pengaturan permission yang fleksibel oleh Super Admin.

## 4. Modul Administrasi Surat

Kembangkan modul surat menjadi sistem pelayanan administrasi desa.

### Jenis Surat

- Surat Keterangan Domisili.
- Surat Keterangan Usaha.
- Surat Keterangan Tidak Mampu (SKTM).
- Surat Pengantar SKCK.
- Surat Keterangan Kelahiran.
- Surat Keterangan Kematian.
- Surat Keterangan Pindah.
- Surat Pengantar Umum.
- Surat Keterangan Belum Menikah.
- Jenis surat tambahan yang dapat dikelola admin.

### Alur Pengajuan Surat

1. Warga login.
2. Warga memilih jenis surat.
3. Warga mengisi formulir.
4. Warga melampirkan dokumen persyaratan.
5. Pengajuan masuk ke dashboard petugas terkait.
6. Petugas memeriksa dan memverifikasi.
7. Jika perlu revisi, pengajuan dikembalikan kepada warga.
8. Jika disetujui, surat diteruskan untuk persetujuan pejabat berwenang.
9. Sistem menghasilkan dokumen PDF berdasarkan template.
10. Surat memiliki nomor surat otomatis.
11. Surat yang telah diterbitkan masuk ke arsip.
12. Warga dapat mengunduh surat yang sudah diterbitkan.

### Fitur Tambahan

- Nomor surat otomatis dengan format yang dapat dikonfigurasi.
- Template surat yang dapat dikelola.
- Kop surat resmi desa.
- QR Code untuk verifikasi keaslian dokumen.
- Status pengajuan.
- Riwayat perubahan status.
- Tanggal pengajuan dan penerbitan.
- Arsip surat masuk dan keluar.
- Filter berdasarkan jenis, nomor, tanggal, dan status.
- Cetak dan unduh PDF.

Penerbitan surat resmi dan tanda tangan harus mengikuti kewenangan pejabat desa. Jangan mengklaim tanda tangan elektronik resmi apabila belum terintegrasi dengan layanan yang sah.

## 5. Modul Anggaran dan Keuangan Desa

Buat modul pengelolaan keuangan desa.

### Fitur

- Pengelolaan APBDes berdasarkan tahun anggaran.
- Pendapatan desa.
- Belanja desa.
- Pembiayaan desa.
- Klasifikasi anggaran berdasarkan bidang dan kegiatan.
- Rencana anggaran.
- Realisasi anggaran.
- Riwayat transaksi.
- Pengelolaan bukti transaksi.
- Rekapitulasi anggaran.
- Laporan keuangan.
- Grafik anggaran dan realisasi.
- Ekspor PDF dan Excel.

### Dashboard Keuangan

Tampilkan:

- Total pendapatan.
- Total anggaran belanja.
- Total realisasi.
- Sisa anggaran.
- Persentase realisasi.
- Grafik perbandingan anggaran dan realisasi.
- Rincian penggunaan anggaran per bidang.

Pastikan perhitungan dilakukan secara otomatis berdasarkan transaksi dan data anggaran.

Sediakan audit log untuk perubahan nominal, penghapusan, dan persetujuan transaksi.

## 6. Modul Bantuan Sosial (Bansos)

Kembangkan modul bansos dengan fitur:

- Data calon penerima.
- Data penerima bantuan.
- Jenis program bantuan.
- Periode penyaluran.
- Persyaratan penerima.
- Verifikasi dan validasi data.
- Status kelayakan.
- Riwayat penerimaan bantuan.
- Bukti penyaluran.
- Rekapitulasi penerima.
- Pencarian berdasarkan NIK dan nama.
- Ekspor laporan.

Pastikan data bansos hanya dapat diakses oleh role yang memiliki izin. Informasi sensitif tidak boleh ditampilkan kepada publik.

## 7. Modul Tambahan Pemerintahan Desa

Tambahkan modul berikut agar sistem semakin lengkap.

### A. Data Kependudukan

- Data penduduk.
- Data KK.
- Hubungan anggota keluarga.
- Mutasi penduduk.
- Kelahiran dan kematian.
- Data berdasarkan RT/RW.
- Statistik penduduk.

### B. Pembangunan Desa

- Data proyek pembangunan.
- Nama kegiatan.
- Lokasi pembangunan.
- Anggaran.
- Sumber dana.
- Penanggung jawab.
- Target dan progres.
- Dokumentasi foto.
- Status kegiatan.

### C. Inventaris Aset Desa

- Data tanah dan bangunan.
- Kendaraan.
- Peralatan kantor.
- Kondisi aset.
- Tahun perolehan.
- Lokasi aset.
- Riwayat pemeliharaan.

### D. Administrasi Internal

- Data perangkat desa.
- Jabatan dan struktur organisasi.
- Agenda rapat.
- Kalender kegiatan.
- Surat masuk.
- Surat keluar.
- Arsip digital.
- Buku tamu.

### E. Pengaduan Masyarakat

- Formulir pengaduan.
- Kategori pengaduan.
- Lampiran foto.
- Status penanganan.
- Tanggapan petugas.
- Riwayat pengaduan.

### F. Informasi Desa

- Berita desa.
- Pengumuman.
- Kegiatan masyarakat.
- Profil desa.
- Struktur organisasi.
- Informasi pelayanan publik.

## 8. Dashboard

Buat dashboard berbeda untuk setiap role.

### Dashboard Kepala Desa

Menjadi pusat monitoring seluruh aktivitas desa.

Tampilkan:

- Statistik penduduk.
- Jumlah pengajuan surat.
- Surat menunggu persetujuan.
- Jumlah penerima bansos.
- Ringkasan APBDes.
- Persentase realisasi anggaran.
- Progres pembangunan.
- Pengaduan masyarakat.
- Aktivitas terbaru.

Dashboard perangkat desa hanya menampilkan informasi dan pekerjaan yang sesuai dengan tanggung jawabnya.

## 9. Desain UI/UX

Pertahankan identitas visual SIPEDES yang sudah ada.

Tingkatkan desain agar:

- Modern.
- Profesional.
- Bersih dan mudah digunakan.
- Responsive.
- Konsisten.
- Tidak terlalu ramai.
- Mudah digunakan oleh perangkat desa yang tidak terlalu memahami teknologi.

Gunakan sidebar navigasi untuk dashboard admin.

Tambahkan:

- Ikon pada menu.
- Breadcrumb.
- Search.
- Filter tabel.
- Pagination.
- Modal konfirmasi.
- Notifikasi.
- Loading state.
- Empty state.
- Validasi formulir.
- Tampilan tabel yang rapi.
- Grafik dan statistik.

Pada mobile, sidebar harus berubah menjadi navigasi yang nyaman digunakan.

## 10. Aplikasi Desktop Windows (.exe)

Saya ingin SIPEDES dapat dijalankan sebagai aplikasi desktop Windows.

Gunakan Electron sebagai opsi pembungkus aplikasi jika sesuai dengan arsitektur proyek.

### Target

- File installer `.exe`.
- Aplikasi desktop dengan nama SIPEDES.
- Ikon aplikasi.
- Jendela aplikasi sendiri.
- Backend dapat dijalankan secara terintegrasi.
- Database dapat digunakan dengan aman.
- Data tidak hilang ketika aplikasi ditutup.
- Tersedia panduan instalasi dan penggunaan.

Jangan hanya membuat shortcut browser dan menyebutnya aplikasi desktop.

Pastikan pengelolaan proses backend, lokasi database, konfigurasi, dan backup diperhatikan.

## 11. Aplikasi Android

Saya juga ingin SIPEDES dapat digunakan sebagai aplikasi Android.

Gunakan Capacitor sebagai opsi apabila cocok dengan arsitektur proyek.

### Target

- APK Android.
- Tampilan responsive.
- Login.
- Dashboard.
- Pelayanan surat.
- Pengaduan.
- Informasi desa.
- Notifikasi jika memungkinkan.
- Upload dokumen melalui kamera atau penyimpanan.
- Navigasi mobile yang nyaman.

Aplikasi Android harus menggunakan backend dan sumber data yang sama dengan website.

## 12. Keamanan dan Database

Perhatikan:

- Password hashing.
- Session management.
- CSRF protection.
- Validasi input.
- Proteksi SQL injection.
- Pembatasan percobaan login.
- Validasi file upload.
- Pembatasan ukuran dan jenis file.
- Role dan permission di backend.
- Audit log.
- Backup database.
- Pemulihan database.
- Perlindungan data pribadi warga.

Jangan menggunakan data penduduk asli untuk pengujian. Gunakan data dummy.

## 13. Flowchart dan Dokumentasi

Buat dokumentasi sistem menggunakan Mermaid.

Minimal buat:

1. Flowchart keseluruhan sistem SIPEDES.
2. Flowchart login dan identifikasi role.
3. Flowchart pengajuan dan penerbitan surat.
4. Flowchart pengelolaan bansos.
5. Flowchart anggaran dan realisasi keuangan.
6. Flowchart pengaduan masyarakat.
7. Use Case Diagram.
8. Activity Diagram.
9. ERD (Entity Relationship Diagram).
10. Arsitektur sistem Web, Desktop, dan Mobile.

Simpan dokumentasi di folder `docs/`.

## 14. Tahapan Pengerjaan

Jangan mengerjakan seluruh fitur sekaligus tanpa perencanaan.

Kerjakan secara bertahap:

| Tahap | Pekerjaan |
|---|---|
| 1 | Audit source code, database, dan fitur yang sudah tersedia |
| 2 | Rancang arsitektur, role, permission, database, dan flowchart |
| 3 | Implementasikan RBAC dan dashboard setiap role |
| 4 | Kembangkan modul surat dan arsip |
| 5 | Kembangkan modul anggaran dan keuangan desa |
| 6 | Kembangkan modul bansos |
| 7 | Kembangkan modul pembangunan, aset, dan administrasi internal |
| 8 | Kembangkan aplikasi desktop Windows |
| 9 | Kembangkan aplikasi Android |
| 10 | Testing, perbaikan bug, dokumentasi, dan panduan instalasi |

Setiap tahap harus diuji sebelum melanjutkan ke tahap berikutnya.

## 15. Aturan Penting Saat Implementasi

- Jangan hanya memberikan contoh kode atau pseudocode.
- Implementasikan perubahan pada source code yang benar-benar ada.
- Jangan membuat fitur palsu yang hanya terlihat di UI.
- Semua tombol, formulir, tabel, filter, dan menu harus berfungsi.
- Jangan menghapus database atau data lama.
- Buat backup sebelum migrasi database.
- Gunakan struktur kode yang rapi dan modular.
- Jangan menimpa file tanpa memeriksa isinya.
- Jika ada konflik arsitektur, jelaskan terlebih dahulu.
- Jika ada keputusan teknis yang belum jelas, tanyakan sebelum mengambil keputusan besar.
- Jangan mengklaim aplikasi selesai jika masih terdapat fitur yang belum berfungsi.

## 16. Hasil Akhir yang Diharapkan

Saya menginginkan:

1. Source code SIPEDES yang sudah dikembangkan.
2. Sistem login multi-role.
3. Modul administrasi surat.
4. Modul anggaran dan keuangan desa.
5. Modul bansos.
6. Modul pembangunan dan aset desa.
7. Modul administrasi internal.
8. Dashboard sesuai jabatan.
9. Database dan dokumentasi ERD.
10. Flowchart dan diagram sistem.
11. Aplikasi Windows installer `.exe`.
12. Aplikasi Android APK.
13. README instalasi dan penggunaan.
14. Akun demo untuk setiap role menggunakan data dummy.
15. Dokumentasi pengujian.

Tujuan akhirnya adalah SIPEDES menjadi aplikasi manajemen pemerintahan desa yang terintegrasi, modular, profesional, dan dapat dikembangkan lebih lanjut.

---

# INSTRUKSI PERTAMA

**MULAI DENGAN TAHAP 1: AUDIT REPOSITORY DAN SOURCE CODE.**

Jangan langsung melakukan coding sebelum memberikan hasil audit, daftar fitur yang sudah ada, kekurangan sistem, rancangan role, dan rencana pengembangan.

Saya ingin melihat hasil analisis terlebih dahulu sebelum menyetujui implementasi.