require("dotenv").config();
const express = require("express");
const mongoose = require("mongoose");
const itemsRouter = require("./routes/items");

const app = express();
app.use(express.json());

app.use("/api/items", itemsRouter);

const PORT = process.env.PORT || 3000;
const mongoUri = process.env.MONGODB_URI;

if (!mongoUri) {
  console.error("MONGODB_URI belum diatur di file .env.");
  process.exit(1);
}

if (mongoUri.includes("<db_password>")) {
  console.error(
    "Ganti <db_password> di file .env dengan password Database Access MongoDB Atlas."
  );
  process.exit(1);
}

mongoose
  .connect(mongoUri)
  .then(() => {
    console.log("MongoDB terhubung");
    app.listen(PORT, () =>
      console.log(`Server: http://localhost:${PORT}`)
    );
  })
  .catch((err) => {
    console.error("Gagal koneksi MongoDB:", err.message);
    if (/bad auth|authentication failed/i.test(err.message)) {
      console.error(
        "Periksa username dan password di .env pada Atlas > Database Access."
      );
    }
    process.exit(1);
  });
