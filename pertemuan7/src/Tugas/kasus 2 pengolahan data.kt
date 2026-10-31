package Tugas
//calvin juniando
fun main() {
    val mahasiswa = mutableSetOf<String>()
    var pilihan: Int

    do {
        println("\n===== APLIKASI DATA MAHASISWA =====")
        println("1. Tambah Mahasiswa")
        println("2. Tampilkan Mahasiswa")
        println("3. Hapus Mahasiswa")
        println("4. Cari Mahasiswa")
        println("5. Hitung Jumlah mahasiswa")
        println("0. Keluar")
        print("Pilih Menu: ")

        pilihan = readln().toIntOrNull() ?: -1

        when (pilihan) {
            1 -> {
                print("Masukkan Nama Mahasiswa: ")
                val nama = readln()
                if (mahasiswa.add(nama)) {
                    println("Mahasiswa berhasil ditambahkan.")
                } else {
                    println("Mahasiswa sudah terdaftar (duplikat).")
                }
            }
            2 -> {
                println("\nDaftar Mahasiswa:")
                if (mahasiswa.isEmpty()) {
                    println("Belum ada data mahasiswa.")
                } else {
                    for (mhs in mahasiswa) {
                        println("- $mhs")
                    }
                }
            }
            3 -> {
                print("Masukkan Nama Mahasiswa yang akan dihapus: ")
                val nama = readln()
                if (mahasiswa.remove(nama)) {
                    println("Mahasiswa berhasil dihapus.")
                } else {
                    println("Mahasiswa tidak ditemukan.")
                }
            }
            4 -> {
                print("Masukkan Nama Mahasiswa yang dicari: ")
                val nama = readln()
                if (mahasiswa.contains(nama)) {
                    println("Mahasiswa '$nama' terdaftar dalam sistem.")
                } else {
                    println("Mahasiswa '$nama' tidak terdaftar.")
                }
            }
            5 -> {
                println("Jumlah mahasiswa unik: ${mahasiswa.size}")
            }
            0 -> {
                println("Terima kasih telah menggunakan aplikasi.")
            }
            else -> {
                println("Pilihan tidak valid.")
            }
        }
    } while (pilihan != 0)
}