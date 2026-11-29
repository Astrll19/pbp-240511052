# todo-react — LKP 3B Konversi To-Do List ke React

Aplikasi To-Do List yang dikonversi dari JavaScript murni (LKP 3A) ke React menggunakan Vite. Memanfaatkan komponen, props, useState, dan useEffect untuk state management dan persistensi localStorage.

## Struktur Project
```
todo-react/
├── index.html
├── package.json
├── vite.config.js
├── .gitignore
├── README.md
└── src/
    ├── main.jsx
    ├── App.jsx              # Root component + state global
    ├── App.css
    ├── index.css
    └── components/
        ├── TodoForm.jsx     # Form input tugas baru
        ├── TodoList.jsx     # Wrapper list dengan map + key
        ├── TodoItem.jsx     # Item individual (checkbox + tombol hapus)
        └── TodoStats.jsx    # Counter tugas belum selesai
```

## Cara Menjalankan

### Prasyarat
- **Node.js LTS** (v18 atau lebih baru) — download di https://nodejs.org
- **npm** (sudah bundled dengan Node.js)

### Langkah
```bash
# 1. Masuk ke folder project
cd todo-react

# 2. Install dependencies (sekali saja, butuh internet)
npm install

# 3. Jalankan dev server
npm run dev
```

Browser otomatis terbuka di `http://localhost:5173`. Kalau tidak, buka manual.

### Build Production (opsional)
```bash
npm run build      # hasil di folder dist/
npm run preview    # preview hasil build
```

## Fitur
- **Tambah tugas** — ketik di form, tekan Enter atau klik "Tambah".
- **Toggle selesai** — klik checkbox untuk menandai selesai (teks dicoret).
- **Hapus tugas** — klik tombol "Hapus".
- **Statistik** — menampilkan jumlah tugas belum selesai.
- **Persist** — data tersimpan di localStorage; refresh halaman data tetap ada.

## Arsitektur Komponen
```
App (state: todos, useEffect localStorage)
 ├── TodoForm     → props: onTambah
 ├── TodoStats    → props: todos
 └── TodoList     → props: todos, onHapus, onToggle
      └── TodoItem → props: todo, onHapus, onToggle
```

State `todos` dipegang oleh App (parent). Function `tambah`, `hapus`, `toggle` dikirim ke child via props. Child memanggil props callback untuk mengubah state parent — pola "lifting state up".

## Uji Skenario (sesuai modul)
1. `npm run dev` → buka http://localhost:5173
2. Tambahkan beberapa tugas.
3. Centang checkbox untuk toggle selesai.
4. Klik Hapus untuk menghapus item.
5. Refresh halaman (F5) — data tetap ada (useEffect + localStorage).
6. Cek Console browser (F12) — harus tidak ada error/warning.
7. Screenshot hasil untuk laporan.

## Commit ke GitHub
```bash
git add todo-react/
git commit -m "LKP 3B: To-Do List React dengan komponen & hooks"
git push
```

## Catatan
- Jangan commit folder `node_modules/` (sudah di .gitignore).
- Jangan commit folder `dist/` (build output, juga sudah di .gitignore).
- Setelah clone dari GitHub di komputer lain, jalankan `npm install` dulu sebelum `npm run dev`.

## Teknologi
- **React 18** — library UI berbasis komponen
- **Vite 5** — build tool & dev server cepat
- **Hooks** — useState (state lokal), useEffect (side effect: localStorage)
- **localStorage** — persistensi data di browser
