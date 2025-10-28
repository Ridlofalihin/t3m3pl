# 💵 Aplikasi Kasir Sederhana

Program ini merupakan aplikasi kasir sederhana yang ditulis menggunakan bahasa *Java*.
Aplikasi dapat menghitung total harga pembelian, diskon otomatis, dan total akhir pembayaran, lalu menampilkan struk transaksi.

---

## 📂 Struktur Kode

* *Barang.java* – berisi data dan logika perhitungan barang (harga, jumlah, diskon).
* *MainKasir.java* – program utama yang menerima input dari pengguna dan menampilkan struk.

---

## ⚙️ Fitur Program

1. Input nama barang, harga, dan jumlah pembelian.
2. Hitung total harga sebelum dan sesudah diskon.
3. Diskon 10% jika total melebihi Rp100.000.
4. Menampilkan struk pembayaran lengkap.

---

## 🧮 Contoh Penggunaan


Masukkan nama barang: Sabun
Masukkan harga barang: 25000
Masukkan jumlah: 5


Output:


===== STRUK PEMBAYARAN =====
Nama Barang : Sabun
Harga Barang : 25000.0
Jumlah : 5
Total : 125000.0
Diskon : 12500.0
Total Bayar : 112500.0


---

## 🧰 Cara Menjalankan

1. Buka terminal di folder proyek.
2. Kompilasi program:


javac MainKasir.java

3. Jalankan program:


java MainKasir


---

## 📄 Dokumentasi Javadoc

Untuk membuat dokumentasi Javadoc, jalankan perintah berikut di terminal:


javadoc -d doc Barang.java MainKasir.java


Hasilnya akan tersimpan di folder *doc/*, lalu buka file index.html di browser untuk melihat dokumentasi.