# LKP 4B — Integrasi API dengan MongoDB Atlas

RESTful API Express yang terhubung ke database MongoDB Atlas menggunakan Mongoose. Data tersimpan persisten — tidak hilang saat server di-restart.

## Struktur Folder
```
lpk-4b/
├── .env                 # Variabel lingkungan (JANGAN di-commit)
├── .gitignore           # Exclude node_modules & .env
├── package.json
├── server.js            # Entry point + koneksi MongoDB
├── models/
│   └── Item.js          # Schema & model Mongoose
├── routes/
│   └── items.js         # Router endpoint CRUD
└── README.md
```

## Setup MongoDB Atlas

1. Daftar di https://www.mongodb.com/cloud/atlas
2. Buat cluster **Free Tier (M0)**
3. Buat **database user** & password
4. **Whelist IP**: `0.0.0.0/0` (untuk development)
5. Salin **connection string**:
   ```
   mongodb+srv://<user>:<pass>@cluster.mongodb.net/pbp_db
   ```
6. Paste ke file `.env` (ganti `<user>` dan `<pass>` dengan kredensial asli):
   ```
   MONGODB_URI=mongodb+srv://user:pass@cluster.mongodb.net/pbp_db
   PORT=3000
   ```

## Cara Menjalankan
```bash
cd lpk-4b
npm install          # install express, mongoose, dotenv, nodemon
npm run dev          # jalankan dengan nodemon
```

Saat sukses, terminal akan menampilkan:
```
MongoDB terhubung
Server: http://localhost:3000
```

## Schema Model (Item.js)
```javascript
{
  nama:      String,  // required
  harga:     Number,  // required, min 0
  kategori:  String,  // default "umum"
  // timestamps: true → createdAt & updatedAt otomatis
}
```

## Endpoint API

| Method | Endpoint             | Deskripsi                  | Status Code |
|--------|----------------------|----------------------------|-------------|
| GET    | `/api/items`         | Ambil semua item (sort by createdAt desc) | 200 / 500 |
| GET    | `/api/items/:id`     | Ambil 1 item by MongoDB _id | 200 / 404 / 400 |
| POST   | `/api/items`         | Tambah item baru (validasi schema) | 201 / 400 |
| PUT    | `/api/items/:id`     | Update item (runValidators) | 200 / 404 / 400 |
| DELETE | `/api/items/:id`     | Hapus item                 | 200 / 404 / 400 |

## Contoh Request Body (POST/PUT)
```json
{
  "nama": "Keyboard Mechanical",
  "harga": 750000,
  "kategori": "elektronik"
}
```

## Pengujian dengan Postman

### GET semua
```
GET http://localhost:3000/api/items
```
Response:
```json
{
  "sukses": true,
  "jumlah": 2,
  "data": [
    { "_id": "...", "nama": "...", "harga": ..., "kategori": "...", "createdAt": "...", "updatedAt": "..." }
  ]
}
```

### GET by id
```
GET http://localhost:3000/api/items/<MongoDB_ObjectId>
```

### POST
```
POST http://localhost:3000/api/items
Content-Type: application/json

{ "nama": "Keyboard", "harga": 300000 }
```

### PUT
```
PUT http://localhost:3000/api/items/<id>
Content-Type: application/json

{ "harga": 7500000 }
```

### DELETE
```
DELETE http://localhost:3000/api/items/<id>
```

## Verifikasi Persistensi
1. Tambah beberapa item via POST
2. Restart server (Ctrl+C, lalu `npm run dev` lagi)
3. GET semua → data harus tetap ada
4. Cek MongoDB Atlas dashboard → collection `items` berisi dokumen

## Screenshot untuk Laporan
- 5 screenshot Postman (GET all, GET id, POST, PUT, DELETE)
- 1 screenshot MongoDB Atlas (collection items berisi data)

## Commit ke GitHub
```bash
git add lpk-4b/
git commit -m "LKP 4B: REST API Express + MongoDB Atlas dengan Mongoose"
git push
```

⚠️ **PENTING**:
- File `.env` **JANGAN di-commit** (sudah ada di `.gitignore`) — berisi kredensial MongoDB
- Folder `node_modules/` juga di-skip otomatis

## Catatan
- Setiap dokumen MongoDB otomatis dapat `_id` (ObjectId), `createdAt`, dan `updatedAt`
- Validasi schema (required, min) otomatis berjalan saat POST/PUT
- Async/await digunakan untuk operasi database (non-blocking)
- try-catch untuk error handling dengan status code yang sesuai
