package Latihan
//calvin juniando
fun main() {
    // Membuat Map untuk menyimpan nama dan nomor
    val kontak = mutableMapOf<String, String>()

    // Menambahkan data kontak
    kontak["Budi"] = "081234567890"
    kontak["calvin"] = "082345678901"
    kontak["Andi"] = "083456789012"

    // Menampilkan semua kontak
    println("=== DAFTAR KONTAK ===")
    for ((nama, nomor) in kontak) {
        println("$nama: $nomor")
    }

    // Mencari nomor telepon berdasarkan nama
    println("\n=== CARI KONTAK ===")
    val namaDicari = "calvin"
    if (kontak.containsKey(namaDicari)) {
        println("Nama Kontak     : $namaDicari")
        println("Nomor Telepon   : ${kontak[namaDicari]}")
    } else {
        println("Kontak tidak ditemukan.")
    }

    // Menghapus kontak
    kontak.remove(key = "Andi")

    // Menampilkan kontak setelah penghapusan
    println("\n=== KONTAK SETELAH DIHAPUS ===")
    for ((nama, nomor) in kontak) {
        println("$nama: $nomor")
    }
}