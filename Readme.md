# 🏭 Warehouse Management System (WMS)

![Java](https://img.shields.io/badge/Java-17%2B-red?style=flat-square)
![OOP](https://img.shields.io/badge/Design-OOP-blue?style=flat-square)
![Refactoring](https://img.shields.io/badge/Focus-Refactoring-green?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-lightgrey?style=flat-square)

## 📦 Deskripsi

**Warehouse Management System (WMS)** adalah program Java sederhana untuk mengelola data inventori gudang.  
Proyek ini berfokus pada *clean design*, *object-oriented programming*, dan *refactoring practice*.

Fitur utama meliputi:
- Penambahan barang baru ke dalam inventori
- Pengiriman dan penerimaan stok barang
- Menampilkan daftar inventori lengkap
- Menghitung total nilai persediaan

---

## 🧩 Struktur Proyek

```markdown
WMS/
│
├── WMS.java             // Entry point program utama
├── Warehouse.java       // Logika utama pengelolaan gudang
├── Inventory.java       // Implementasi detail inventori
├── Item.java            // Representasi data barang
└── I_Inventory.java     // Interface inventori (abstraksi modular)
```
# Cara menjalankan
1. Pastikan **Java JDK 17+** sudah terinstal di perangkat Anda.  
2. Kompilasi seluruh file dengan perintah:
   javac WMS.java
3. Jalankan program:
   java WMS

# Fitur Utama
| Fitur | Deskripsi | Contoh Pemanggilan |
|:------|:-----------|:-------------------|
| **Tambah Barang** | Menambahkan item baru ke inventori | `wh.addItem("Laptop", 15, 12000000);` |
| **Kirim Barang** | Mengurangi stok barang saat dikirim | `wh.shipItem("Keyboard", 10);` |
| **Terima Barang** | Menambah stok barang saat diterima | `wh.receiveItem("Laptop", 5);` |
| **Tampilkan Inventori** | Menampilkan seluruh data barang | `wh.displayInventory();` |
| **Hitung Nilai Total** | Menghitung total nilai seluruh stok | `wh.calculateInventoryValue();` |

# Contoh Output

Warehouse: Central Warehouse (Downtown)

=== Inventory List ===

Laptop - Qty: 15 | Price: Rp 12.000.000.0  
Keyboard - Qty: 50 | Price: Rp 250.000.0  
Mouse - Qty: 40 | Price: Rp 175.000.0  
Shipping 10 units of Keyboard  
Receiving 5 units of Laptop  
Total Inventory Value: Rp 208.250.000.0

---

✅ **Penjelasan Singkat:**
- Semua bagian (dari deskripsi hingga contoh output) dibungkus dalam blok ` ```markdown ` agar tampil sebagai *kode dokumentasi mentah* di GitHub.
- Kamu dapat menaruh kode Java (misalnya bagian `WMS.java`, `Warehouse.java`, dst.) di bawah blok ini dalam blok ` ```java ` seperti biasa.