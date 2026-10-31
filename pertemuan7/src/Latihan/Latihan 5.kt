package Latihan
//Calvin juniando
fun main() {
    // Menyimpan daftar hobi
    val hobi = mutableSetOf<String>()
    var pilihan: Int

    do {
        println("\n=== APLIKASI DAFTAR HOBI ===")
        println("1. Tambah Hobi")
        println("2. Tampilkan Semua Hobi")
        println("3. Hapus Hobi")
        println("4. Jumlah Hobi")
        println("5. Keluar")
        print("Pilih Menu: ")

        pilihan = readln().toIntOrNull() ?: 0

        when (pilihan) {
            1 -> {
                print("Masukkan Hobi: ")
                val namaHobi = readln()
                if (hobi.add(namaHobi)) {
                    println("Hobi Berhasil ditambahkan.")
                } else {
                    println("Hobi Sudah ada dalam daftar.")
                }
            }
            2 -> {
                println("\nDaftar Hobi:")
                if (hobi.isEmpty()) {
                    println("Belum ada Hobi.")
                } else {
                    for (item in hobi) {
                        println("- $item")
                    }
                }
            }
            3 -> {
                print("Masukkan Hobi yang ingin dihapus: ")
                val namaHobi = readln()
                if (hobi.remove(element = namaHobi)) {
                    println("Hobi Berhasil dihapus.")
                } else {
                    println("Hobi Tidak ditemukan.")
                }
            }
            4 -> {
                println("Jumlah Hobi: ${hobi.size}")
            }
            5 -> {
                println("Terima kasih telah Menggunakan Aplikasi.")
            }
            else -> {
                println("Pilihan tidak valid.")
            }
        }
    } while (pilihan != 5)
}


