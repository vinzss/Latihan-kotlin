package Latihan.Polymorphism.Latihan4
// Calvin Juniando

fun main() {
    // listOf(Mobil(), Motor()) menyimpan dua objek berbeda dalam satu daftar
    val daftarKendaraan = listOf(
        Mobil(),
        Motor()
    )

    println("=== APLIKASI MANAJEMEN KENDARAAN ===")

    // Perulangan for memanggil method tampilkanInfo() untuk setiap objek
    for (kendaraan in daftarKendaraan) {
        kendaraan.tampilkanInfo()
    }
}
