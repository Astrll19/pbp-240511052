# LKP 4A — RESTful API Sederhana dengan Express

RESTful API dengan CRUD lengkap (GET, POST, PUT, DELETE) menggunakan Express.js. Data disimpan in-memory (array JavaScript) — belum pakai database.

## Struktur Folder
```
lpk-4a/
├── server.js        # Server Express + endpoint CRUD
├── package.json
├── .gitignore
└── README.md
```

## Cara Menjalankan
```bash
cd lpk-4a
npm install          # install express + nodemon
npm run dev          # jalankan dengan nodemon (auto-restart)
```
Server aktif di `http://localhost:3000`.

## Endpoint API

| Method | Endpoint             | Deskripsi                  | Status Code |
|--------|----------------------|----------------------------|-------------|
| GET    | `/api/items`         | Ambil semua item           | 200         |
| GET    | `/api/items/:id`     | Ambil 1 item berdasarkan id| 200 / 404   |
| POST   | `/api/items`         | Tambah item baru           | 201 / 400   |
| PUT    | `/api/items/:id`     | Update item                | 200 / 404   |
| DELETE | `/api/items/:id`     | Hapus item                 | 200 / 404   |

## Contoh Request Body (POST/PUT)
```json
{
  "nama": "Keyboard",
  "harga": 300000
}
```

## Pengujian dengan Postman / curl

### GET semua
```
GET http://localhost:3000/api/items
```

### GET by id
```
GET http://localhost:3000/api/items/1
```

### POST
```
POST http://localhost:3000/api/items
Content-Type: application/json

{ "nama": "Keyboard", "harga": 300000 }
```

### PUT
```
PUT http://localhost:3000/api/items/1
Content-Type: application/json

{ "harga": 7500000 }
```

### DELETE
```
DELETE http://localhost:3000/api/items/2
```

## Screenshot untuk Laporan
Ambil 5 screenshot di Postman/curl:
1. GET semua items
2. GET by id
3. POST (tambah item baru)
4. PUT (update item)
5. DELETE (hapus item)

## Commit ke GitHub
```bash
git add lpk-4a/
git commit -m "LKP 4A: REST API Express dengan CRUD in-memory"
git push
```

## Catatan
- Data hilang saat server di-restart (in-memory, bukan database).
- Untuk versi persistent, lihat LKP 4B (MongoDB integration).
