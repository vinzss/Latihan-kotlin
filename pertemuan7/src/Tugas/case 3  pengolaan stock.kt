package Tugas
//calvin juniando
fun main() {
    val stokBarang = mutableMapOf<String, Int>()
    var pilihan: Int

    do {
        println("\n=== APLIKASI STOK BARANG TOKO ===")
        println("1. Tambah Barang")
        println("2. Tampilkan Semua Barang")
        println("3. Cari Stok Barang")
        println("4. Ubah Stok Barang")
        println("5. Hapus Barang")
        println("6. Keluar")
        print("Pilih Menu: ")

        pilihan = readln().toIntOrNull() ?: 0

        when (pilihan) {
            1 -> {
                print("Masukkan Nama Barang: ")
                val nama = readln()
                print("Masukkan Jumlah Stok: ")
                val stok = readln().toIntOrNull() ?: 0

                if (stokBarang.containsKey(nama)) {
                    println("Barang sudah ada. Gunakan menu Ubah Stok Barang.")
                } else {
                    stokBarang[nama] = stok
                    println("Barang berhasil ditambahkan.")
                }
            }
            2 -> {
                println("\nDaftar Stok Barang:")
                if (stokBarang.isEmpty()) {
                    println("Stok barang kosong.")
                } else {
                    for ((nama, stok) in stokBarang) {
                        println("- $nama: $stok")
                    }
                }
            }
            3 -> {
                print("Masukkan Nama Barang yang dicari: ")
                val nama = readln()
                if (stokBarang.containsKey(nama)) {
                    println("Stok Barang '$nama' saat ini: ${stokBarang[nama]}")
                } else {
                    println("Barang tidak ditemukan.")
                }
            }
            4 -> {
                print("Masukkan Nama Barang yang akan diubah: ")
                val nama = readln()
                if (stokBarang.containsKey(nama)) {
                    print("Masukkan Jumlah Stok Baru: ")
                    val stokBaru = readln().toIntOrNull() ?: 0
                    stokBarang[nama] = stokBaru
                    println("Stok barang berhasil diperbarui.")
                } else {
                    println("Barang tidak ditemukan.")
                }
            }
            5 -> {
                print("Masukkan Nama Barang yang akan dihapus: ")
                val nama = readln()
                if (stokBarang.remove(nama) != null) {
                    println("Barang berhasil dihapus.")
                } else {
                    println("Barang tidak ditemukan.")
                }
            }
            6 -> {
                println("Terima kasih telah menggunakan aplikasi.")
            }
            else -> {
                println("Pilihan tidak valid.")
            }
        }
    } while (pilihan != 6)
}